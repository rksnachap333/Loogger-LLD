package net.rks.formatter;

import net.rks.LogMessage;

public interface LogFormatter {

    String format(LogMessage message);
}
