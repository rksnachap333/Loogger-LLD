package net.rks;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
public class LogMessage {
    private LogLevel logLevel;
    private String message;
    private long timeStamp;
}
