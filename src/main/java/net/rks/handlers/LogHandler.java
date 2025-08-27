package net.rks.handlers;

import lombok.Setter;
import net.rks.LogLevel;
import net.rks.LogMessage;
import net.rks.appenders.LogAppender;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class LogHandler {

    @Setter
    protected LogHandler next;
    protected final List<LogAppender> appenders = new CopyOnWriteArrayList<>();

    public void subscribe(LogAppender observer) {
        appenders.add(observer);
    }

    public void notifyObserver(LogMessage message) {
        for(LogAppender appender : appenders) {
            appender.append(message);
        }
    }

    public void handle(LogMessage message) {
        if(canHandle(message.getLogLevel())) {
            notifyObserver(message);
        } else if(next != null) {
            next.handle(message);
        }
    }

    protected abstract boolean canHandle(LogLevel logLevel);
}
