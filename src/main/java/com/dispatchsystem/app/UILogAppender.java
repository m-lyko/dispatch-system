package com.dispatchsystem.app;

import ch.qos.logback.core.AppenderBase;
import ch.qos.logback.classic.spi.ILoggingEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

public class UILogAppender extends AppenderBase<ILoggingEvent> {

    private static final ConcurrentLinkedQueue<String> logBuffer = new ConcurrentLinkedQueue<>();

    @Override
    protected void append(ILoggingEvent eventObject) {
        logBuffer.add(eventObject.getFormattedMessage());
    }

    public static List<String> consumeLogs() {
        List<String> logsCopy = new ArrayList<>();
        String log;
        while((log = logBuffer.poll()) != null) {
            logsCopy.add(log);
        }
        return logsCopy;
    }
    
}
