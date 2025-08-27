package net.rks.appenders;

import net.rks.LogMessage;
import net.rks.formatter.LogFormatter;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;

public class FileAppender implements LogAppender{
    private final LogFormatter formatter;
    private final BufferedWriter writter;
    public FileAppender(LogFormatter formatter, String fileName) {
        this.formatter = formatter;
        try{
            this.writter = new BufferedWriter(new FileWriter(fileName,true));
        } catch (Exception e) {
            throw new RuntimeException("Failed to open file - "+e);
        }
    }
    @Override
    public synchronized void append(LogMessage message) {
        try {
            writter.append(formatter.format(message));
            writter.newLine();
            writter.flush();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
