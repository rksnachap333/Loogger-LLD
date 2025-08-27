package net.rks;

import net.rks.handlers.LogHandler;

public class Logger {

    private static final Logger INSTANCE = new Logger();

    private final LogHandler handlerChain;

    private Logger() {
        handlerChain = LogHandlerConfiguration.build();
    }

    public static Logger getInstance() {
        return INSTANCE;
    }

    private void log(LogLevel level, String message) {
        LogMessage logMessage = new LogMessage(level, message, System.currentTimeMillis());
        handlerChain.handle(logMessage);
    }

    public void debug(String msg){
        log(LogLevel.DEBUG, msg);
    }
    public void info(String msg){
        log(LogLevel.INFO, msg);
    }
    public void warn(String msg){
        log(LogLevel.WARN, msg);
    }
    public void error(String msg){
        log(LogLevel.ERROR, msg);
    }
    public void fatal(String msg) {
        log(LogLevel.FATAL, msg);
    }
}
