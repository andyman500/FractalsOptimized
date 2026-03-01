package fractals;

import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Composite;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.AffineTransform;
import java.awt.geom.Line2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.Logger;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
class Draw extends BufferedImage{
//class Draw extends JPanel{
	private Graphics2D g2d;
	private double[][] dba;
	
	private static Color[] colors;
	private float penSize=1f;
	private int width, height;
	private static ArrayList<Line2D> lineList;
	private int frame = 0;
	private int[] col;
	private int mbMax=10;
	//private DrawMB dmb;
	private Composite originalComposite;
	
	private Logger log;
	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yy-MM-dd_HH:mm:ss:SSS");
	private double zoom = 1d;
	private Double[][] mbs;
	public void setZoom(double z) {
		zoom=z;
	}
	public double getZoom() {
		return zoom;
	}
	public Draw(Double[][] d,int width, int height, float penSize) {
		super(width, height, BufferedImage.TYPE_INT_RGB);
		//super(true);
		//setPreferredSize(new Dimension(width, height));
		//super(width, height, BufferedImage.TYPE_INT_RGB);
		this.width=width;
		this.height=height;
		this.penSize=penSize;
		//dmb=new DrawMB(Mandlebrot.getMandlebrotDbl(width,height,1000,4.0,4.0,0,0,0,0),1000);
		//dmb.paintMbImage();
		//ImageIcon img = new ImageIcon(dmb);
		//JLabel label=new JLabel(img);
		//add(label);
		this.mbs=d;
		setColorMap(d[0].length);
		setupPointsMB(d,width,height,
					  colors,0,0,0,0);
		configLogging(); 
	}
		//this.dba=d;
		//setupPoints(d,width,height,0,0);
		//setColorMap(d.length);
		//configLogging();
		//msg = "Welcome to Andy's Fibonnacci Fractals";
		
	//}
	
	//public void paintMb() {
	//	dmb.paintMbImage();
	//}
	//class DrawMB extends BufferedImage{
		
		//public DrawMB(Double[][] d,int mbMax) {
			//super(width, height, BufferedImage.TYPE_INT_RGB);
			//this.width=width;
			//this.height=height;
			//this.penSize=penSize;

			//msg = "Welcome to Andy's Mandlebrot Fractals";
		//}
	
	public void setColorMap(int size) {	
		//colors=ColorMap.genBetterRandomColorMap(size);
		colors=ColorMap.mbColorMap(size);
	}	
	public void paintImage() {
		g2d=createGraphics();
		init();
		
		if (frame == lineList.size() - 1) {
			frame = 0;
			g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.CLEAR, 0.0f));
			g2d.fillRect(0, 0, getWidth(), getHeight());
	        setColorMap(dba.length);
		}
		else
			frame++;
		g2d.setPaint(colors[frame]);
		g2d.draw(lineList.get(frame));
		g2d.dispose();
	}
	public void paintMbImage() {
		g2d=createGraphics();
		double width = getWidth();
        double height = getHeight();
        double zoomWidth = width * zoom;
        double zoomHeight = height * zoom;
        double anchorx = (width - zoomWidth) / 2;
        double anchory = (height - zoomHeight) / 2;
        AffineTransform at = new AffineTransform();
        at.translate(anchorx, anchory);
        at.scale(zoom, zoom);
        //at.translate(-100, -100);
        g2d.setTransform(at);
		init();
		//addMessage(msg);
		setColorMap(mbs[0].length);
		for(int i=0;i<lineList.size();i++) {
			g2d.setPaint(colors[col[i]]);
			g2d.draw(lineList.get(i));
		}
		g2d.dispose();
	}
	public void clear() {
		frame=0;
		g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.CLEAR, 0.0f));
		g2d.fillRect(0, 0, getWidth(), getHeight());
		setColorMap(mbs[0].length);
	}
	public void init() {
		renderHq();
		//setBackground();
		g2d.setStroke(new BasicStroke(penSize));
	}
	private void setBackground() {
		g2d.setComposite(makeComposite(AlphaComposite.DST,1f));
		g2d.setPaint(Color.white);
		g2d.fillRect(0, 0, width, height);
		g2d.setComposite(originalComposite);
	}
	private void renderHq() {
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2d.setRenderingHint(RenderingHints.KEY_RENDERING,
				RenderingHints.VALUE_RENDER_QUALITY);
		g2d.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL,
				RenderingHints.VALUE_STROKE_PURE);
	}
    private AlphaComposite makeComposite(int type,float alpha) {
    	return(AlphaComposite.getInstance(type, alpha));
    	//Composite originalComposite = g.getComposite();
  		//g.setComposite(makeComposite(alpha));
  		//g.setComposite(originalComposite);
    }
	public ArrayList<Line2D> setupPoints(double[][] fibNums,int width,int height,double xo,double yo) {
		lineList=new ArrayList<Line2D>();
		int n = fibNums.length;
			for (int i = 1; i < n-1; i++) {
				lineList.add(new Line2D.Double((fibNums[i][0]+width/2)+xo,(fibNums[i][1]+height/2)+yo,
						(fibNums[i][0]+width/2)+xo,(fibNums[i][1]+height/2)+yo));
			}
			return lineList;
	}
	public ArrayList<Line2D> setupPointsMB(Double[][] mb,int x,int y,Color[] c,double xo,double yo,int x1, int y1) {
		lineList=new ArrayList<Line2D>();
		col=new int[mb[0].length];
		long startTime = System.nanoTime();
		int count=0;
		
		for (int i = x1; i < mb[0].length; i++) {
			if(mb[0][i]!=null  && mb[1][i]!=null  & mb[2][i]!=null) {
			//if(!redraw)
			//	log.log(Level.INFO,mb[0][i] + " , " + mb[1][i]);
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

	private void configLogging() {
		//logging
		formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HHmmss");
		MyLogger obj = new MyLogger(); 
		obj.makeInfoLog();
		LogManager lgmngr = LogManager.getLogManager(); 
		log= lgmngr.getLogger(Logger.GLOBAL_LOGGER_NAME); 
		FileHandler fileHandler;
		try {
			fileHandler = new FileHandler("Newfractal.log");
			log.addHandler(fileHandler);
			fileHandler.setFormatter(new CustomRecordFormatter()); 
		} catch (SecurityException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		log.log(Level.OFF, "Welcome to fractal log");
	}
//}//end class drawMB

}//end class draw

