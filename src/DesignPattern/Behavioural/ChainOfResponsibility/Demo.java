package DesignPattern.Behavioural.ChainOfResponsibility;

public class Demo {
    public static void main(String[] args) {
        // Create the chain of log processors:
        // errorLogProcessor is the last in the chain (handles only ERROR logs)
        LogProcessor errorLogProcessor = new ErrorLogProcessor(null);

        // infoLogProcessor handles INFO logs, passes unhandled logs to errorLogProcessor
        LogProcessor infoLogProcessor = new InfoLogProcessor(errorLogProcessor);

        // debugLogProcessor is the first in the chain (handles DEBUG logs, passes to
        // infoLogProcessor)
        LogProcessor debugLogProcessor = new DebugLogProcessor(infoLogProcessor);

        // The flow for each log:
        // 1. debugLogProcessor tries to handle the log.
        // 2. If it can't, it passes to infoLogProcessor.
        // 3. If infoLogProcessor can't handle, it passes to errorLogProcessor.
        // 4. If none can handle, the log is ignored.

        // Process logs with different levels
        debugLogProcessor.processLog(
                LogProcessor.DEBUG_LOG, "This is a debug message."); // Handled by DebugLogProcessor
        debugLogProcessor.processLog(
                LogProcessor.INFO_LOG, "This is an info message."); // Handled by InfoLogProcessor
        debugLogProcessor.processLog(
                LogProcessor.ERROR_LOG,
                "This is an error message."); // Handled by ErrorLogProcessor
        debugLogProcessor.processLog(
                999,
                "This is a message with an unknown log level."); // Not handled by any processor
    }
}
