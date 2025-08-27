package net.rks.appenders;

import lombok.RequiredArgsConstructor;
import net.rks.LogMessage;
import net.rks.formatter.LogFormatter;

@RequiredArgsConstructor
public class ConsoleAppender implements LogAppender{

    private final LogFormatter logFormatter;
    @Override
    public void append(LogMessage message) {
        System.out.println(logFormatter.format(message));
    }
}
