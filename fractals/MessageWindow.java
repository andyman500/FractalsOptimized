package fractals;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.AffineTransform;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.plaf.basic.BasicInternalFrameUI;
	 
public class MessageWindow extends JInternalFrame{
	DrawMessage d;
	public static int width=300;
	public static int height=400;
	private static Dimension screenSize;
	public MessageWindow() {
		setOpaque(false);
		setPreferredSize(new Dimension(width,height));
		pack();
		screenSize = Toolkit.getDefaultToolkit().getScreenSize();
	    setBounds(screenSize.width-getWidth(),screenSize.height-getHeight() ,getWidth(),getHeight());
	    d=new DrawMessage("Message Window");
	    setContentPane(d);
	    putClientProperty("JInternalFrame.isPalette", Boolean.TRUE);
	    getRootPane().setWindowDecorationStyle(JRootPane.NONE);
	    ((BasicInternalFrameUI) this.getUI()).setNorthPane(null);
	    this.setBorder(null);
	    JLayeredPane lp=new JLayeredPane();
	    lp.add(this,JLayeredPane.POPUP_LAYER);
	    setVisible(true);
   }
	public void scaleH(int h) {
		
		height+=h;
		//setPreferredSize(new Dimension(width,height));
		setSize(width,height);
		setBounds(screenSize.width-getWidth(),screenSize.height-getHeight() ,getWidth(), getHeight());
		//setPreferredSize(new Dimension(width,height+h));
	}
	public void scaleW(int w) {
		width+=w;
		setSize(width,height);
		//setPreferredSize(new Dimension(width,height));
		setBounds(screenSize.width-getWidth(),screenSize.height-getHeight() ,getWidth(), getHeight());
	}
   public void addMessage(String msgTitle,String msgValue) {
	   d.setMessage(msgTitle,msgValue);
   }
   public void clearMessages() {
	   d.msgTitle.clear();
	   d.msgValue.clear();
   }
   /** DrawCanvas (inner class) is a JPanel used for custom drawing */
   public class DrawMessage extends JPanel {
	   	FontMetrics fm;
		//private AffineTransform old;
		int msgWidth=0;
		int msgAscent=0;
	  	int msgX=0;
		int msgY=0;
		ArrayList<ArrayList<String>> msglist= new ArrayList();
		String msg;
		ArrayList<String> msgTitle;
		ArrayList<String> msgValue;
		
		public DrawMessage(String mesg) {
			msg=new String(mesg);
			msgTitle=new ArrayList<String>();
			msgValue=new ArrayList<String>();
			msglist.add(msgTitle);
			msglist.add(msgValue);
		}
		public void setMessage(String title,String value) {
			msgTitle.add(title);
			msgValue.add(value);
		}
		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);
			Graphics2D g2d=(Graphics2D)g.create();
			g2d.setFont(new Font(Font.DIALOG, Font.BOLD, 12));
			fm=g2d.getFontMetrics();
		  	g2d.setPaint(Color.yellow);
	        
		    int msgAscent = fm.getAscent();
		    int msgY = msgAscent;
		    for(int i=0;i<msglist.get(0).size();i++) {
		         int msgWidth = fm.stringWidth(msglist.get(0).get(i) + msglist.get(1).get(i));
		         int msgX = width/2 - msgWidth;
		    	g2d.drawString(msglist.get(0).get(i) + " " + msglist.get(1).get(i), msgX, msgY);
		    	msgY+=fm.getAscent();
		    	if(msgY>height)
		    		scaleH(msgY+msglist.get(0).size());
		    	if(msgX>width)
		    		scaleW(msgX);
		    }
			g2d.dispose();
		}
   }
}
