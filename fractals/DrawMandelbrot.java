package fractals;

import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Composite;
import java.awt.Dimension;
import java.awt.FileDialog;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.AffineTransform;
import java.awt.geom.Line2D;
import java.awt.geom.NoninvertibleTransformException;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
import java.awt.image.DirectColorModel;
import java.awt.image.WritableRaster;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.time.format.DateTimeFormatter;
import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.Timer;

@SuppressWarnings("serial")
public class DrawMandelbrot extends JPanel{
	
	//dimension values
	public static int width=1920;
    public static int height=1080;
	public static double w2=320;
	public static double h2=200;
	//drawing set values
	private static float alpha=1.0f;
	float diff = -0.02f;
	private static float scaleRange1=1f;
	private static float scaleRange2=1f;
	private static float penSize=1f;
	private static float bgroundAlpha=0.5f;
	private static float fgroundAlpha=0.5f;
	private static double scaleValue=1.0;
	private static int ovalWidth=100;
	private static int ovalHeight=100;
	private static double xOffset=0;
	private static double yOffset=0;
	private static int loop=1;
	//rotation values
	public static double theta=Math.toRadians(0);
	private static int piDiv=16;
	public static double dtheta=Math.toRadians(Math.PI/piDiv);
	private static int rotDegrees=15;
	//mb values
	public static double mbScaleX=4.0;
	public static double mbScaleY=4.0;
	public double mbScaleValue=4.0;
	float mbDiff = -0.02f;
	public static Double[][] mbSetCoords;
	public static Double[][] mbSetCoords2;
    //private static int mbMax=50;
    public static double imgStartX=0;
    public static double imgStartY=0;
    
	/** Conversion between pixels and real numbers */
	private double scale = 280.0; // scale = pixels / unit 
	/** How much to change scale on each click */
	private double scaleRate = 0.4; // 0 = no change, 1 = double or halve
	/** How many pixels to move with each key press */
	private int panRate = 25;
	/** Maximum number of iterations */
	private int maxIter = 1000;
	/** The center point of the image */
	private double[] center = {0.0,0.0};
    
	//misc vals
	private static String imagePath="";
	public static String currentFunction;
	private String[] images;
	int count=0;
	private String[] gif = new String[10];
	private int gifTimeValue=1000;
	static AffineTransformOp scaleOp;
	//options
	private static boolean autoLog=false;
    public static boolean rotate=false;
    public static boolean autoScale=false;
    static boolean firstTime=true;
	public static boolean repaint=false;
	public static boolean scaled=false;
	public static boolean rotate2=false;
	public static boolean autoAlpha=false;
	public static boolean autoXoffset=false;
	public static boolean autoYoffset=false;
	public static boolean rotate3=false;
	public static boolean redraw=false;
	//color values and objs
	private static double[][] d;
	private static Color[] colors;
	private int[] col;
    int mouseX = 0;
	int mouseY = 0;
	LocalDateTime now;
	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yy-MM-dd_HHmmssSSS");
	//graphics objects
	static BufferedImage onscreenImage=null;
	static Graphics2D offscreenImage=null;
	BufferedImage scaledI;
	//mandlebrot set/gets
	public static double getMbScaleY() {
		return mbScaleY;
	}
	public static void setMbScaleX(double x) {
		mbScaleX=x;
	} 
	public static double getMbScaleX() {
		return mbScaleX;
	}
	public static void setMbScaleY(double y) {
		mbScaleY=y;
	} 
	public static int getDegrees() {

		return rotDegrees;
	}
	public static void setDegrees(int d) {
		rotDegrees=d;
	}
	public static float[] getScaleRange() {
		float[] f= new float[2];
		f[0]=scaleRange1;
		f[1]=scaleRange2;
		return f;
	}
	public static void setScaleRange(float f1, float f2) {
		scaleRange1=f1;
		scaleRange2=f2;
	}
    public static int getLoopCount() {
    	return loop;
    }
    public static void setLoopCount(int c) {
    	loop=c;
    }
	public static double getXoffset() {
		//return ogX;
		return xOffset;
	}
	public static void setXoffset(double x) {
		//ogX=x;
		xOffset=x;
	}
	public static double getYoffset() {
		//return ogY;
		return yOffset;
	}
	public static void setYoffset(double y) {
		//ogY=y;
		yOffset=y;
	}
	private static double getScaleValue() {
		return scaleValue;
	}
	private static void setScaleValue(double sv) {
		scaleValue=sv;
	}
	private static int getOvalWidth() {
		return ovalWidth;
	}
	private static void setOvalWidth(int ow) {
		ovalWidth=ow;
	}
	private static void setOvalHeight(int oh) {
		ovalHeight=oh;
	}
	private static int getOvalHeight() {
		return ovalHeight;
	}
	private static void enableAutoLog() {
		autoLog=true;
	}
	public void disableAutoLog() {
		autoLog=false;
	}
	private static String getAutoLog() {
		return imagePath;
	}
	private static void setAutoLog(String path) {
		imagePath=path;
	}
	private static double getTheta() {
		return theta;
	}
	private static void setTheta(int t) {
		theta=t;
	}
	private static int getDeltaTheta() {
		return piDiv;
	}
	public static void setFunction(String s) {
		currentFunction=s;
	}
	private static void setDeltaTheta(int dt) {
		piDiv=dt;
	}
	public static float getAlpha() {
		return alpha;
	}
	public static void setAlpha(float a) {
		alpha=a;
	}
	public static void setColorMap(int size) {	
		//colors=ColorMap.genBetterRandomColorMap(size);
		//colors=ColorMap.mbColorMap(size);
		//float Sat=0.001f;
		float Sat=0.1f;
		float sMax=6f;
		//float Bright=0.01f;
		float Bright=0.3f;
		//float bMax=2f;
		float bMax=8f;
		//float Hrange=0.001f;
		float Hrange=0.001f;
		float Srange=0.0002f;
		//float Srange=0.0002f;
		//float Brange=0.02f;
		float Brange=0.03f;
		colors=ColorMap.mbColorMap(size,Sat,sMax,Bright,bMax,Hrange,Srange,Brange);
		//colors=ColorMap.mbColorMap(size,0.6f,1f,0.125f,1f,0.01f,0.02f,0.2f);
		
	}	
	public static Color[] getColorArray() {
		return colors;
	}
	public static Color[] getRandomColorMap(int size) {
		return ColorMap.genBetterRandomColorMap(size);
	}
	private static Color getColor(int c) {
		if(c<=colors.length)
			return colors[c];
		else
			return colors[0];
	}
	public int getImgWidth() {
		return width;
	}
	public void setImgWidth(int w) {
		width=w;
	}
	public int getImgHeight() {
		return height;
	}
	public void setImgHeight(int h) {
		height=h;
	}
	public static double[][] getCoordinates(){
		return d;
	}
	public static void setCoordinates(double[][] dr) {
		d=dr;
	}
	public static float getPenSize() {
		return penSize;
	}
	public static void setPenSize(float s) {
		penSize=s;
	}
	public int getMbSize() {
		if(lineList!=null) {
			return lineList.size();
		}else {
			return 0;
		}
	}
	
	
	private ArrayList<Line2D> lineList;
	private Double[][] coords;
	public double[][] fibCoords;
	private Circles c;
	
	
	public DrawMandelbrot(int width, int height) {
		super(true);
		setPreferredSize(new Dimension(width, height));
		DrawMandelbrot.width=width;
		DrawMandelbrot.height=height;
		setSize((int)(4.5*scale),(int)(4.5*scale));
	    updateMessages();
	    MyMouse myMouse = new MyMouse(this);
	    this.addMouseListener(myMouse);
	    this.addMouseMotionListener(myMouse);
	    this.addMouseWheelListener(myMouse);
	    c=new Circles();
	    scaledI = new BufferedImage(width,height,BufferedImage.TYPE_INT_ARGB);
    }	
	private void updateMessages() {
        TestGui.mw.clearMessages();
	
        TestGui.mw.addMessage("width ",String.valueOf(DrawMandelbrot.width));
		TestGui.mw.addMessage("height ",String.valueOf(DrawMandelbrot.height));
		TestGui.mw.addMessage("scale: ",String.valueOf(scale));
        TestGui.mw.repaint();
	}
	class MyMouse extends MouseAdapter {

	    private DrawMandelbrot drawPanel;

	    public MyMouse(DrawMandelbrot drawPanel) {
	        this.drawPanel = drawPanel;
	    }
	    @Override
        public void mouseWheelMoved(MouseWheelEvent e) {
           updateMessages();
        }
	    @Override
	    public void mousePressed(MouseEvent e) {
		    	int w = width;
				int h = height;
				double scaleNew=0;
				if (e.getButton() == MouseEvent.BUTTON1){  // LEFT CLICK  --  zoom in
					scaleNew = scale*(1.0+scaleRate);
					center[0] = (e.getX()-0.5*w)*(1/scale - 1/scaleNew) + center[0];
					center[1] = -(e.getY()-0.5*h)*(1/scale - 1/scaleNew) + center[1];
					scale = scaleNew;
					draw("mb");
					repaint();
				} else if(e.getButton() == MouseEvent.BUTTON3) { // RIGHT CLICK -- zoom out
					scaleNew = scale*(1.0-scaleRate);
					center[0] = (e.getX()-0.5*w)*(1/scale - 1/scaleNew) + center[0];
					center[1] = -(e.getY()-0.5*h)*(1/scale - 1/scaleNew) + center[1];
					scale = scaleNew;
					draw("mb");
					repaint();
				}else if(e.getButton() == MouseEvent.BUTTON2) { // MIDDLE CLICK -- change color
				    colors = null; // force fresh random color map
				    setColorMap(maxIter * 2);
				    draw("mb");
				    repaint();
				}
			    updateMessages();
			    //autoLog();
	    }

	    @Override
	    public void mouseDragged(MouseEvent e) {
	    }

	    @Override
	    public void mouseReleased(MouseEvent e) {
	    }

	}
	public void draw(String currentFunction) {
	    switch (currentFunction) {
	        case "mb":
	            try {
	                if (colors == null)
	                    setColorMap(maxIter * 2);

	                System.out.println("colors length: " + colors.length);
	                System.out.println("colors[0]: " + colors[0]);
	                System.out.println("colors[100] RGB: " + Integer.toHexString(colors[100].getRGB()));

	                int[] colorInts = new int[colors.length];
	                for (int i = 0; i < colors.length; i++)
	                    colorInts[i] = colors[i].getRGB();

	                System.out.println("colorInts[100]: " + Integer.toHexString(colorInts[100]));

	                onscreenImage = Mandlebrot.renderToImage(width, height, scale, center, maxIter, colorInts);
	                offscreenImage = onscreenImage.createGraphics();
	                updateMessages();
	                repaint();
	            } catch (NullPointerException npe) {
	                npe.printStackTrace();
	            }
	            break;
	    }
	}
	private void autoLog() {
		  now = LocalDateTime.now();
   	   new Thread(new Runnable() {
     			public void run() {
     				save("C:\\Users\\andrew.smith\\Desktop\\imges\\autoLog\\mb\\" + now.format(formatter) + ColorMap.generateRandomInt(1, 1000) + ".png");
     			}
     		 }).run();
	}
	public void makeGif() {
		   String path=new String("C:\\Users\\andrew.smith\\Desktop\\imges\\autoLog\\mb\\");
	       File f = new File(path);
	       FilenameFilter filter = new FilenameFilter() {
	           @Override
	           public boolean accept(File f, String name) {
	               return name.endsWith(".png");
	           }
	       };
	       images = f.list(filter);
	       
	       for (String pathname : images) {
	     		if(count>=9) {
	     			try {
	     				//System.out.println(path + pathname);
	     				//images[count]="C:\\Users\\andy\\Desktop\\imges\\autoLog\\last\\" + now.format(formatter) + ColorMap.generateRandomInt(1, 1000) + ".gif";
	     				gif[count]=path + currentFunction + ColorMap.generateRandomInt(0, 1000) + ".gif";
	     				count=0;
	     				CreateGif.makeGif(gif,gifTimeValue);
	     				gif=new String[gif.length];
	     			}catch (Exception e) {
	     				e.printStackTrace();
	     			}
	     		}
	     		gif[count]=path + pathname;
	     		count++;
	       }
	}
    private AlphaComposite makeComposite(int type,float alpha) {
    	return(AlphaComposite.getInstance(type, alpha));
    	//Composite originalComposite = g.getComposite();
  		//g.setComposite(makeComposite(alpha));
  		//g.setComposite(originalComposite);
    }
	@Override
    protected void paintComponent(Graphics g) { 
	    super.paintComponent(g);
	    if (onscreenImage != null) {
	        g.drawImage(onscreenImage, 0, 0, null);
	    }
	}
	public ArrayList<Line2D> setupPointsMB(Double[][] mb,int x,int y,Color[] c,double xo,double yo,int x1, int y1) {
		lineList=new ArrayList<Line2D>();
		col=new int[mb[0].length];
		long startTime = System.nanoTime();
		int count=0;
		for (int i = x1; i < y1; i++) {
			if(mb[0][i]!=null  && mb[1][i]!=null  & mb[2][i]!=null) {
			lineList.add(new Line2D.Double(mb[0][i]+xo,mb[1][i]+yo,
											mb[0][i]+xo,mb[1][i]+yo));
			col[i]=mb[2][i].intValue();	
			count++;
			}
		}
		long endTime = System.nanoTime();
		long duration = (endTime - startTime);
		System.out.println(" set complete... " + count + " points plotted in " + duration/1000000 + "ms");
		return lineList;
	}
	public void theta() {
		setTheta(Integer.parseInt(JOptionPane.showInputDialog("Input Theta: (currently " 
	      		+ getTheta() + ")")));
	}
	public void deltatheta() {
		setDeltaTheta(Integer.parseInt(JOptionPane.showInputDialog("Input DeltaTheta: (currently " 
	      		+ getDeltaTheta() + ")")));
	}
	public void ovalsize() {
		setOvalWidth(Integer.parseInt(JOptionPane.showInputDialog("input Oval Width - Current Value = " 
		      	+ getOvalWidth() + ": ")));
		          setOvalHeight(Integer.parseInt(JOptionPane.showInputDialog("input Oval Height - Current Value = " 
		      	+ getOvalHeight() + ": ")));
	}
	public void scalevalue() {
	  	setScaleValue(Double.parseDouble((JOptionPane.showInputDialog("Input Scale: - Current Value = "
					+ getScaleValue() + ":")))); 
	}
	public void xoffset() {
		setXoffset(Integer.parseInt((JOptionPane.showInputDialog("Input X Offset: - Current Value = "
				+ getXoffset() + ":")))); 
	}
	public void yoffset() {
		setYoffset(Integer.parseInt((JOptionPane.showInputDialog("Input Y Offset: - Current Value = "
				+ getYoffset() + ":")))); 
	}
	public void loops() {
		setLoopCount(Integer.parseInt(JOptionPane.showInputDialog("Input Loop Count: (currently " 
	      		+ getLoopCount() + ")")));
	}
	public void pensize() {
		setPenSize(Float.parseFloat(JOptionPane.showInputDialog("Input Pen Size: (currently " 
	      		+ getPenSize() + ")")));
	}
	public void autolog() {
		//String s=JOptionPane.showInputDialog("Input image path(Blank for disable): - Current Value:  = "
		//		+ getAutoLog() + ":"); 
		String s="C:\\Users\\andy\\Desktop\\imges\\autoLog";
		if(s!="") {
			enableAutoLog();
			setAutoLog(s);
		}else disableAutoLog();
	}
	public void autoScale() {
		float[] f=getScaleRange();
		System.out.println("Enabling auto Scaler");
		
		//float[] f2 = new float[2];
		float f1=Float.parseFloat(JOptionPane.showInputDialog("input Range 1 - Current Value = " 
		      	+ f[0] + ": "));
		float f2=Float.parseFloat(JOptionPane.showInputDialog("input Range2 - Current Value = " 
		      	+ f[1] + ": "));
		setScaleRange(f1,f2);
		autoScale=true;
	}
	public void alpha() {
		setAlpha(Float.parseFloat(JOptionPane.showInputDialog("Input Alpha: (currently " 
	      		+ getAlpha() + ")")));
	}

    @Override
    public Dimension getPreferredSize() {
        if (isPreferredSizeSet()) {
            return super.getPreferredSize();
        }
        return new Dimension(width, height);
    }
    public static void save(String filename) {
	    validateNotNull(filename, "filename");
	    File file = new File(filename);
	    String suffix = filename.substring(filename.lastIndexOf('.') + 1);
	
	    // png files
	    if ("png".equalsIgnoreCase(suffix)) {
	        try {
	            ImageIO.write(onscreenImage, suffix, file);
	        }
	        catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	
	    // need to change from ARGB to RGB for JPEG
	    // reference: http://archives.java.sun.com/cgi-bin/wa?A2=ind0404&L=java2d-interest&D=0&P=2727
	    else if ("jpg".equalsIgnoreCase(suffix)) {
	        WritableRaster raster = onscreenImage.getRaster();
	        WritableRaster newRaster;
	        newRaster = raster.createWritableChild(0, 0, width, height, 0, 0, new int[] {0, 1, 2});
	        DirectColorModel cm = (DirectColorModel) onscreenImage.getColorModel();
	        DirectColorModel newCM = new DirectColorModel(cm.getPixelSize(),
	                                                      cm.getRedMask(),
	                                                      cm.getGreenMask(),
	                                                      cm.getBlueMask());
	        BufferedImage rgbBuffer = new BufferedImage(newCM, newRaster, false,  null);
	        try {
	            ImageIO.write(rgbBuffer, suffix, file);
	        }
	        catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	
	    else {
	        System.out.println("Invalid image file type: " + suffix);
	    }
	}
	public void save() {
		System.out.println("save method called");
		FileDialog chooser = new FileDialog(new JFrame(), "Use a .png or .jpg extension", FileDialog.SAVE);
	   chooser.setVisible(true);
	   String filename = chooser.getFile();
	   if (filename != null) {
	       save(chooser.getDirectory() + File.separator + chooser.getFile());
	   }
	}
    private static void validateNotNull(Object x, String name) {
        if (x == null) throw new IllegalArgumentException(name + " is null");
    }

    private BufferedImage rescale(BufferedImage img,double scale) {
		//if(scaledI==null)
		BufferedImage scaled = new BufferedImage(width,height,BufferedImage.TYPE_INT_ARGB);
	   double zoomWidth = width * scale;
	   double zoomHeight = height * scale;
	   double anchorx = (width - zoomWidth) / 2;
	   double anchory = (height - zoomHeight) / 2;
	   AffineTransform at = new AffineTransform();
	   at.translate(anchorx, anchory);
		 
	   at.scale(scale, scale);
	   scaleOp =new AffineTransformOp(at, AffineTransformOp.TYPE_BILINEAR);
	   //scaledI = scaleOp.filter(img, scaledI);
	   scaled=scaleOp.filter(img, scaled);
	   return scaled;
  }
}//end DrawPanel class
