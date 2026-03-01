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
public class DrawFibonacci extends JPanel{
	//dimension values
	public static int width=1920;
    public static int height=1080;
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
    
	//misc vals
	private static String imagePath="";
	public static String currentFunction;
	private String[] images;
	int count=0;
	private String[] gif = new String[10];
	private int gifTimeValue=1000;
	static AffineTransformOp scaleOp;
	/** The center point of the image */
	private double[] center = {0.0,0.0};
	private double scale = 200.0; // scale = pixels / unit 
	private double scaleRate = 0.04; // 0 = no change, 1 = double or halve

	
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
	private AffineTransform old;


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
		float Sat=0.001f;
		float sMax=6f;
		float Bright=0.01f;
		float bMax=2f;
		float Hrange=0.001f;
		float Srange=0.0002f;
		float Brange=0.02f;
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
	
	
	public DrawFibonacci(int width, int height) {
		super(true);
		setPreferredSize(new Dimension(width, height));
		DrawFibonacci.width=width;
		DrawFibonacci.height=height;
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
	
        TestGui.mw.addMessage("width ",String.valueOf(DrawFibonacci.width));
		TestGui.mw.addMessage("height ",String.valueOf(DrawFibonacci.height));
		TestGui.mw.addMessage("scale: ",String.valueOf(scale));
        TestGui.mw.repaint();
	}
	class MyMouse extends MouseAdapter {

	    private DrawFibonacci drawPanel;

	    public MyMouse(DrawFibonacci drawPanel) {
	        this.drawPanel = drawPanel;
	    }
	    @Override
        public void mouseWheelMoved(MouseWheelEvent e) {
           updateMessages();
        }
	    @Override
	    public void mousePressed(MouseEvent e) {
	    	/*if(currentFunction=="mb") {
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
					setColorMap(lineList.size());
					draw("mb");
					repaint();
				}
			    updateMessages();
			    autoLog();
	    	}else {*/
	    		int w = width;
				int h = height;
				double scaleNew=0;
				if (e.getButton() == MouseEvent.BUTTON1){  // LEFT CLICK  --  zoom in
					scaleNew = scale*(1.0+scaleRate);
					center[0] = (e.getX()-0.5*w)*(1/scale - 1/scaleNew) + center[0];
					center[1] = -(e.getY()-0.5*h)*(1/scale - 1/scaleNew) + center[1];
					scale = scaleNew;
					draw("Sunflower");
					repaint();
					scaleValue+=0.001;
					repaint();
				} else if(e.getButton() == MouseEvent.BUTTON3) { // RIGHT CLICK -- zoom out
					scaleNew = scale*(1.0-scaleRate);
					center[0] = (e.getX()-0.5*w)*(1/scale - 1/scaleNew) + center[0];
					center[1] = -(e.getY()-0.5*h)*(1/scale - 1/scaleNew) + center[1];
					scale = scaleNew;
					draw("Sunflower");
					repaint();
					scaleValue-=0.001;
					repaint();
				}else if(e.getButton() == MouseEvent.BUTTON2) { // MIDDLE CLICK -- change color
					setColorMap(lineList.size());
					draw("Sunflower");
					repaint();
				}
			    updateMessages();
	    	//}
	    }

	    @Override
	    public void mouseDragged(MouseEvent e) {
	    }

	    @Override
	    public void mouseReleased(MouseEvent e) {
	    }

	}
	public void draw(String currentFunction) {
		switch(currentFunction) {
		case "Sunflower":
    		try {
				fibCoords=c.sunflower(width,height,scale,center);
				lineList=setupPoints(fibCoords,width,height,0,0);
				if(colors==null)
					setColorMap(fibCoords.length);
				rotate2=true;
				scaleValue+=0.0001;
				repaint();
    		}catch(NullPointerException npe) {
    			npe.printStackTrace();
    		}
    		break;
		case "Galaxy":
			try {
				fibCoords=c.galaxy(width,height,scale,center);
				lineList=setupPoints(fibCoords,width,height,0,0);
				if(colors==null)
					setColorMap(fibCoords.length);
				rotate2=true;
				scaleValue+=0.001;
				repaint();
    		}catch(NullPointerException npe) {
    			npe.printStackTrace();
    		}
			break;
		case "Spiral":
			try {
				fibCoords=c.spiral(width,height,scale,center);
				lineList=setupPoints(fibCoords,width,height,0,0);
				if(colors==null)
					setColorMap(fibCoords.length);
				rotate2=true;
				scaleValue+=0.001;
				repaint();
    		}catch(NullPointerException npe) {
    			npe.printStackTrace();
    		}
			break;
		case "Tubular":
			try {
				fibCoords=c.tubular(width,height,scale,center);
				lineList=setupPoints(fibCoords,width,height,0,0);
				if(colors==null)
					setColorMap(fibCoords.length);
				rotate2=true;
				scaleValue+=0.001;
				repaint();
    		}catch(NullPointerException npe) {
    			npe.printStackTrace();
    		}
			break;
		case "Wang":
			try {
				fibCoords=c.wang(width,height,scale,center);
				lineList=setupPoints(fibCoords,width,height,0,0);
				if(colors==null)
					setColorMap(fibCoords.length);
				rotate2=true;
				scaleValue+=0.001;
				repaint();
    		}catch(NullPointerException npe) {
    			npe.printStackTrace();
    		}
			break;
		case "Wave":
			try {
				fibCoords=c.wave(width,height,scale,center);
				lineList=setupPoints(fibCoords,width,height,0,0);
				if(colors==null)
					setColorMap(fibCoords.length);
				rotate2=true;
				scaleValue+=0.001;
				repaint();
    		}catch(NullPointerException npe) {
    			npe.printStackTrace();
    		}
			break;
		case "RainbowRoad":
			try {
				fibCoords=c.rainbowroad(width,height,scale,center);
				lineList=setupPoints(fibCoords,width,height,0,0);
				if(colors==null)
					setColorMap(fibCoords.length);
				rotate2=true;
				scaleValue+=0.001;
				repaint();
    		}catch(NullPointerException npe) {
    			npe.printStackTrace();
    		}
			break;
		case "Fountain":
			try {
				fibCoords=c.fountain(width,height,scale,center);
				lineList=setupPoints(fibCoords,width,height,0,0);
				if(colors==null)
					setColorMap(fibCoords.length);
				rotate2=true;
				scaleValue+=0.001;
				repaint();
    		}catch(NullPointerException npe) {
    			npe.printStackTrace();
    		}
			break;
		case "Taurua":
			try {
				fibCoords=c.taurus(width,height,scale,center);
				lineList=setupPoints(fibCoords,width,height,0,0);
				if(colors==null)
					setColorMap(fibCoords.length);
				rotate2=true;
				scaleValue+=0.001;
				repaint();
    		}catch(NullPointerException npe) {
    			npe.printStackTrace();
    		}
			break;
		case "Coolx":
			try {
				fibCoords=c.coolx(width,height,scale,center);
				lineList=setupPoints(fibCoords,width,height,0,0);
				if(colors==null)
					setColorMap(fibCoords.length);
				rotate2=true;
				scaleValue+=0.001;
				repaint();
    		}catch(NullPointerException npe) {
    			npe.printStackTrace();
    		}
			break;
		case "Cooly":
			try {
				fibCoords=c.cooly(width,height,scale,center);
				lineList=setupPoints(fibCoords,width,height,0,0);
				if(colors==null)
					setColorMap(fibCoords.length);
				rotate2=true;
				scaleValue+=0.001;
				repaint();
    		}catch(NullPointerException npe) {
    			npe.printStackTrace();
    		}
			break;
		case "Test1":
			try {
				fibCoords=c.test(width,height,scale,center);
				lineList=setupPoints(fibCoords,width,height,0,0);
				if(colors==null)
					setColorMap(fibCoords.length);
				rotate2=true;
				scaleValue+=0.001;
				repaint();
    		}catch(NullPointerException npe) {
    			npe.printStackTrace();
    		}
			break;
		case "Test2":
			try {
				fibCoords=c.test2(width,height,scale,center);
				lineList=setupPoints(fibCoords,width,height,0,0);
				if(colors==null)
					setColorMap(fibCoords.length);
				rotate2=true;
				scaleValue+=0.001;
				repaint();
    		}catch(NullPointerException npe) {
    			npe.printStackTrace();
    		}
			break;
		case "Test3":
			try {
				fibCoords=c.test3(width,height,scale,center);
				lineList=setupPoints(fibCoords,width,height,0,0);
				if(colors==null)
					setColorMap(fibCoords.length);
				rotate2=true;
				scaleValue+=0.001;
				repaint();
    		}catch(NullPointerException npe) {
    			npe.printStackTrace();
    		}
			break;
			default:
				System.out.println("No function selected");
				break;
		}
	}
    public BufferedImage rotateImag (BufferedImage imag, int n) { //n rotation in gradians
        double rotationRequired = Math.toRadians (n);
        double locationX = imag.getWidth() / 2;
        double locationY = imag.getHeight() / 2;
        AffineTransform tx = AffineTransform.getRotateInstance(rotationRequired, locationX, locationY);
        AffineTransformOp op = new AffineTransformOp(tx, AffineTransformOp.TYPE_BILINEAR);         
       BufferedImage newImage =new BufferedImage(imag.getWidth(), imag.getHeight(), imag.getType()); //20, 20 is a height and width of imag ofc
       op.filter(imag, newImage);
       return(newImage);
     }
	private void autoLog() {
		  now = LocalDateTime.now();
   	   new Thread(new Runnable() {
     			public void run() {
     				save("C:\\Users\\andy\\Desktop\\imges\\autoLog\\mb\\" + now.format(formatter) + ColorMap.generateRandomInt(1, 1000) + ".png");
     			}
     		 }).run();
	}
	public void makeGif() {
		   String path=new String("C:\\Users\\andy\\Desktop\\imges\\autoLog\\mb\\");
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
    	Graphics2D g2d = (Graphics2D) g.create();
    	Graphics2D g2=scaledI.createGraphics();
    	Composite originalComposite = g2.getComposite();
    	AffineTransform at = new AffineTransform();
    	g2d.setBackground(Color.white);
    	g2d.clearRect(0, 0, width, height);
    	
    	g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    	g2d.setRenderingHint(RenderingHints.KEY_RENDERING,
				   	RenderingHints.VALUE_RENDER_QUALITY);
    	g2d.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL,
				   RenderingHints.VALUE_STROKE_PURE);
	
    	g2.setComposite(makeComposite(AlphaComposite.DST,1f));
    	g2.setComposite(originalComposite);
    	if(scaleValue!=1.0) {
    		scaled=true;
    	}else {
			scaled=false;
    	}
    	if(lineList!=null) {
    		for(int i=0;i<lineList.size();i++) {
    			old = g2.getTransform();
    			g2.setComposite(makeComposite(AlphaComposite.SRC,alpha));
    			g2.draw(lineList.get(i));
    			g2.setPaint(colors[i]);
    			g2.setTransform(old);
    			old = g2.getTransform();
    		}	
    		if(rotate2)
    			scaledI=rotateImag(scaledI,15);
			   	//scaledI=rescale(scaledI,scaleValue);
    		scaledI=rescale(scaledI,scale);
			   	g2d.drawImage(scaledI,0,0, null);
    	}
    	g2d.dispose();
	}
	public ArrayList<Line2D> setupPoints(double[][] fibNums,int width,int height,double xo,double yo) {
		lineList=new ArrayList<Line2D>();
		long startTime = System.nanoTime();
		int count=0;
		int n = fibNums.length;
			for (int i = 1; i < n-1; i++) {
				lineList.add(new Line2D.Double((fibNums[i][0]+width/2)+xo,(fibNums[i][1]+height/2)+yo,
						(fibNums[i][0]+width/2)+xo,(fibNums[i][1]+height/2)+yo));
				count++;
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
