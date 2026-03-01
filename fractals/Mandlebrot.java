package fractals;

import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;

public class Mandlebrot extends Thread {

    private static int wid;
    private static int hei;
    private static int maxi;
    private static double xfactor;
    private static double yfactor;

    // Pre-built color lookup table - built once, reused every frame updated by claude
    private static final int COLOR_TABLE_SIZE = 2048;
    private static final int[] colorTable = buildColorTable();

    private static int[] buildColorTable() {
        int[] table = new int[COLOR_TABLE_SIZE + 1];
        for (int i = 0; i <= COLOR_TABLE_SIZE; i++) {
            double x = 2.0 * i / COLOR_TABLE_SIZE;
            double sat = Math.min(1.0, 2.0 - x);
            double val = Math.min(1.0, x);
            table[i] = java.awt.Color.HSBtoRGB(1.0f / 3.0f, (float) sat, (float) val);
        }
        table[COLOR_TABLE_SIZE] = 0xFF000000; // interior = black
        return table;
    }

    public Mandlebrot(int w, int h, int max) {
        Mandlebrot.wid = w;
        Mandlebrot.hei = h;
        Mandlebrot.maxi = max;
    }

    public Mandlebrot(int w, int h, int max, double sx, double sy) {
        Mandlebrot.wid = w;
        Mandlebrot.hei = h;
        Mandlebrot.maxi = max;
        Mandlebrot.yfactor = sx;
        Mandlebrot.xfactor = sy;
    }

    /**
     * NEW: renders directly into a BufferedImage pixel array.
     * Bypasses Line2D entirely — direct pixel writes, parallel, fast.
     */
    public static BufferedImage renderToImage(int w, int h, double scale, 
                                               double[] center, int maxIter,
                                               int[] colors) {
        BufferedImage image = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
        int[] pixels = ((DataBufferInt) image.getRaster().getDataBuffer()).getData();

        ForkJoinPool.commonPool().invoke(
            new RenderTask(pixels, w, h, scale, center[0], center[1], maxIter, colors, 0, h)
        );
        return image;
    }

    private static class RenderTask extends RecursiveAction {
        private static final int THRESHOLD = 8;
        private final int[] pixels, colors;
        private final int w, h, maxIter, startY, endY;
        private final double scale, cx, cy;
        private final double log2 = Math.log(2.0);

        RenderTask(int[] pixels, int w, int h, double scale, double cx, double cy,
                   int maxIter, int[] colors, int startY, int endY) {
            this.pixels = pixels; this.colors = colors;
            this.w = w; this.h = h; this.scale = scale;
            this.cx = cx; this.cy = cy;
            this.maxIter = maxIter; this.startY = startY; this.endY = endY;
        }

        @Override
        protected void compute() {
            if (endY - startY <= THRESHOLD) {
                computeRows();
            } else {
                int mid = (startY + endY) / 2;
                invokeAll(
                    new RenderTask(pixels, w, h, scale, cx, cy, maxIter, colors, startY, mid),
                    new RenderTask(pixels, w, h, scale, cx, cy, maxIter, colors, mid, endY)
                );
            }
        }

        private void computeRows() {
            for (int j = startY; j < endY; j++) {
                for (int i = 0; i < w; i++) {
                    double cr = (i - 0.5 * w) / scale + cx;
                    double ci = -(j - 0.5 * h) / scale + cy;

                    // Skip cardioid and period-2 bulb — big speedup at default zoom
                    double q = (cr - 0.25) * (cr - 0.25) + ci * ci;
                    if (q * (q + (cr - 0.25)) < 0.25 * ci * ci ||
                        (cr + 1) * (cr + 1) + ci * ci < 0.0625) {
                        pixels[j * w + i] = 0; // black interior
                        continue;
                    }

                    double zr = 0, zi = 0, zR, zI;
                    int iter;
                    for (iter = 0; iter < maxIter; iter++) {
                        zR = zr * zr - zi * zi + cr;
                        zI = 2 * zr * zi + ci;
                        zr = zR; zi = zI;
                        if (zr * zr + zi * zi > 4.0) break;
                    }

                    int color;
                    if (iter == maxIter) {
                        color = 0; // interior black
                    } else {
                        // Smooth coloring
                        iter++;
                        zR = zr*zr - zi*zi + cr; zI = 2*zr*zi + ci; zr = zR; zi = zI;
                        iter++;
                        zR = zr*zr - zi*zi + cr; zI = 2*zr*zi + ci; zr = zR; zi = zI;
                        double mag = Math.sqrt(zr * zr + zi * zi);
                        double value = iter - (Math.log(Math.log(mag)) / log2);
                        value = value / maxIter;
                        if (value < 0) value = 0;
                        if (value > 1) value = 1;

                        // Use custom color array if provided, else use built-in table
                        if (colors != null) {
                            int idx = (int)(value * (colors.length - 1));
                            color = colors[Math.min(idx, colors.length - 1)];
                        } else {
                            int idx = (int)(value * COLOR_TABLE_SIZE);
                            color = colorTable[Math.min(idx, COLOR_TABLE_SIZE - 1)];
                        }
                    }
                    pixels[j * w + i] = color;
                }
            }
        }
    }

    // -----------------------------------------------------------------------
    // Keep all original methods below so nothing else breaks
    // -----------------------------------------------------------------------

    public static double[] setScaling(int x, int y, int w, int h, 
                                       double xfactor, double yfactor) {
        double[] xy = new double[2];
        xy[0] = (y - w / 2) * xfactor / w;
        xy[1] = (x - h / 2) * yfactor / w;
        return xy;
    }

    public static double[] setScalingDbl(double x, double y, int w, int h, 
                                          double xfactor, double yfactor) {
        double[] xy = new double[2];
        xy[0] = (y - w / 2) * xfactor / w;
        xy[1] = (x - h / 2) * yfactor / w;
        return xy;
    }

    // Original getMandlebrotNew kept for compatibility
    public static Double[][] getMandlebrotNew(int w, int h, double scale, 
                                               double[] center, int maxIter) {
        double cr, ci, zr, zi, zR, zI, value;
        int i, j, iter;
        int s = w * h;
        Double[][] mbs = new Double[3][];
        mbs[0] = new Double[s];
        mbs[1] = new Double[s];
        mbs[2] = new Double[s];
        int count = 0;

        for (i = 0; i < w; i++) {
            for (j = 0; j < h; j++) {
                cr = (i - 0.5 * w) / scale + center[0];
                ci = -(j - 0.5 * h) / scale + center[1];
                zr = 0.0; zi = 0.0;
                for (iter = 0; iter < maxIter; iter++) {
                    zR = zr * zr - zi * zi + cr;
                    zI = 2 * zr * zi + ci;
                    zi = zI; zr = zR;
                    if (zi * zi + zr * zr > 4.0) break;
                }
                if (iter == maxIter) {
                    value = 0.0;
                } else {
                    iter++; zR = zr*zr - zi*zi + cr; zI = 2*zr*zi + ci; zi = zI; zr = zR;
                    iter++; zR = zr*zr - zi*zi + cr; zI = 2*zr*zi + ci; zi = zI; zr = zR;
                    value = Math.sqrt(zi * zi + zr * zr);
                    value = iter - (Math.log(Math.log(value)) / Math.log(2.0));
                    value = value / (double) maxIter;
                    mbs[0][count] = (double) i;
                    mbs[1][count] = (double) j;
                    mbs[2][count] = (double) iter;
                    count++;
                }
            }
        }
        return mbs;
    }

    public static double[][] getMandlebrotSet(int w, int h, int max, 
                                               double sx, double sy) {
        int count = 0;
        int s = w * h;
        double[][] mbs = new double[3][s];
        double c_re, c_im;
        int z = 0;
        for (int r = 0; r < h; r++) {
            for (int c = 0; c < w; c++) {
                double[] scale = setScaling(r, c, w, h, sx, sy);
                c_re = scale[0]; c_im = scale[1];
                double x = 0, y = 0;
                int i = 0;
                while (x * x + y * y <= 4 && i < max) {
                    double x_new = x * x - y * y + c_re;
                    y = 2 * x * y + c_im;
                    x = x_new; i++;
                }
                if (i < max) {
                    count++;
                    mbs[0][z] = c; mbs[1][z] = r; mbs[2][z] = i; z++;
                }
            }
        }
        System.out.print(count + " for MB ");
        return mbs;
    }

    public static int[][] getMandlebrotInt(int w, int h, int max, 
                                            double sx, double sy) {
        int count = 0;
        int s = w * h;
        int[][] mbs = new int[3][s];
        double c_re, c_im;
        int z = 0;
        for (int r = 0; r < h; r++) {
            for (int c = 0; c < w; c++) {
                double[] scale = setScaling(r, c, w, h, sx, sy);
                c_re = scale[0]; c_im = scale[1];
                double x = 0, y = 0;
                int i = 0;
                while (x * x + y * y <= 4 && i < max) {
                    count++;
                    double x_new = x * x - y * y + c_re;
                    y = 2 * x * y + c_im;
                    x = x_new; i++;
                }
                if (i < max) {
                    mbs[0][z] = c; mbs[1][z] = r; mbs[2][z] = i; z++;
                }
            }
        }
        System.out.println("Count of mbset=" + count);
        return mbs;
    }

    public void run() {
        try {
            System.out.println("Thread for Gen " + Thread.currentThread().getId() + " is running");
        } catch (Exception e) {
            System.out.println("Exception is caught" + e);
        }
    }
}