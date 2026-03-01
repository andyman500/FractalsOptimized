package fractals;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.logging.Formatter;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

class MyLogger{
	private final static Logger LOGGER =  
            Logger.getLogger(Logger.GLOBAL_LOGGER_NAME); 

	//private final static Logger LOGGER = 
	//		 Logger.getLogger("logging.properties");
	
	public void makeInfoLog() {
		Logger parentLog= LOGGER.getParent();
			    if (parentLog!=null&&parentLog.getHandlers().length>0) parentLog.removeHandler(parentLog.getHandlers()[0]);
			    
		LOGGER.log(Level.INFO, "Logging started");
	}
}
