package fractals;
import java.awt.Color;
import java.util.concurrent.ThreadLocalRandom;

public class ColorMap {
	private static float hue;
	private static float hMax;
	private static float saturation;
	private static float sMax;
	private static float brightness;
	private static float bMax;
	private static float Hrange;
	private static float Srange;
	private static float Brange;
	private static float hDiff;
	private Color[] colors;
	
	public Color[] getColors() {
		return colors;
	}
	
	public ColorMap(float hue,float hMax) {
		this.hue=hue;
		this.hMax=hMax;

		saturation=0.0f;
		sMax=1f;
		brightness=0.2f;
		bMax=1f;
		Hrange=0.2f;
		Srange=0.5f;
		Brange=0.5f;
		hDiff=0f;
		
		//float saturation=0.0f;;
		//float sMax=1f;
		//float brightness=0.2f;
		//float bMax=1f;
		//float Hrange=0.2f;
		//float Srange=0.5f;
		//float Brange=0.5f;
	}
	public float getHueMin() {
		return hue;
	}
	public float getHueMax() {
		return hMax;
	}
	public void setHueMin(float hmin) {
		this.hue=hmin;
	}
	public void setHueMax(float hmax) {
		this.hMax=hmax;
	}
	public float getSatMin() {
		return saturation;
	}
	public float getSatMax() {
		return sMax;
	}
	public void setSatMin(float smin) {
		this.saturation=smin;
	}
	public void setSatMax(float smax) {
		this.sMax=smax;
	}
	public float getBrightMin() {
		return brightness;
	}
	public void setBrightMin(float bright) {
		this.brightness=bright;
	}
	public void setBrightMax(float bmax) {
		this.bMax=bmax;
	}
	public float getHueRange() {
		return Hrange;
	}
	public void setHueRange(float hrange) {
		this.Hrange=hrange;
	}
	public float getSatRange() {
		return Srange;
	}
	public void setSatRange(float srange) {
		this.Srange=srange;
	}
	public float getBrightRange() {
		return Brange;
	}
	public void setBrightRange(float brange) {
		this.Brange=brange;
	}

	public static Color[] colormap(int size,float Hrange,float Hmin, float Hmax,float Srange,float Smin, float Smax,float Brange,float Bmin, float Bmax){
		//float range=(float)1/size;
		Color[] map=new Color[size];
		float value = 0; //this is your value between 0 and 1
		float hue = value*Hmax + (1-value)*Hmin; 
		float sat = value*Smax + (1-value)*Smin;
		float bright = value*Bmax + (1-value)*Bmin;
		Color c = new Color(Color.HSBtoRGB(hue, Smin, Bmin));
		float v=0;
		float v2=0;
		float v3=0;
		value=0;
		for(int j=0;j<size;j++) {
			//for(int i=0;i<range;i++) {
				//value=v; 
				hue = v*Hmax + (1-v)*Hmin;
				sat = v2*Smax + (1-v2)*Smin;
				bright = v3*Bmax + (1-v3)*Bmin;
				c = new Color(Color.HSBtoRGB(hue, sat, bright));
				map[j]=c;
				
				v+=Hrange;
				v2+=Srange;
				v3+=Brange;
				if(v>1.0){
					v=0;
				}
				if(v2>1.0){
					v2=0;
				}
				if(v3>1.0){
					v3=0;
				}
				
			//}
		}
		return map;
	}
	private static void autoMapHue(float lHue,float v1, float v2) {
    	hue = hDiff*hMax + (1-hDiff)*lHue;
    	hDiff+=Hrange;
    	
        if (hDiff < v1) { 
        	Hrange *= -1;
        	if(v1==hDiff)
        		hDiff = Hrange;
            else
        		hDiff=v1;
        }
        else if (hDiff > v2) {
        	Hrange *= -1;
        	hDiff = v2 + Hrange;
        }
    }
	private static void autoMapSat(float lSat,float v1, float v2) {
    	saturation = hDiff*hMax + (1-hDiff)*lSat;
    	hDiff+=Srange;
    	
        if (hDiff < v1) { 
        	Srange *= -1;
        	if(v1==hDiff)
        		hDiff = Srange;
            else
        		hDiff=v1;
        }
        else if (hDiff > v2) {
        	Srange *= -1;
        	hDiff = v2 + Srange;
        }
    }
	private static void autoMapBright(float lBright,float v1, float v2) {
    	brightness = hDiff*bMax + (1-hDiff)*lBright;
    	hDiff+=Brange;
    	
        if (hDiff < v1) { 
        	Brange *= -1;
        	if(v1==hDiff)
        		hDiff = Brange;
            else
        		hDiff=v1;
        }
        else if (hDiff > v2) {
        	Brange *= -1;
        	hDiff = v2 + Brange;
        }
    }
	public Color[][] colorMapIncrement(int size, float Hmin, float Hmax){
		//float range=(float)1/size;
		Color[][] map=new Color[size][2];
		Color c;
		float hue = Hmin; 
		float sat =0f;
		float Smin=saturation;
		float bright = 0f;
		float Smax= sMax;
		float Bmax=bMax;
		float Bmin=brightness;
		float v=0;
		float v2=0;
		float v3=0;
		for(int j=0;j<size;j++) {
			//for(int i=0;i<range;i++) {
				//value=v; 
				hue = v*Hmax + (1-v)*Hmin;
				sat = v2*Smax + (1-v2)*Smin;
				bright = v3*Bmax + (1-v3)*Bmin;
				c = new Color(Color.HSBtoRGB(hue, sat, bright));
				map[j][0]=c;
				
				v+=Hrange;
				v2+=Srange;
				v3+=Brange;
				if(v>1.0){
					v=0;
				}
				if(v2>1.0){
					v2=0;
				}
				if(v3>1.0){
					v3=0;
				}
				
			//}
		}
		return map;
	}
	public Color[] getDefaultColorMap(int size) {
		Color[] map=new Color[size];
		float value = Hrange; //this is your value between 0 and 1
		float hue=this.hue;
		for(int j=0;j<size;j++) {
			hue = value*hMax + (1-value)*hue;
			Color c = new Color(Color.HSBtoRGB(hue, saturation, brightness));
			map[j]=c;
			value+=Hrange;
			if(value>hMax){
				value=this.hue;
			}
		}
		return map;
		
	}
	public Color[] getColorMap(int size, float Hmin, float Hmax){
		Color[] map=new Color[size];
		float value = Hrange; //this is your value between 0 and 1
		float hue = value*Hmax + (1-value)*Hmin; 
		for(int j=0;j<size;j++) {
			hue = value*Hmax + (1-value)*Hmin;
			Color c = new Color(Color.HSBtoRGB(hue, saturation, brightness));
			map[j]=c;
		}
		return map;
	}
	public void generateColorMap(int size) {
		int[] rgbMin=ColorMap.getRandomRgb();
		int[] rgbMax=ColorMap.getRandomRgb();
		colors=new Color[size];
		float[][] hsb=ColorMap.getColors(rgbMin[0],rgbMin[1],rgbMin[2],rgbMax[0],rgbMax[1],rgbMax[2]);
		float hue=hsb[0][0];
		float hx=hsb[1][0];
	
		//float saturation=0.0f;;
		//float sMax=1f;
		//float brightness=0.2f;
		//float bMax=1f;
		//float Hrange=0.2f;
		//float Srange=0.5f;
		//float Brange=0.5f;
		
		int colorsize=size;
		
		hsb=ColorMap.getColors(rgbMin[0],rgbMin[1],rgbMin[2],rgbMax[0],rgbMax[1],rgbMax[2]);
		
		
		 new Thread(new Runnable() {
				public void run() {
					System.out.println(Thread.currentThread().getName() 
	                        + ", executing run() method in ColorMap"); 
					colors= ColorMap.colormap(colorsize,Hrange,hue,hx,Srange,saturation,sMax,Brange,brightness,bMax);
				}
		 });
	}
	public static Color[] genRandomColorMap(int size) {
		int[] rgbMin=ColorMap.getRandomRgb();
		int[] rgbMax=ColorMap.getRandomRgb();
		
		float[][] hsb=ColorMap.getColors(rgbMin[0],rgbMin[1],rgbMin[2],rgbMax[0],rgbMax[1],rgbMax[2]);
		float hue=hsb[0][0];
		float hMax=hsb[1][0];
		float saturation=0.0f;;
		float sMax=1f;
		float brightness=0.2f;
		float bMax=1f;
		float Hrange=0.2f;
		float Srange=0.5f;
		float Brange=0.5f;
		
		int colorsize=size;
		Color[] c;
		
		hsb=ColorMap.getColors(rgbMin[0],rgbMin[1],rgbMin[2],rgbMax[0],rgbMax[1],rgbMax[2]);
		
		 hue=hsb[0][0];
		 hMax=hsb[1][0];

		 c= ColorMap.colormap(colorsize,Hrange,hue,hMax,Srange,saturation,sMax,Brange,brightness,bMax);

		 return c;
	}
	public static Color[] genBetterRandomColorMap(int size) {
		int[] rgbMin=ColorMap.getBetterRandomRgb();
		int[] rgbMax=ColorMap.getBetterRandomRgb();
		
		float[][] hsb=ColorMap.getColors(rgbMin[0],rgbMin[1],rgbMin[2],rgbMax[0],rgbMax[1],rgbMax[2]);
		float hue=hsb[0][0];
		float hMax=hsb[1][0];
		float saturation=0.0f;;
		float sMax=1f;
		float brightness=0.2f;
		float bMax=1f;
		float Hrange=0.2f;
		float Srange=0.5f;
		float Brange=0.5f;
		
		int colorsize=size;
		Color[] c;
		
		hsb=ColorMap.getColors(rgbMin[0],rgbMin[1],rgbMin[2],rgbMax[0],rgbMax[1],rgbMax[2]);
		
		 hue=hsb[0][0];
		 hMax=hsb[1][0];

		 c= ColorMap.colormap(colorsize,Hrange,hue,hMax,Srange,saturation,sMax,Brange,brightness,bMax);

		 return c;
	}
	public static Color[] mbColorMap(int size) {
		int[] rgbMin=ColorMap.getBetterRandomRgb();
		int[] rgbMax=ColorMap.getBetterRandomRgb();
		Color[] map=new Color[size];
		float[][] hsb=ColorMap.getColors(rgbMin[0],rgbMin[1],rgbMin[2],rgbMax[0],rgbMax[1],rgbMax[2]);
		float lHue=hsb[0][0];
		float lhMax=hsb[1][0];
		float lSat=0.3f;;
		float lsMax=1f;
		float lBright=0.3f;
		float lbMax=1f;
		float lHrange=0.002f;
		float lSrange=0.002f;
		float lBrange=0.02f;
		
		int colorsize=size;
		//Color[] c;
		Color c = new Color(Color.HSBtoRGB(lHue, saturation, brightness));
		hsb=ColorMap.getColors(rgbMin[0],rgbMin[1],rgbMin[2],rgbMax[0],rgbMax[1],rgbMax[2]);
		
		 //lHue=hsb[0][0];
		 //hMax=hsb[1][0];
		 //hue=lHue;
		 hMax=lhMax;
		 hDiff=0.0f;
		 Hrange=lHrange;
		 
		 sMax=lsMax;
		 Srange=lSrange;
		 
		 bMax=lbMax;
		 Brange=lBrange;
		 
		 //c= ColorMap.colormap(colorsize,Hrange,hue,hMax,Srange,saturation,sMax,Brange,brightness,bMax);
		 for(int j=0;j<size;j++) {
			 //System.out.println(hue);
			 autoMapHue(lHue,0f,1f);
			 autoMapSat(lSat,0f,1f);
			 autoMapBright(lBright,0f,1f);
			 c = new Color(Color.HSBtoRGB(hue, saturation, brightness));
			 map[j]=c;
			 
		 }
		 return map;
	}
	public static Color[] mbColorMap(int size,float lSat,float lsMax, float lBright, float lbMax,float lHrange,float lSrange,float lBrange) {
		int[] rgbMin=ColorMap.getBetterRandomRgb();
		int[] rgbMax=ColorMap.getBetterRandomRgb();
		Color[] map=new Color[size];
		//float[][] hsb=ColorMap.getColors(rgbMin[0],rgbMin[1],rgbMin[2],rgbMax[0],rgbMax[1],rgbMax[2]);
		//float[][] hsb=
		
		
		//float lSat=0.3f;;
		//float lsMax=1f;
		//float lBright=0.3f;
		//float lbMax=1f;
		//float lHrange=0.002f;
		//float lSrange=0.002f;
		//float lBrange=0.02f;
		
		int colorsize=size;
		//float[][] hsb=ColorMap.getColors(rgbMin[0],rgbMin[1],rgbMin[2],rgbMax[0],rgbMax[1],rgbMax[2]);
		float[][] hsb=ColorMap.getColors(genRandomIntSimple(),genRandomIntSimple(),genRandomIntSimple(),genRandomIntSimple(),genRandomIntSimple(),genRandomIntSimple());
		//Color[] c;
		float lHue=hsb[0][0];
		float lhMax=hsb[1][0];
		Color c = new Color(Color.HSBtoRGB(lHue, saturation, brightness));
		
		
		 //lHue=hsb[0][0];
		 //hMax=hsb[1][0];
		 //hue=lHue;
		 hMax=lhMax;
		 hDiff=0.0f;
		 Hrange=lHrange;
		 
		 sMax=lsMax;
		 Srange=lSrange;
		 
		 bMax=lbMax;
		 Brange=lBrange;
		 
		 //c= ColorMap.colormap(colorsize,Hrange,hue,hMax,Srange,saturation,sMax,Brange,brightness,bMax);
		 for(int j=0;j<size;j++) {
			 //System.out.println(hue);
			 autoMapHue(lHue,0f,1f);
			 autoMapSat(lSat,0f,1f);
			 autoMapBright(lBright,0f,1f);
			 c = new Color(Color.HSBtoRGB(hue, saturation, brightness));
			 map[j]=c;
			 
		 }
		 return map;
	}
	public void genRandomColorMapThreaded(int size) {
		int[] rgbMin=ColorMap.getRandomRgb();
		int[] rgbMax=ColorMap.getRandomRgb();
		
		float[][] hsb=ColorMap.getColors(rgbMin[0],rgbMin[1],rgbMin[2],rgbMax[0],rgbMax[1],rgbMax[2]);
		float hue=hsb[0][0];
		float hMax=hsb[1][0];
		float saturation=0.0f;;
		float sMax=1f;
		float brightness=0.2f;
		float bMax=1f;
		float Hrange=0.2f;
		float Srange=0.5f;
		float Brange=0.5f;
		
		int colorsize=size;
		Color[] c;
		
		//hsb=ColorMap.getColors(rgbMin[0],rgbMin[1],rgbMin[2],rgbMax[0],rgbMax[1],rgbMax[2]);
		
		 //hue=hsb[0][0];
		 //hMax=hsb[1][0];
		 new Thread(new Runnable() {
				public void run() {
					System.out.println(Thread.currentThread().getName() 
	                        + ", executing run() method in ColorMap"); 
		 colors= ColorMap.colormap(colorsize,Hrange,hue,hMax,Srange,saturation,sMax,Brange,brightness,bMax);
				}
		 });

		 //return c;
	}
	public static Color getRandomColor() {
		//int[] rgb=getRandomRgb;
		Color c=new Color((int) Math.floor(Math.random()*256),(int) Math.floor(Math.random()*256),
							(int) Math.floor(Math.random()*256));
		return c;
	}
	public static int genRandomIntSimple() {
		//int[] rgb=getRandomRgb;
		int c=(int) Math.floor(Math.random()*256);
		
		return c;
	}
	public static Color getBetterRandomColor() {
		//int[] rgb=getRandomRgb;
		Color c=new Color(generateRandomInt(0,255),generateRandomInt(0,255),
				generateRandomInt(0,255));
		return c;
	}
	
	public static int[] getRandomRgb() {
		  //int num = Math.round(0xffffff * Math.random());
		int[] num=new int[3];
		  num[0] = (int) Math.floor(Math.random()*256);
		  num[1] = (int) Math.floor(Math.random()*256);
		  num[2] = (int) Math.floor(Math.random()*256);
		  return num;
	}
	public static int[] getBetterRandomRgb() {
		int[] num=new int[3];
		  num[0] = generateRandomInt(0,255);
		  num[1] = generateRandomInt(0,255);
		  num[2] = generateRandomInt(0,255);
		  return num;
	}
	public static float getRandomHue() {
		  //int num = Math.round(0xffffff * Math.random());
		float num;
		  num = (float) Math.floor(Math.random()*360);

		  return num;
	}
	public static float[][] getColors(int r, int g,int b,int r2,int g2,int b2) {

	    float[][] hsb=new float[2][3];
	    hsb[0]= Color.RGBtoHSB(r, g, b, null);
	    hsb[1]=Color.RGBtoHSB(r2, g2, b2, null);
	    return hsb;

	}
	public static double[] generateRandomPair(double rs1, double re1,double rs2,double re2) {
		double[] d=new double[2];
		double d1,d2;
		d1=generateRandomDouble(rs1,re1);
		d2=generateRandomDouble(rs2,re2);
		
		d[0]=d1;
		d[1]=d2;
		/*if(Math.max(d1, d2)==d1) {
			d[0]=Math.round(d1);
			d[1]=Math.round(d2);
		}else
			d[0]=Math.round(d2);
			d[1]=Math.round(d1);
			*/
		return d;
	}
	public static double generateRandomDouble(double min, double max) {
		  return ThreadLocalRandom.current().nextDouble(min, max);
		}
	public static int generateRandomInt(int min, int max) {
		  return ThreadLocalRandom.current().nextInt(min,max);
		}
}
