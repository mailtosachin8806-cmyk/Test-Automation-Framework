package com.utility;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerUtility {
//comes under singleton design pattern
//loggers are always assosciated with singleton design pattern	
//Singleton design pattern are basically with this particular class have only one object.
//Sinleton design pattern ensure that you will have only one object created for this particular class.
	  
  private LoggerUtility() {
	  
  }
  
  public static Logger getLogger(Class<?> clazz) {
	  Logger logger=null;
	  if(logger == null) {
		  logger = LogManager.getLogger(clazz);
	  }
	  
	  return logger;
	  
  }
}
