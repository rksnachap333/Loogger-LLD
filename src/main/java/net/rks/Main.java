package net.rks;

import lombok.extern.java.Log;
import net.rks.appenders.ConsoleAppender;
import net.rks.appenders.FileAppender;
import net.rks.formatter.JsonFormatter;
import net.rks.formatter.PlainTextFormatter;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Logger logger = Logger.getInstance();
        LogHandlerConfiguration.addAppender(
                LogLevel.INFO,
                new ConsoleAppender(new PlainTextFormatter())
        );
        LogHandlerConfiguration.addAppender(
                LogLevel.ERROR,
                new ConsoleAppender(new PlainTextFormatter())
        );
        LogHandlerConfiguration.addAppender(
                LogLevel.ERROR,
                new FileAppender(new PlainTextFormatter(), "log.txt")
        );

        logger.info("This is Rajesh Designing Logger library.");
        logger.error("Oh no, there is an error.");

    }
}