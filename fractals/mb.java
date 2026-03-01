package fractals;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingWorker;
import javax.swing.event.MouseInputListener;

public class mb extends JPanel implements MouseInputListener, KeyListener {

    private static final long serialVersionUID = -7536655286231130283L;

    private double scale = 200.0;
    private double scaleRate = 0.4;
    private int panRate = 25;
    private int maxIter = 150;
    private double[] center = {0.0, 0.0};
    private BufferedImage image;
    private int[] pixels; // direct pixel array - much faster than setRGB

    // Pre-computed color lookup table - avoids recomputing colors every frame
    private int[] colorTable;
    private static final int COLOR_TABLE_SIZE = 2048;

    public mb() {
        super();
        addMouseListener(this);
        addKeyListener(this);
        buildColorTable();
    }

    /** Build color lookup table once instead of computing per pixel */
    private void buildColorTable() {
        colorTable = new int[COLOR_TABLE_SIZE + 1];
        for (int i = 0; i <= COLOR_TABLE_SIZE; i++) {
            double x = 2.0 * i / COLOR_TABLE_SIZE;
            double sat = Math.min(1.0, 2.0 - x);
            double val = Math.min(1.0, x);
            colorTable[i] = Color.HSBtoRGB(1.0f / 3.0f, (float) sat, (float) val);
        }
        colorTable[COLOR_TABLE_SIZE] = 0; // interior = black
    }

    /** Maps a normalized value to a color using the lookup table */
    private int colorFromTable(double value) {
        if (value <= 0.0) return colorTable[COLOR_TABLE_SIZE]; // black for interior
        int idx = (int) (value * COLOR_TABLE_SIZE);
        if (idx >= COLOR_TABLE_SIZE) idx = COLOR_TABLE_SIZE - 1;
        return colorTable[idx];
    }

    /** Triggers an async render so the UI thread stays responsive */
    private void renderAsync() {
        int w = getWidth();
        int h = getHeight();
        if (w <= 0 || h <= 0) return;

        // Reuse image if same size
        if (image == null || image.getWidth() != w || image.getHeight() != h) {
            image = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
            pixels = ((DataBufferInt) image.getRaster().getDataBuffer()).getData();
        }

        double scaleCopy = scale;
        double cx = center[0];
        double cy = center[1];

        // SwingWorker runs render on background thread, repaints when done
        new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() {
                renderParallel(w, h, scaleCopy, cx, cy);
                return null;
            }
            @Override
            protected void done() {
                repaint();
            }
        }.execute();
    }

    /** Parallel rendering using ForkJoinPool - splits work across CPU cores */
    private void renderParallel(int w, int h, double scale, double cx, double cy) {
        ForkJoinPool pool = ForkJoinPool.commonPool();
        pool.invoke(new RenderTask(0, h, w, h, scale, cx, cy));
    }

    /** Recursive task that splits the image into horizontal bands per core */
    private class RenderTask extends RecursiveAction {
        private static final int THRESHOLD = 8; // rows per task
        private final int startY, endY, w, h;
        private final double scale, cx, cy;

        RenderTask(int startY, int endY, int w, int h, double scale, double cx, double cy) {
            this.startY = startY; this.endY = endY;
            this.w = w; this.h = h;
            this.scale = scale; this.cx = cx; this.cy = cy;
        }

        @Override
        protected void compute() {
            if (endY - startY <= THRESHOLD) {
                computeRows();
            } else {
                int mid = (startY + endY) / 2;
                invokeAll(
                    new RenderTask(startY, mid, w, h, scale, cx, cy),
                    new RenderTask(mid, endY, w, h, scale, cx, cy)
                );
            }
        }

        private void computeRows() {
            double log2 = Math.log(2.0);
            for (int j = startY; j < endY; j++) {
                for (int i = 0; i < w; i++) {
                    double cr = (i - 0.5 * w) / scale + cx;
                    double ci = -(j - 0.5 * h) / scale + cy;
                    double zr = 0.0, zi = 0.0;
                    double zR, zI;
                    int iter;

                    // Early bailout: skip cardioid and period-2 bulb (huge speedup)
                    double q = (cr - 0.25) * (cr - 0.25) + ci * ci;
                    if (q * (q + (cr - 0.25)) < 0.25 * ci * ci ||
                        (cr + 1) * (cr + 1) + ci * ci < 0.0625) {
                        pixels[j * w + i] = colorTable[COLOR_TABLE_SIZE]; // interior
                        continue;
                    }

                    for (iter = 0; iter < maxIter; iter++) {
                        zR = zr * zr - zi * zi + cr;
                        zI = 2 * zr * zi + ci;
                        zr = zR; zi = zI;
                        if (zr * zr + zi * zi > 4.0) break;
                    }

                    double value;
                    if (iter == maxIter) {
                        value = 0.0;
                    } else {
                        // Smooth coloring - extra iterations for accuracy
                        iter++;
                        zR = zr * zr - zi * zi + cr; zI = 2 * zr * zi + ci; zr = zR; zi = zI;
                        iter++;
                        zR = zr * zr - zi * zi + cr; zI = 2 * zr * zi + ci; zr = zR; zi = zI;
                        double mag = Math.sqrt(zr * zr + zi * zi);
                        value = iter - (Math.log(Math.log(mag)) / log2);
                        value = value / maxIter;
                    }
                    pixels[j * w + i] = colorFromTable(value);
                }
            }
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (image != null) {
            g.drawImage(image, 0, 0, null);
        }
        renderAsync(); // kick off next render
    }

    /** Entry point method. Creates a JFrame GUI */
    public static void main(String[] args) {
        mb mandelbrot = new mb();
        JFrame frame = new JFrame("Mandelbrot Set");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(mandelbrot);
        frame.setSize((int)(4.5 * mandelbrot.scale), (int)(4.5 * mandelbrot.scale));
        frame.setVisible(true);
    }

    ///////////////////////////////////////////////////////////////////////////
    ////                  Mouse interaction stuff                          ////
    ///////////////////////////////////////////////////////////////////////////

    @Override public void mouseClicked(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
    @Override public void mousePressed(MouseEvent e) {
        int w = getWidth();
        int h = getHeight();
        double scaleNew = e.getButton() == 1
            ? scale * (1.0 + scaleRate)
            : scale * (1.0 - scaleRate);
        center[0] = (e.getX() - 0.5 * w) * (1 / scale - 1 / scaleNew) + center[0];
        center[1] = -(e.getY() - 0.5 * h) * (1 / scale - 1 / scaleNew) + center[1];
        scale = scaleNew;
        renderAsync();
    }
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseDragged(MouseEvent e) {}
    @Override public void mouseMoved(MouseEvent e) {}

    ///////////////////////////////////////////////////////////////////////////
    ////                  Keyboard Interaction stuff                       ////
    ///////////////////////////////////////////////////////////////////////////

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:  center[0] -= (double) panRate / scale; break;
            case KeyEvent.VK_RIGHT: center[0] += (double) panRate / scale; break;
            case KeyEvent.VK_UP:    center[1] -= (double) panRate / scale; break;
            case KeyEvent.VK_DOWN:  center[1] += (double) panRate / scale; break;
        }
        renderAsync();
    }
    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
}