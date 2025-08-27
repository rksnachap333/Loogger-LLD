package net.rks.appenders;

import net.rks.LogMessage;

public interface LogAppender {

    void append(LogMessage message);
}
