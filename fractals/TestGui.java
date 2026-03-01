package fractals;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.ImageIcon;
import javax.swing.InputMap;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JComponent;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.Timer;


// Swing Program Template
@SuppressWarnings("serial")
public class TestGui extends JFrame  implements ActionListener, ItemListener{
   	public static final String TITLE = "Andy's Amazing Fractals";
   	static final int width =1024;
   	static final int height = 768;
   	//static int ifWidth=640;
   	//static int ifHeight=480;
    static int ifWidth=1920;
   	static int ifHeight=1080;
   	//gui objects
   	static JDesktopPane desktopPane;
   	private static JInternalFrame ij;
   	private static JInternalFrame ijF;
   	private JMenuBar menuBar;
	
	//checkbox menuitems
   	private JCheckBoxMenuItem cbOptionOverdraw;
   	private JCheckBoxMenuItem cbOptionRotate;
	private JCheckBoxMenuItem cbOptionRotateDrawing;
	private JCheckBoxMenuItem cbFileAutoLog;
	private JCheckBoxMenuItem cbDrawingRotate3;
	private JCheckBoxMenuItem cbOptionAutoScale;
	public static MessageWindow mw;
	//options
	private Timer t;
	private static int timerValue=100;
	//custom drawing objects
	private static DrawFibonacci drawP;
	private static DrawMandelbrot drawM;
	
	private JScrollPane jsp;
	private JScrollPane jspF;
	private Circles c;
	private String currentFunction;
   /** Constructor to setup the GUI components */
    public TestGui(){
    	super( "Andy's Amazing Fractals" );
    	//initialize gui components
    	Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    	int inset = 0;
		setBounds(inset, inset, screenSize.width - inset * 2,
				screenSize.height - inset * 2);
	   setPreferredSize(new Dimension(width,height));
	   setLayout(new BorderLayout());
	   
	   //custom objects
	   c = new Circles();
	   mw=new MessageWindow();
	   mw.getContentPane().setBackground(new Color(0,0,0,0.3f));
       mw.addComponentListener(new ComponentAdapter() {
           @Override
           public void componentResized(final ComponentEvent e) {
               super.componentResized(e);
               System.out.println("Resizing to: " + mw.getWidth() + " " + mw.getHeight());
           }
       });
       
	   currentFunction="None";
       initUI();
       
    }
	public static void main(String[] args) throws Exception{
		SwingUtilities.invokeLater(new Runnable() {
	        public void run() {
	        	TestGui f=new TestGui();
	        	f.setVisible(true);
	        	mw.setVisible(true);
	        	
	        }
	    });
	}
	private void initUI() {
	    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    desktopPane = new JDesktopPane();
	    addWindowListener(new WindowAdapter() {

			public void windowClosing(WindowEvent e) {
				System.exit(0);
			}
		});
		   
		
		
		desktopPane.add(mw);
		setContentPane(desktopPane);
	    setJMenuBar(getFractalMenuBar());
	    desktopPane.putClientProperty("JDesktopPane.dragMode", "outline");

	
	    //gui input
	    MyMouse myMouse = new MyMouse(this);
	    this.addMouseListener(myMouse);
	    this.addMouseMotionListener(myMouse);
	    
	    
	    
	    //
	}
	private JInternalFrame getInternalFrame(String title) {
		JInternalFrame iframe=new JInternalFrame("Fractals", true, true, true, true);
		iframe.setTitle(title);
		iframe.setPreferredSize(new Dimension(ifWidth,ifHeight));
		iframe.setSize(iframe.getPreferredSize());
		iframe.setResizable(true);
		iframe.pack();
		iframe.setVisible(true);
		return iframe;
	}
	private class TaskPerformer implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			if (!ijF.isShowing() && t != null && t.isRunning()) {
				t.stop();
			} else{
				//drawP.draw("Sunflower");
				drawP.draw(currentFunction);
				System.out.println("curr fun is: " + currentFunction);
				//if(!mw.isShowing())
				//	desktopPane.add(mw);
			}
		}
		
	}//end class task performer
	
	class MyMouse extends MouseAdapter {

	    private TestGui fractPane;

	    public MyMouse(TestGui fractPane) {
	        this.fractPane = fractPane;
	    }

	    @Override
	    public void mousePressed(MouseEvent e) {
	    	//fractPane.setXYCenter(e.getPoint());
	    	System.out.println(e.getPoint());
	    }

	    @Override
	    public void mouseDragged(MouseEvent e) {
	    	//fractPane.setXYCenter(e.getPoint());
	    }

	    @Override
	    public void mouseReleased(MouseEvent e) {
	    	//fractPane.setXYCenter(e.getPoint());
	    }

	}
	class CreateKeyBindings {

	    private DrawMandelbrot gui;
	    private DrawFibonacci gui2;

	    public CreateKeyBindings(DrawMandelbrot gui) {
	        this.gui = gui;
	        
//	        int condition = JComponent.WHEN_IN_FOCUSED_WINDOW;
	        int condition = JComponent.WHEN_FOCUSED;
	        //int condition = JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT;
	        InputMap inputMap = gui.getInputMap(condition);
	        ActionMap actionMap = gui.getActionMap();
	       

	        for (Direction direction : Direction.values()) {
	            KeyStroke keyStroke = KeyStroke.getKeyStroke(direction.getKey(), 0);
	            String keyString = keyStroke.toString();
	            inputMap.put(keyStroke, keyString);
	            actionMap.put(keyString, new MyKeyAction(gui, direction));
	        }
	    }
	    public CreateKeyBindings(DrawFibonacci gui2) {
	        this.gui2 = gui2;
	        
//	        int condition = JComponent.WHEN_IN_FOCUSED_WINDOW;
	        int condition = JComponent.WHEN_FOCUSED;
	        //int condition = JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT;
	        InputMap inputMap = gui2.getInputMap(condition);
	        ActionMap actionMap = gui2.getActionMap();
	       

	        for (Direction direction : Direction.values()) {
	            KeyStroke keyStroke = KeyStroke.getKeyStroke(direction.getKey(), 0);
	            String keyString = keyStroke.toString();
	            inputMap.put(keyStroke, keyString);
	            actionMap.put(keyString, new MyKeyAction(gui2, direction));
	        }
	    }
	}
	enum Direction {
	    UP(KeyEvent.VK_UP), DOWN(KeyEvent.VK_DOWN), LEFT(KeyEvent.VK_LEFT), RIGHT(KeyEvent.VK_RIGHT),
	    C(KeyEvent.VK_C),T(KeyEvent.VK_T),G(KeyEvent.VK_G),X(KeyEvent.VK_X),Y(KeyEvent.VK_Y),
	    ADD(KeyEvent.VK_ADD),SUB(KeyEvent.VK_SUBTRACT),M(KeyEvent.VK_M),N(KeyEvent.VK_N),
	    A(KeyEvent.VK_A),S(KeyEvent.VK_S),W(KeyEvent.VK_W),Q(KeyEvent.VK_Q),
	    I(KeyEvent.VK_I),O(KeyEvent.VK_O),K(KeyEvent.VK_K),L(KeyEvent.VK_L);
	    private int key;

	    private Direction(int key) {
	       this.key = key;
	    }

	    public int getKey() {
	       return key;
	    }
	 }

	 // Actions for the key binding
	 @SuppressWarnings("serial")
	 class MyKeyAction extends AbstractAction {
	    private static final int STEP_DISTANCE = 5;
	    private DrawMandelbrot gui;
	    private DrawFibonacci gui2;
	    private Direction direction;

	    public MyKeyAction(DrawMandelbrot gui, Direction direction) {
	       this.gui = gui;
	       this.direction = direction;
	    }
	    public MyKeyAction(DrawFibonacci gui2, Direction direction) {
		       this.gui2 = gui2;
		       this.direction = direction;
		    }

		@Override
		public void actionPerformed(ActionEvent arg0) {
		     switch (direction) {
		       case UP:
		    	   //fractPanel.zoomIn();
		          break;
		       case DOWN:
		    	   //fractPanel.zoomOut();
		          break;
		       case LEFT:
		    	   //fractPanel.zoomOutMb();
		          break;
		       case RIGHT:
		    	   //fractPanel.zoomInMb();
		          break;
		       case C:
		    	   //ractPanel.clear();
		    	   //revalidate();
		    	   //repaint();
		    	   DrawMandelbrot.imgStartX=0;
		    	   DrawMandelbrot.imgStartY=0;
		    	   DrawMandelbrot.h2 = DrawMandelbrot.height;
		    	   DrawMandelbrot.w2 = DrawMandelbrot.width;
		          break;
		       case T:
		    	   int size=5000;
		    		 //TestGui.setCoordinates(c.fountain(size));
		    	   //FractalPaneTest.setCoordinates(c.galaxy(size));
	
		    		 
		    	   //FractalPaneTest.setColorMap(size);
		    		 //FractalPaneTest.rotate2=true;
		    		 //FractalPaneTest.currentFunction="Galaxy";
		    		 //FractalPaneTest.autoAlpha=true;
		    	
		          break;
		       case G:
		    	  drawP.makeGif();
		    	  break;
		       case X:
		    	   //TestGui.autoXoffset=true;
		    	   //TestGui.setXoffset(TestGui.getXoffset()+0.1);
		    	  break;
		       case Y:
		    	   //FractalPaneTest.autoYoffset=true;
		    	   //FractalPaneTest.setYoffset(FractalPaneTest.getYoffset()+0.1);
		    	  break;
		       case O:
		    	   //FractalPaneTest.setMbSeedX(FractalPaneTest.getMbSeedX()+1);
		    	  break;
		       case I:
		    	   //FractalPaneTest.setMbSeedX(FractalPaneTest.getMbSeedX()-1);
		    	  break;
		       case L:
		    	   //FractalPaneTest.setMbSeedY(FractalPaneTest.getMbSeedY()+100);
		    	   //FractalPaneTest.setMbSetX(FractalPaneTest.getMbSetX()-0.01);
		    	  break;
		       case K:
		    	   //FractalPaneTest.setMbSeedY(FractalPaneTest.getMbSeedY()-100);
		    	   //FractalPaneTest.setMbSetX(FractalPaneTest.getMbSetX()+0.01);
		    	  break;
		       case M:
		    	   //FractalPaneTest.setMbMax(FractalPaneTest.getMbMax()+1);
		    	   //fractalPanel.nextMbSet(set+=1);
		    	   //FractalPaneTest.setMbSetY(FractalPaneTest.getMbSetY()+0.01);
		    	   
		    	  break;
		       case N:
		    	   //FractalPaneTest.setMbSetY(FractalPaneTest.getMbSetY()-0.01);
		    	   
		    	   //FractalPaneTest.setMbMax(FractalPaneTest.getMbMax()-1);
		    	   //fractalPanel.nextMbSet(set-=1);
		    	  break;
		       case S:
		    	   //FractalPaneTest.setMbX(FractalPaneTest.getMbX()+10);
		    	   //DrawPanel.setMbY(DrawPanel.getMbY()+0.25);
		    	   DrawMandelbrot.setMbScaleY(DrawMandelbrot.getMbScaleY()+0.25);
		    	  break;
		       case A:
		    	   //FractalPaneTest.setMbX(FractalPaneTest.getMbX()-10);
		    	   //DrawPanel.setMbY(DrawPanel.getMbY()-0.25);
		    	   DrawMandelbrot.setMbScaleY(DrawMandelbrot.getMbScaleY()-0.25);
		    	  break;
		       case Q:
		    	   //DrawPanel.setMbX(DrawPanel.getMbX()-0.25);
		    	   DrawMandelbrot.setMbScaleX(DrawMandelbrot.getMbScaleX()-0.25);
		    	   //FractalPaneTest.setMbY(FractalPaneTest.getMbY()+10);
		    	   //System.exit(0);
		    	  break;
		       case W:
		    	   //DrawPanel.setMbX(DrawPanel.getMbX()+0.25);
		    	   DrawMandelbrot.setMbScaleX(DrawMandelbrot.getMbScaleX()+0.25);
		    	   //FractalPaneTest.setMbY(FractalPaneTest.getMbY()-10);
		    	  break;
		    	  
		       default:
		    	   break;
		       }
			
		}
	 }
	 public JMenuBar getFractalMenuBar() {
			menuBar = new JMenuBar();
			JMenu file = new JMenu("File");
			JMenu edit = new JMenu("Edit");
			JMenu size = new JMenu("Size");
			JMenu functions = new JMenu("Functions");
			JMenu timer = new JMenu("Timer");
			JMenu opt = new JMenu("Options");
			JMenu drawing = new JMenu("Drawing");
			JMenu fib = new JMenu("Fibonacci");
			
			JMenuItem fileSave = new JMenuItem(" Save...   ");
			//JMenuItem fileAutolog = new JMenuItem(" AutoLog   ");
			JMenuItem editTheta = new JMenuItem(" Theta   ");
			JMenuItem editDeltaTheta = new JMenuItem(" DeltaTheta   ");
			JMenuItem editOvalSize = new JMenuItem(" Oval Size   ");
			JMenuItem editScale = new JMenuItem(" Scale   ");
			JMenuItem editAlpha = new JMenuItem(" Alpha   ");
			JMenuItem functionSunflower = new JMenuItem(" Sunflower   ");
			JMenuItem timerStart = new JMenuItem(" Timer Start   ");
			JMenuItem timerStop = new JMenuItem(" Timer Stop  ");
			JMenuItem timerValue = new JMenuItem(" Timer Value   ");
			JMenuItem editXoffset = new JMenuItem(" X Offset   ");
			JMenuItem editYoffset = new JMenuItem(" Y Offset   ");
			JMenuItem functionMandlebrot = new JMenuItem(" Mandlebrot Set   ");
			JMenuItem optionLoops = new JMenuItem(" Loops   ");
			JMenuItem drawingPenSize = new JMenuItem(" Pen Size   ");
			JMenuItem drawingPointCount = new JMenuItem(" Point Count   ");
			JMenuItem drawingRotationDegrees = new JMenuItem(" Rotation Degrees   ");
			JMenuItem drawingMbSeed = new JMenuItem(" MB Start Value   ");
			
			
			JMenuItem edSize1 = new JMenuItem(" 1024x768   ");
			JMenuItem edSize2 = new JMenuItem(" 1280x800   ");
			JMenuItem edSize3 = new JMenuItem(" 1368x900");
			JMenuItem edSize4 = new JMenuItem(" 1440x900   ");
			JMenuItem edSize5 = new JMenuItem(" 1600x900  ");
			JMenuItem edSize6 = new JMenuItem(" 1920x1080   ");
			
			JMenuItem funFib0 = new JMenuItem(" Galaxy   ");
			JMenuItem funFib1 = new JMenuItem(" CoolX   ");
			JMenuItem funFib2 = new JMenuItem(" CoolY   ");
			JMenuItem funFib3 = new JMenuItem(" Penis   ");
			JMenuItem funFib4 = new JMenuItem(" Rainbow Road   ");
			JMenuItem funFib5 = new JMenuItem(" Spiral   ");
			JMenuItem funFib6 = new JMenuItem(" Taurus   ");
			JMenuItem funFib7 = new JMenuItem(" Tubular   ");
			JMenuItem funFib8 = new JMenuItem(" Wave   ");
			JMenuItem funFib9 = new JMenuItem(" Test   ");
			JMenuItem funFib10 = new JMenuItem(" Test 2  ");
			JMenuItem funFib11 = new JMenuItem(" Test 3 ");
			
			cbOptionOverdraw = new JCheckBoxMenuItem("Redraw");
			cbOptionRotate = new JCheckBoxMenuItem("Rotate 1 Image");
			cbOptionRotateDrawing=new JCheckBoxMenuItem("Rotate 2 Drawing");
			cbFileAutoLog=new JCheckBoxMenuItem("AutoLog");
			cbDrawingRotate3=new JCheckBoxMenuItem("Rotate 3 (onscreenimg)");
			//cbOptionRotate = new JCheckBoxMenuItem("Rotate",true);//checked
			//fileSave.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S,
			//Toolkit.getDefaultToolkit().getMenuShortcutKeyMask()));
			
			fileSave.addActionListener(this);
			fileSave.setActionCommand("Save");
			file.add(fileSave);
			
			cbFileAutoLog.addItemListener(this);
			cbFileAutoLog.setActionCommand("AutoLog");
			file.add(cbFileAutoLog);
			
			editAlpha.addActionListener(this);
			editAlpha.setActionCommand("Alpha");
			edit.add(editAlpha);
			
			editTheta.addActionListener(this);
			editTheta.setActionCommand("Theta");
			edit.add(editTheta);
			
			editDeltaTheta.addActionListener(this);
			editDeltaTheta.setActionCommand("DeltaTheta");
			edit.add(editDeltaTheta);
			
			editOvalSize.addActionListener(this);
			editOvalSize.setActionCommand("Oval Size");
			edit.add(editOvalSize);
			
			editXoffset.addActionListener(this);
			editXoffset.setActionCommand("X Offset");
			edit.add(editXoffset);
			
			editYoffset.addActionListener(this);
			editYoffset.setActionCommand("Y Offset");
			edit.add(editYoffset);
			
			editScale.addActionListener(this);
			editScale.setActionCommand("Scale");
			edit.add(editScale);
			
			cbOptionOverdraw.addItemListener(this);
			cbOptionOverdraw.setActionCommand("Overdraw");
			opt.add(cbOptionOverdraw);
			
			cbOptionRotate.addItemListener(this);
			cbOptionRotate.setActionCommand("Rotate");
			opt.add(cbOptionRotate);
			
			cbOptionRotateDrawing.addItemListener(this);
			cbOptionRotateDrawing.setActionCommand("RotateDraw");
			drawing.add(cbOptionRotateDrawing);
			
			cbDrawingRotate3.addItemListener(this);
			cbDrawingRotate3.setActionCommand("Rotate3");
			drawing.add(cbDrawingRotate3);
			
			drawingRotationDegrees.addActionListener(this);
			drawingRotationDegrees.setActionCommand("RotDeg");
			drawing.add(drawingRotationDegrees);
			
			drawingMbSeed.addActionListener(this);
			drawingMbSeed.setActionCommand("MB Seed");
			drawing.add(drawingMbSeed);
			
			optionLoops.addActionListener(this);
			optionLoops.setActionCommand("Loop Count");
			opt.add(optionLoops);
			
			timerStart.addActionListener(this);
			timerStart.setActionCommand("TimerStart");
			timer.add(timerStart);
			
			timerStop.addActionListener(this);
			timerStop.setActionCommand("TimerStop");
			timer.add(timerStop);
			
			timerValue.addActionListener(this);
			timerValue.setActionCommand("TimerValue");
			timer.add(timerValue);
			
			functionSunflower.addActionListener(this);
			functionSunflower.setActionCommand("Sunflower");
			
			functionMandlebrot.addActionListener(this);
			functionMandlebrot.setActionCommand("mbset");
			functions.add(functionMandlebrot);
			
			drawingPenSize.addActionListener(this);
			drawingPenSize.setActionCommand("pensize");
			drawing.add(drawingPenSize);
			
			drawingPointCount.addActionListener(this);
			drawingPointCount.setActionCommand("PointCount");
			drawing.add(drawingPointCount);
			
			menuBar.add(file);
			menuBar.add(edit);
			edit.add(size);
			size.add(edSize1);
			size.add(edSize2);
			size.add(edSize3);
			size.add(edSize4);
			size.add(edSize5);
			size.add(edSize6);
			edSize1.addActionListener(this);
			edSize2.addActionListener(this);
			edSize3.addActionListener(this);
			edSize4.addActionListener(this);
			edSize5.addActionListener(this);
			edSize6.addActionListener(this);
			edSize1.setActionCommand("1024x768");
			edSize2.setActionCommand("1280x800");
			edSize3.setActionCommand("1366x900");
			edSize4.setActionCommand("1440x900");
			edSize5.setActionCommand("1600x900");
			edSize6.setActionCommand("1920x1080");
			
			/*
			template
			JMenuItem fileX = new JMenuItem(" X...   ");
			cbOptionX = new JCheckBoxMenuItem("X");
			fileX.addActionListener(this);
			fileX.setActionCommand("X");
			file.add(fileX);
			*/
			
			JMenuItem fileQuit = new JMenuItem(" Quit...   ");
			fileQuit = new JMenuItem("Quit");
			fileQuit.addActionListener(this);
			fileQuit.setActionCommand("quit");
			file.add(fileQuit);
			
			cbOptionAutoScale = new JCheckBoxMenuItem("Auto Scale");
			cbOptionAutoScale.addItemListener(this);
			cbOptionAutoScale.setActionCommand("Auto Scale");
			opt.add(cbOptionAutoScale);
			opt.add(drawingMbSeed);
			
			menuBar.add(opt);
			menuBar.add(functions);
			functions.add(fib);
			fib.add(functionSunflower);
			fib.add(funFib0);
			fib.add(funFib1);
			fib.add(funFib2);
			fib.add(funFib3);
			fib.add(funFib4);
			fib.add(funFib5);
			fib.add(funFib6);
			fib.add(funFib7);
			fib.add(funFib8);
			fib.add(funFib9);
			fib.add(funFib10);
			fib.add(funFib11);
			
			funFib0.addActionListener(this);
			funFib1.addActionListener(this);
			funFib2.addActionListener(this);
			funFib3.addActionListener(this);
			funFib4.addActionListener(this);
			funFib5.addActionListener(this);
			funFib6.addActionListener(this);
			funFib7.addActionListener(this);
			funFib8.addActionListener(this);
			funFib9.addActionListener(this);
			funFib10.addActionListener(this);
			funFib11.addActionListener(this);
			
			funFib0.setActionCommand("Galaxy");
			funFib1.setActionCommand("coolx");
			funFib2.setActionCommand("cooly");
			funFib3.setActionCommand("penis");
			funFib4.setActionCommand("rainbowroad");
			funFib5.setActionCommand("spiral");
			funFib6.setActionCommand("taurus");
			funFib7.setActionCommand("tubular");
			funFib8.setActionCommand("wave");
			funFib9.setActionCommand("test1");
			funFib10.setActionCommand("test2");
			funFib11.setActionCommand("test3");
			
			menuBar.add(timer);
			menuBar.add(drawing);
			
			return menuBar;
			
		}
	 @Override
	 public void actionPerformed(ActionEvent e) {
		   if(e.getActionCommand().equals("Save")){
			   drawP.save();
			}else if(e.getActionCommand().equals("Theta")){
				//fractalPanel.theta();
			}else if(e.getActionCommand().equals("DeltaTheta")){
				//fractalPanel.deltatheta();
	      }else if(e.getActionCommand().equals("Oval Size")){
	    	  //fractalPanel.ovalsize();
	      }else if(e.getActionCommand().equals("TimerValue")){
	    	  timervalue();
	      }else if(e.getActionCommand().equals("Scale")){
	    	  //fractalPanel.scalevalue();
	      }else if(e.getActionCommand().equals("X Offset")){
	    	  //fractalPanel.xoffset();
	      }else if(e.getActionCommand().equals("Y Offset")){
	    	  //fractalPanel.yoffset();
	      }else if(e.getActionCommand().equals("TimerStart")){
	    	  //repaint=false;
	    	  //fractalPanel.timerstart();
	    	  t.start();
	      }else if(e.getActionCommand().equals("TimerStop")){
	    	  //timerstop();
	    	  t.stop();
	      }
	     // else if(e.getActionCommand().equals("AutoLog")){
	    //	  fractalPanel.autolog();
	      //}
	      else if(e.getActionCommand().equals("Sunflower")){
	    	  //sunflower();
	    	  drawP=new DrawFibonacci(ifWidth,ifHeight);
	    	  jspF=new JScrollPane(drawP,JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
	    	  ijF=getInternalFrame("Fibonacci Sunflower");
	    	  ijF.add(jspF);
	    	  desktopPane.add(ijF);
	    	  new CreateKeyBindings(drawP);
	    	  //drawP.draw("Sunflower");
	    	  currentFunction="Sunflower";
	    	  t=new Timer(timerValue,new TaskPerformer());
	          t.start();
	    	  
	      }else if(e.getActionCommand().equals("Alpha")){
	    	  //fractalPanel.alpha();
	      }else if(e.getActionCommand().equals("mbset")){
	      	try {
	      		drawM=new DrawMandelbrot(ifWidth,ifHeight);
	      		jsp=new JScrollPane(drawM,JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
	    		ij=getInternalFrame("Mandlebrot Set");
	    		ij.add(jsp);
	    		desktopPane.add(ij);
	    		new CreateKeyBindings(drawM);
	    		drawM.draw("mb");
	      		//fractalPanel.mbSetCoords
	      		//mandlebrot(fractalPanel.getImgWidth(),fractalPanel.getImgHeight());
	      	}catch(Exception e2) {
	  			e2.printStackTrace();
	      	}
	      }else if(e.getActionCommand().equals("Loop Count")){
	    	  //fractalPanel.loops();
	    	 
	      }else if(e.getActionCommand().equals("1024x768")){
	    	  //fractalPanel.setImgWidth(1024); 
	    	  //fractalPanel.setImgHeight(768);
	    	  //fractalPanel.resizeImage(1024,768);
	      }
	      else if(e.getActionCommand().equals("1280x800")){
	    	  //fractalPanel.setImgWidth(1280); 
	    	  //fractalPanel.setImgHeight(800);
	    	  //fractalPanel.resizeImage(1280,800);
	      }
	      else if(e.getActionCommand().equals("1366x768")){
	    	  //fractalPanel.setImgWidth(1366); 
	    	  //fractalPanel.setImgHeight(768);
	    	  //fractalPanel.resizeImage(1366,768);
	      }
	      else if(e.getActionCommand().equals("1440x900")){
	    	  //fractalPanel.setImgWidth(1440); 
	    	  //fractalPanel.setImgHeight(900);
	    	  //fractalPanel.resizeImage(1440,900);
	      }
	      else if(e.getActionCommand().equals("1600x900")){
	    	  //fractalPanel.setImgWidth(1600); 
	    	  //fractalPanel.setImgHeight(900);
	    	  //fractalPanel.resizeImage(1600,900);
	      }
	      else if(e.getActionCommand().equals("1920x1080")){
	    	  //fractalPanel.setImgWidth(1920); 
	    	  //fractalPanel.setImgHeight(1080);
	    	  //fractalPanel.resizeImage(1920,1080);
	      }
	      else if(e.getActionCommand().equals("pensize")){
	    	  //fractalPanel.pensize();
	      }
	      else if(e.getActionCommand().equals("Galaxy")){
	    	  //System.out.println("clicked galaxy");
	    	  //galaxy();
	    	  drawP=new DrawFibonacci(ifWidth,ifHeight);
	    	  jspF=new JScrollPane(drawP,JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
	    	  ijF=getInternalFrame("Fibonacci Galaxy");
	    	  ijF.add(jspF);
	    	  desktopPane.add(ijF);
	    	  new CreateKeyBindings(drawP);
	    	  //drawP.draw("Galaxy");
	    	  currentFunction="Galaxy";
	    	  t=new Timer(timerValue,new TaskPerformer());
	          t.start();
	      }
	      else if(e.getActionCommand().equals("coolx")){
	    	  System.out.println("clicked coolx");
	    	  //coolx();
	    	  drawP=new DrawFibonacci(ifWidth,ifHeight);
	    	  jspF=new JScrollPane(drawP,JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
	    	  ijF=getInternalFrame("Fibonacci CoolX");
	    	  ijF.add(jspF);
	    	  desktopPane.add(ijF);
	    	  new CreateKeyBindings(drawP);
	    	  //drawP.draw("Coolx");
	    	  currentFunction="Coolx";
	    	  t=new Timer(timerValue,new TaskPerformer());
	          t.start();
	      }
	      else if(e.getActionCommand().equals("cooly")){
	    	  //cooly();
	    	  drawP=new DrawFibonacci(ifWidth,ifHeight);
	    	  jspF=new JScrollPane(drawP,JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
	    	  ijF=getInternalFrame("Fibonacci CoolY");
	    	  ijF.add(jspF);
	    	  desktopPane.add(ijF);
	    	  new CreateKeyBindings(drawP);
	    	  //drawP.draw("Cooly");
	    	  currentFunction="Cooly";
	    	  t=new Timer(timerValue,new TaskPerformer());
	          t.start();
	      }
	      else if(e.getActionCommand().equals("penis")){
	    	  //penis();
	    	  drawP=new DrawFibonacci(ifWidth,ifHeight);
	    	  jspF=new JScrollPane(drawP,JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
	    	  ijF=getInternalFrame("Fibonacci Penis");
	    	  ijF.add(jspF);
	    	  desktopPane.add(ijF);
	    	  new CreateKeyBindings(drawP);
	    	  //drawP.draw("Wang");
	    	  currentFunction="Wang";
	    	  t=new Timer(timerValue,new TaskPerformer());
	          t.start();
	      }
	      else if(e.getActionCommand().equals("rainbowroad")){
	    	  //rainbowroad();
	    	  drawP=new DrawFibonacci(ifWidth,ifHeight);
	    	  jspF=new JScrollPane(drawP,JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
	    	  ijF=getInternalFrame("Fibonacci rainbowRoad");
	    	  ijF.add(jspF);
	    	  desktopPane.add(ijF);
	    	  new CreateKeyBindings(drawP);
	    	  //drawP.draw("RainbowRoad");
	    	  currentFunction="RainbowRoad";
	    	  t=new Timer(timerValue,new TaskPerformer());
	          t.start();
	      }
	      else if(e.getActionCommand().equals("spiral")){
	    	  //spiral();
	    	  drawP=new DrawFibonacci(ifWidth,ifHeight);
	    	  jspF=new JScrollPane(drawP,JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
	    	  ijF=getInternalFrame("Fibonacci Spirals");
	    	  ijF.add(jspF);
	    	  desktopPane.add(ijF);
	    	  new CreateKeyBindings(drawP);
	    	  //drawP.draw("Spiral");
	    	  currentFunction="Spiral";
	    	  t=new Timer(timerValue,new TaskPerformer());
	          t.start();
	      }
	      else if(e.getActionCommand().equals("taurus")){
	    	 //taurus();
	    	  drawP=new DrawFibonacci(ifWidth,ifHeight);
	    	  jspF=new JScrollPane(drawP,JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
	    	  ijF=getInternalFrame("Fibonacci Taurus");
	    	  ijF.add(jspF);
	    	  desktopPane.add(ijF);
	    	  new CreateKeyBindings(drawP);
	    	  //drawP.draw("Taurus");
	    	  currentFunction="Taurus";
	    	  t=new Timer(timerValue,new TaskPerformer());
	          t.start();
	      }
	      else if(e.getActionCommand().equals("tubular")){
	    	  //tubular();
	    	  drawP=new DrawFibonacci(ifWidth,ifHeight);
	    	  jspF=new JScrollPane(drawP,JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
	    	  ijF=getInternalFrame("Fibonacci Tubulars");
	    	  ijF.add(jspF);
	    	  desktopPane.add(ijF);
	    	  new CreateKeyBindings(drawP);
	    	  //drawP.draw("Tubular");
	    	  currentFunction="Tubular";
	    	  t=new Timer(timerValue,new TaskPerformer());
	          t.start();
	      }
	      else if(e.getActionCommand().equals("wave")){
	    	  //wave();
	    	  drawP=new DrawFibonacci(ifWidth,ifHeight);
	    	  jspF=new JScrollPane(drawP,JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
	    	  ijF=getInternalFrame("Fibonacci Wave");
	    	  ijF.add(jspF);
	    	  desktopPane.add(ijF);
	    	  new CreateKeyBindings(drawP);
	    	  //drawP.draw("Wave");
	    	  currentFunction="Wave";
	    	  t=new Timer(timerValue,new TaskPerformer());
	          t.start();
	      }
	      else if(e.getActionCommand().equals("test1")){
	    	  //test1();
	    	  drawP=new DrawFibonacci(ifWidth,ifHeight);
	    	  jspF=new JScrollPane(drawP,JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
	    	  ijF=getInternalFrame("Fibonacci Test1");
	    	  ijF.add(jspF);
	    	  desktopPane.add(ijF);
	    	  new CreateKeyBindings(drawP);
	    	  //drawP.draw("Test1");
	    	  currentFunction="Test1";
	    	  t=new Timer(timerValue,new TaskPerformer());
	          t.start();
	      }
	      else if(e.getActionCommand().equals("test2")){
	    	  //test2();
	    	  drawP=new DrawFibonacci(ifWidth,ifHeight);
	    	  jspF=new JScrollPane(drawP,JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
	    	  ijF=getInternalFrame("Fibonacci Test2");
	    	  ijF.add(jspF);
	    	  desktopPane.add(ijF);
	    	  new CreateKeyBindings(drawP);
	    	  //drawP.draw("Test2");
	    	  currentFunction="Test2";
	    	  t=new Timer(timerValue,new TaskPerformer());
	          t.start();
	      }
	      else if(e.getActionCommand().equals("test3")){
	    	  //test3();
	    	  drawP=new DrawFibonacci(ifWidth,ifHeight);
	    	  jspF=new JScrollPane(drawP,JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
	    	  ijF=getInternalFrame("Fibonacci Test3");
	    	  ijF.add(jspF);
	    	  desktopPane.add(ijF);
	    	  new CreateKeyBindings(drawP);
	    	  ///drawP.draw("Test3");
	    	  currentFunction="Test3";
	    	  t=new Timer(timerValue,new TaskPerformer());
	          t.start();
	      }
	      else if(e.getActionCommand().equals("RotDeg")){
	    	  //System.out.println("calling rt deg");
	    	  //FractalPaneTest.setDegrees(Integer.parseInt(JOptionPane.showInputDialog("Input Rotation Degrees: (currently " 
	    	  //    		+ FractalPaneTest.getDegrees() + ")")));
	      }
	      else if(e.getActionCommand().equals("PointCount")){
	    		//setPointCount(Integer.parseInt(JOptionPane.showInputDialog("Input Poing Count: (currently " 
	    	    //  		+ getPointCount() + ")")));
	      }
	      else if(e.getActionCommand().equals("MB Seed")){
	    	  //FractalPaneTest.setMbSeedX(Integer.parseInt(JOptionPane.showInputDialog("Input MB Start: (currently " 
	    	  //    		+ FractalPaneTest.getMbSeedX() + ")")));
	      }else if(e.getActionCommand().equals("quit")){
	    	  System.exit(0);
	      }
	 }
	 @Override
		public void itemStateChanged(ItemEvent arg0) {

			Object source = arg0.getItemSelectable();
			int state=arg0.getStateChange();
			
			if(source == cbFileAutoLog) {
				if (state == ItemEvent.SELECTED) {
					//fractalPanel.autolog();
				}else {
					//fractalPanel.disableAutoLog();
				} 
				//FractalPanel.setFunction("Fade");
			}
			
			if (source == cbOptionRotate) {
				//if (state == ItemEvent.SELECTED) 
			    	//FractalPaneTest.rotate=true;
			    	//else
			    		//FractalPaneTest.rotate=false;
			//}else if (source == cbOptionAutoScale) {
			//	if (state == ItemEvent.SELECTED) {
	    	//		fractalPanel.autoScale();
			//	}
			 //   else
			//   	FractalPaneTest.autoScale=false;
			}else if (source == cbOptionRotateDrawing) {
				if (state == ItemEvent.SELECTED) {
					//FractalPaneTest.rotate2=true;;
				}
			    else {
			    	//FractalPaneTest.rotate2=false;
			    }
			}else if (source == cbDrawingRotate3) {
				if (state == ItemEvent.SELECTED) {
					//FractalPaneTest.rotate3=true;;
				}
			    else {
			    	//FractalPaneTest.rotate3=false;
			    }
			}else if (source == cbOptionOverdraw) {
				if (state == ItemEvent.SELECTED) {
					//FractalPaneTest.redraw=true;
				}else {
					//FractalPaneTest.redraw=false;
				}
			    	
			}
			
		}
	    public void timervalue() {
	    	timerValue=(Integer.parseInt((JOptionPane.showInputDialog("Input Timer: - Current Value = "
	    				+ timerValue + ":"))));
	    }
}//end class TestGui

           