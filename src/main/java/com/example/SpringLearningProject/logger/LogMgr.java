package com.example.SpringLearningProject.logger;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

import java.io.PrintWriter;
import java.io.StringWriter;

public class LogMgr {

    private LogMgr() {} // Should not be instantiated by anyone else

    public static Logger springLog ;
    public static Logger eventLog;
    public static Logger errorLog;

    static {
        springLog = LogManager.getLogger("spring-log");
        eventLog = LogManager.getLogger("event-log");
        errorLog = LogManager.getLogger("error-log");
    }

    public static void logException(Logger logger, Exception e, String requestId) {
        StringWriter sw = new StringWriter();
        e.printStackTrace(new PrintWriter(sw));
        springLog.error("RequestId: {} " + requestId + " stacktrace: {}" + sw.toString() );
    }

    public static void log(Logger logger, String message, String requestId) {
        logger.info("RequestId: " + requestId + " msg: " + message);
    }
}
