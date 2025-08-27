package net.rks.handlers;

import net.rks.LogLevel;

public class FatalHandler extends LogHandler{
    @Override
    protected boolean canHandle(LogLevel logLevel) {
        return logLevel == LogLevel.FATAL;
    }
}
