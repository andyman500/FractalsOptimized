package fractals;
public class Circles {

	public Circles(){
		
	}

    public double[][] sunflower(int size) {
        double ang;
        double phi; 
        //radius = 2.5;
        double[][] xy=new double[size][2];
        phi= (1 + Math.sqrt(5)) / 2;
        ang=360-(360/phi);
        double X1,Y1;
        for (int i = 0; i < size; i++) {
        	//create sunflower
        	X1=(i+1)*ang;
        	Y1=Math.sqrt(X1);
        	xy[i][0]=Math.cos(Math.toRadians(X1))*i;
        	xy[i][1]=Math.sin(Math.toRadians(X1))*i;
        	//xy[i][2]=radius;
        }
        return xy;
 }
    
    public double[][] sunflower(int w,int h, double scale, double[]center) {
        double ang;
        double phi; 
        //radius = 2.5;
        double[][] xy=new double[w*h][2];
        phi= (1 + Math.sqrt(5)) / 2;
        ang=360-(360/phi);
        double X1,Y1;
        for (int i = 0; i < w*h; i++) {
        	//create sunflower
        	X1=(i+1)*ang;
        	Y1=Math.sqrt(X1);
        	xy[i][0]=Math.cos(Math.toRadians(X1))*(i-0.5*w)/scale + center[0];
        	xy[i][1]=Math.sin(Math.toRadians(X1))*(i-0.5*h)/scale + center[1];
        	//xy[i][2]=radius;
        }
        return xy;
 }
    public double[][] galaxy(int w, int h, double scale, double[] center) {
        double ang;
        double phi; 
    	//double r =1 / 250.0;;
        //radius = 2.5;
        double xx,yy;
        double[][] xyr=new double[w*h][3];
        
        phi= (1 + Math.sqrt(5)) / 2;
        ang=360-(360/phi);
        for (int i = 0; i < w*h; i++) {

    		xx=(i+1)*-ang;
    		yy=i*-ang;
    		//r=r + 1 / 250.0;
    		xyr[i][0]=Math.sin(Math.toRadians(xx))*(i-0.5*w)/scale + center[0];
    		xyr[i][1]=Math.cos(Math.toRadians(yy))*(i-0.5*h)/scale + center[0];
    		//xyr[i][2]=radius;
    		
		}
		return xyr;
    }
    public double[][] testing(int size) {

        double ang;
        double phi; 
        double xx=0,yy=0;
        double[][] xyr=new double[size][3];
        
        double offset=.017;
        phi= (1 + Math.sqrt(5)) / 2;
        ang=360-(360/phi);
        double a1=0;
   	    double a2=0;
   	    int c=size-(size/2);
        for (int i = 0; i < 1; i++) {
        	for (int j = 0; j < (size/2); j++) {
        		xx=Math.pow((j-4),3);
            	yy=j;
            	//xyr[j][0]=Math.atan(Math.toRadians(xx))*j;
       		    //xyr[j][0]=1/Math.sin(Math.toRadians(xx))*j;
       		    //xyr[j][1]=1/Math.sin(Math.toRadians(xx)) * Math.tan(Math.toRadians(yy))*j;
            	xyr[j][0]=Math.atan2(j*ang,Math.toRadians(xx))*j;
            	xyr[j][1]=Math.sin(Math.toRadians(yy))*j;
       		    
       		    yy=c;
       		    xyr[c][0]=Math.atan2(c*ang,Math.toRadians(xx))*-j;
    		    xyr[c][1]=Math.cos(Math.toRadians(yy))*-j;
       		 
       		    //xyr[c][0]=Math.atan(Math.toRadians(xx))*-j;
       		    //xyr[c][0]=1/Math.sin(Math.toRadians(xx))*-j;
    		    //xyr[c][1]=1/Math.sin(Math.toRadians(xx)) * Math.tan(Math.toRadians(yy))*-j;
    		    //Math.tan(Math.toRadians(xx))*-j;
       		    c++;
        	}
        }
        //template
        /*
		xx=Math.pow((j+2),3);
    	yy=j;
    	xyr[j][0]=Math.atan(Math.toRadians(xx))*j;
		xyr[j][1]=Math.cos(Math.toRadians(yy))*j;
		yy=c;
		xyr[c][0]=Math.atan(Math.toRadians(xx))*-j;
	    xyr[c][1]=Math.sin(Math.toRadians(yy))*-j;
	    */
	    
	    
        	//xx=xx-Math.tan(Math.toRadians((i+1)*ang)+offset);
    		//yy=yy+Math.tan(Math.toRadians((i+1)*ang)+offset);
        	//xyr[i][0]=Math.sin(Math.toRadians(xx))*i;
    		//xyr[i][1]=Math.cos(Math.toRadians(yy))*i;
        	
        	//whoa
        	//xx=Math.pow((i+2),3);
        	//xyr[i][0]=Math.atan2(i*ang,Math.toRadians(xx))*i;
   		    //xyr[i][1]=Math.sin(Math.toRadians(xx))*i;
   		    
        	//curvy dude
        	//xx=Math.pow((i+2),3);
        	//yy=i;
        	//xyr[i][0]=Math.atan2(i*ang,Math.toRadians(xx))*i;
   		    //xyr[i][1]=Math.sin(Math.toRadians(yy))*i;
        	
        	//wavy gravy..........
        	//xx=Math.pow((i-2),3);
        	//yy=i*ang;
        	//xyr[i][0]=Math.atan2(i*ang,Math.toRadians(xx))*i;
   		    //xyr[i][1]=Math.tan(Math.toRadians(yy))*i;
        	
        	//hexaflower
        	//xx=Math.pow((i-2),4);
        	//yy=i;
        	//xyr[i][0]=Math.atan2(i*ang,Math.toRadians(xx))*i;
   		    //xyr[i][1]=Math.sin(Math.toRadians(yy))*i;
        	
        	
        	//bigger loop curvy
        	//xx=Math.pow((i+2),3);
        	//yy=i;
        	//xyr[i][0]=Math.atan2(i*ang,Math.toRadians(xx))*i;
   		    //xyr[i][1]=Math.cos(Math.toRadians(yy))*i;
        	
        	//bowtie
        	/*xx=Math.pow((i+2),-3);
        	yy=Math.pow((i-6),2);
        	if(i%2==0) {
        		xyr[i][0]=Math.atan2(i*ang,Math.toRadians(xx))*-i;
        		xyr[i][1]=Math.cos(Math.toRadians(yy))*-i;        		
        	}else {
        		xyr[i][0]=Math.atan2(i*ang,Math.toRadians(xx))*i;
        		xyr[i][1]=Math.cos(Math.toRadians(yy))*i;
        	}
        */
        	/*	nifty
        	xx=Math.pow(((i)-3),3);
        	yy=i;
        	if(i%2==0) {
        		xyr[i][0]=Math.atan2(i*ang,Math.toRadians(xx))*i;
        		xyr[i][1]=Math.cos(Math.toRadians(yy))*i;       		
        	}else {
        		xyr[i][0]=Math.atan2(Math.toRadians(xx),i*ang)*-i;
        		xyr[i][1]=Math.cos(Math.toRadians(yy))*-i;
        	}*/
        	
        	/*tinkering
        	xx=Math.pow(((i)+4),3);
        	yy=i;
        	if(i%2==0) {
        		xyr[i][0]=Math.atan2(Math.toRadians(xx),i*ang)*i;
        		xyr[i][1]=Math.cos(Math.toRadians(yy))*i;     		
        	}else {
        		xyr[i][0]=Math.acos(Math.toRadians(Math.sqrt((yy)*ang/i )));
        		xyr[i][1]=Math.sin(Math.toRadians(yy))*-i;
        	}*/
        	
   		    
   		 	//derivative func
        	//xx=Math.pow((i+2),3);
        	//xyr[i][0]=Math.cos(Math.toRadians(xx))*i;
   		    //xyr[i][1]=Math.sin(Math.toRadians(xx))*i;
        	
        	
        	//yy=i;
        	/*
        	if(i%2==0) {
        		xyr[i][0]=Math.atan(Math.toRadians(xx))*i;
        		xyr[i][1]=Math.sin(Math.toRadians(i))*i;
        		
        		//xyr[i][0]=Math.cos(Math.toRadians(xx))*i;
        		//xyr[i][1]=Math.sin(Math.toRadians(i))*i;
        		
        		//xyr[i][0]=Math.cos(Math.toRadians(xx))*i;
        		//xyr[i][1]=Math.sin(Math.toRadians(i))*i;
        		
        		
        	}else {
        		xyr[i][0]=Math.atan(Math.toRadians(xx))*-i;
        		xyr[i][1]=Math.sin(Math.toRadians(i))*-i;
        		
        		//xyr[i][0]=Math.cos(Math.toRadians(xx))*-i;
        		//xyr[i][1]=Math.sin(Math.toRadians(i))*-i;
        		
        		//xyr[i][0]=Math.sin(Math.toRadians(xx))*-i;
        		//xyr[i][1]=Math.cos(Math.toRadians(i))*-i;
        		
        	}
        	
        	*/
   		    
   		    
        	
        	//perfect optimizational curve
        	//xx=Math.pow((i+2),3);
        	//yy=i;
        	//xyr[i][0]=xyr[i][0]=Math.atan(Math.toRadians(xx))*i;
   		    //xyr[i][1]=xyr[i][1]=Math.cos(Math.toRadians(yy))*i;
        	
   		    //yy=(1*i)*ang;
        	//xyr[i][0]=Math.cos(Math.toRadians(xx))*i;
   		    //xyr[i][1]=Math.sin(Math.toRadians(xx))*i;
        	 //a1=a1-Math.atan(Math.toRadians((i+1)*ang)*offset);
    		 //a2=a2+Math.atan2(Math.toRadians((i+1)*ang),a1/offset);
    		 //xyr[i][0]=a1;
    		 //xyr[i][1]=a2;
    	
		

		return xyr;
    }
    
    public double[][] spiral(int w,int h, double scale, double[]center) {
    	//
    	//double r = 1 / 200.0;
        double ang;
        double phi; 
    	//radius =2.5;
        double xx,yy;
        int size=w*h;
    	double[][] xyr=new double[size][3];
    	xx=0;
    	yy=0;
    	double z=0.0;
    	
        phi= (1 + Math.sqrt(5)) / 2;
        ang=360-(360/phi);
        for (int i = 0; i < size; i++) {
    		xx=(i+1)*ang;
    		//yy=(xx/2)*phi;
    		//yy=Math.sqrt(i);
    		//yy=Math.sqrt(i*phi);
    		yy=xx*ang;
    		//r=r + 1 / 25.0;
    		//r+=.5;
    		xyr[i][0]=Math.cos(Math.toRadians(xx))*(i-0.5*w)/scale + center[0];
        	xyr[i][1]=Math.sin(Math.toRadians(yy))*(i-0.5*h)/scale + center[1];
        	
        	//
        	//
        	//xyr[i][2]=radius;
		}
	return xyr;
    }
    
    public double[][] tubular(int w,int h, double scale, double[]center) {
        double ang;
        double phi; 
    	//double r =1 / 250.0;
        //radius = 2.5;
        double xx,yy;
        int size=w*h;
        double[][] xyr=new double[size][3];
        
        phi= (1 + Math.sqrt(5)) / 2;
        ang=360-(360/phi);
        
        for (int i = 0; i < size; i++) {

    		xx=(i+1)*ang;
    		yy=Math.sqrt((xx*phi));
    		//r=r + 1 / 250.0;
    		xyr[i][0]=Math.cos(Math.toRadians(xx))*(i-0.5*w)/scale + center[0];
        	xyr[i][1]=Math.tan(Math.toRadians(yy))*(i-0.5*h)/scale + center[1];
        	//
        	//
        	//xyr[i][2]=radius;
    	}
    	return xyr;
    	
    }
    public double[][] wang(int w,int h, double scale, double[]center) {
        double ang;
        double phi; 
    	//double r =1 / 250.0;
        double xx,yy;
        int size=w*h;
        double[][] xyr=new double[size][3];
        //radius = 2.5;
        
        phi= (1 + Math.sqrt(5)) / 2;
        ang=360-(360/phi);

        for (int i = 0; i < size; i++) {

    		//ppppenis
    		xx=(i+1)*ang;
    		//yy=(i/4)*phi;
    		//yy=Math.sqrt((i*phi));
    		yy=i*phi;
    		//r=r + 1 / 250.0;
    		xyr[i][0]=Math.cos(Math.toRadians(xx))*(i-0.5*w)/scale + center[0];
        	xyr[i][1]=Math.tan(Math.toRadians(yy))*(i-0.5*h)/scale + center[1];
        	//
        	//
        	//xyr[i][2]=radius;
		}
		return xyr;
    }
    public double[][] wave(int w,int h, double scale, double[]center) {
        double ang;
        double phi; 
    	//double r =1 / 250.0;
        //radius = 2.5;
        double xx,yy;
        int size=w*h;
        double[][] xyr=new double[size][3];
        
        phi= (1 + Math.sqrt(5)) / 2;
        ang=360-(360/phi);

        for (int i = 0; i < size; i++) {
    
    		xx=(i+1)*ang;
    		yy=Math.sqrt(xx);
    		//r=r + 1 / 250.0;
        	xyr[i][0]=Math.cos(Math.toRadians(xx))*(i-0.5*w)/scale + center[0];
        	xyr[i][1]=Math.sin(Math.toRadians(yy))*(i-0.5*h)/scale + center[1];
        	//
        	//
        	//xyr[i][2]=radius;
		}
		return xyr;
    }
    public double[][] rainbowroad(int w,int h, double scale, double[]center) {
        double ang;
        double phi; 
        int size=w*h;
    	//double r =1 / 250.0;
        //radius = 2.5;
        double xx,yy;
        double[][] xyr=new double[size][3];
        phi= (1 + Math.sqrt(5)) / 2;
        ang=360-(360/phi);
        for (int i = 0; i < size; i++) {
    		//rainbow road
    		xx=(i+1)*ang;
    		yy=Math.sqrt((xx*phi));
    		//r=r + 1 / 250.0;
    		xyr[i][0]=Math.cos(Math.toRadians(xx))*(i-0.5*w)/scale + center[0];
        	xyr[i][1]=Math.sin(Math.toRadians(yy))*(i-0.5*h)/scale + center[1];
        	//
        	//
        	//xyr[i][2]=radius;
		}
		return xyr;
    }
    public double[][] fountain(int w,int h, double scale, double[]center) {
        double ang;
        double phi; 
        int size=w*h;
    	//double r =1 / 250.0;
        //radius = 2.5;
        double xx,yy;
        double[][] xyr=new double[size][3];
        phi= (1 + Math.sqrt(5)) / 2;
        ang=360-(360/phi);
        for (int i = 0; i < size; i++) {
    		//wave or fountain
    		xx=(i+1)*ang;
    		yy=Math.sqrt(xx);
    		//r=r + 1 / 250.0;
        	xyr[i][0]=Math.cos(Math.toRadians(xx))*(i-0.5*w)/scale + center[0];
        	xyr[i][1]=Math.sin(Math.toRadians(yy))*(i-0.5*h)/scale + center[1];
        	//
        	//
        	//xyr[i][2]=radius;
    		
		}
		return xyr;
    }
    public double[][] taurus(int w,int h, double scale, double[]center) {
        double ang;
        double phi; 
        int size=w*h;
    	//double r =1 / 250.0;
        //radius = 2.5;
        double xx,yy;
        double[][] xyr=new double[size][3];
        phi= (1 + Math.sqrt(5)) / 2;
        ang=360-(360/phi);
        for (int i = 0; i < size; i++) {
      		xx=(i+1)*ang;
    		yy=i*0.02;
    		//r=r + 1 / 250.0;
    		xyr[i][0]=Math.cos(Math.toRadians(xx))*(i-0.5*w)/scale + center[0];
        	xyr[i][1]=Math.sin(Math.toRadians(yy))*-(i-0.5*h)/scale + center[1];
        	//
        	//
        	//xyr[i][2]=radius;
		}
		return xyr;
    }
    public double[][] coolx(int w,int h, double scale, double[]center) {
        double ang;
        double phi; 
        int size=w*h;
    	//double r =1 / 250.0;
        //radius = 2.5;
        double xx,yy;
        double[][] xyr=new double[size][3];
        phi= (1 + Math.sqrt(5)) / 2;
        ang=360-(360/phi);
        for (int i = 0; i < size; i++) {

    		//??
    		xx=(i+1)*ang;
    		yy=Math.sqrt((i*phi));
    		//r=r + 1 / 250.0;
    		xyr[i][0]=Math.tan(Math.toRadians(xx))*(i-0.5*w)/scale + center[0];
        	xyr[i][1]=Math.cos(Math.toRadians(yy))*(i-0.5*h)/scale + center[1];
        	//
        	//
        	//xyr[i][2]=radius;
        	/*
    		xx=(i+1)*ang;
    		yy=Math.sqrt((i*phi));
    		r=r + 1 / 250.0;
    		xyr[i][0]=Math.tan(Math.toRadians(xx))*i;
        	xyr[i][1]=Math.cos(Math.toRadians(yy))*-i;
    		*/
		}
		return xyr;
    }
    public double[][] cooly(int w,int h, double scale, double[]center) {
        double ang;
        double phi; 
        int size=w*h;
    	//double r =1 / 250.0;
        //radius = 2.5;
        double xx,yy;
        double[][] xyr=new double[size][3];
        phi= (1 + Math.sqrt(5)) / 2;
        ang=360-(360/phi);
        for (int i = 0; i < size; i++) {
    		xx=(i+1)*ang;
    		yy=Math.sqrt((i*phi));
    		//r=r + 1 / 250.0;
    		xyr[i][0]=Math.tan(Math.toRadians(xx))*(i-0.5*w)/scale + center[0];
        	xyr[i][1]=Math.cos(Math.toRadians(yy))*-(i-0.5*h)/scale + center[1];
        	//
        	//
        	//xyr[i][2]=radius;
		}
		return xyr;
    }
    public double[][] test(int w,int h, double scale, double[]center) {
        double ang;
        double phi; 
        int size=w*h;
    	//double r =1 / 250.0;
        //radius = 2.5;
        double xx,yy;
        double[][] xyr=new double[size][3];
        phi= (1 + Math.sqrt(5)) / 2;
        ang=360-(360/phi);
        for (int i = 0; i < size; i++) {
    		xx=(i+1)*ang;
    		//yy=Math.sqrt((i*phi));
    		//yy=i*phi;
    		yy=i*ang;
    		//r=r + 1 / 250.0;
    		xyr[i][0]=Math.tan(Math.toRadians(xx))*(i-0.5*w)/scale + center[0];
    		xyr[i][1]=Math.cos(Math.toRadians(yy))*(i-0.5*h)/scale + center[1]; 
    		//
        	//
    		//xyr[i][2]=radius;

    		/*???
    		xx=(i+1)*ang;
    		yy=Math.sqrt((i*phi));
    		r=r + 1 / 250.0;
    		xyr[i][0]=Math.tan(Math.toRadians(xx))*i;
    		xyr[i][1]=Math.cos(Math.toRadians(yy))*i;*/
		}
		return xyr;
    }
    
    public double[][] test2(int w,int h, double scale, double[]center) {
        double ang;
        double phi; 
        int size=w*h;
    	//double r =1 / 250.0;
        //radius = 2.5;
        double xx,yy;
        double[][] xyr=new double[size][3];
        phi= (1 + Math.sqrt(5)) / 2;
        ang=360-(360/phi);
        for (int i = 0; i < size; i++) {
    		xx=(i+1)*ang;
    		//yy=Math.sqrt((i*phi));
    		//yy=i*phi;
    		yy=i*ang;
    		//r=r + 1 / 250.0;
    		xyr[i][0]=Math.tan(Math.toRadians(xx))*(i-0.5*w)/scale + center[0];
    		xyr[i][1]=Math.cos(Math.toRadians(yy))*(i-0.5*h)/scale + center[1]; 
    		//
        	//
    		//xyr[i][2]=radius;
		}
		return xyr;
    }
    public double[][] test3(int w,int h, double scale, double[]center) {
        double ang;
        double phi; 
        int size=w*h;
    	//double r =1 / 250.0;;
        //double r = 2.5;
        double xx,yy;
        double[][] xyr=new double[size][3];
        phi= (1 + Math.sqrt(5)) / 2;
        ang=360-(360/phi);
        for (int i = 0; i < size; i++) {
    		xx=(i+1)*ang;
    		yy=Math.sqrt((i*phi));
    		//r=r + 1 / 250.0;
    		xyr[i][0]=Math.tan(Math.toRadians(xx))*(i-0.5*w)/scale + center[0];
    		xyr[i][1]=Math.cos(Math.toRadians(yy))*(i-0.5*h)/scale + center[1];
    		//
        	//
    		//xyr[i][2]=radius;
		}
		return xyr;
    }
    public double[][] penis(int w,int h, double scale, double[]center) {
        double ang;
        double phi; 
    	//double r =1 / 250.0;
        //radius = 2.5;
        int size=w*h;
        double xx,yy;
        double[][] xyr=new double[size][3];
        phi= (1 + Math.sqrt(5)) / 2;
        ang=360-(360/phi);
        //StdDraw.setYscale(-scaleX,scaleY);
        //StdDraw.setXscale(-scaleX,scaleY);
        //StdDraw.setPenColor(Color.lightGray);
        //StdDraw.text(-textX, textY, "Penis");
        for (int i = 0; i < size; i++) {
    		//ppppenis
    		xx=(i+1)*ang;
    		yy=Math.sqrt((i*phi));
    		//r=r + 1 / 250.0;
    		xyr[i][0]=Math.cos(Math.toRadians(xx))*(i-0.5*w)/scale + center[0];
    		xyr[i][1]=Math.tan(Math.toRadians(yy))*(i-0.5*h)/scale + center[1];
    		//
        	//
    		//xyr[i][2]=radius;
		}
		return xyr;
    }
}

	 