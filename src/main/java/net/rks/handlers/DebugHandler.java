package net.rks.handlers;

import net.rks.LogLevel;

public class DebugHandler extends LogHandler{
    @Override
    protected boolean canHandle(LogLevel logLevel) {
        return logLevel == LogLevel.DEBUG;
    }
}
