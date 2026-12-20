package DesignPattern.Behavioural.ChainOfResponsibility;

public abstract class LogProcessor {

    public static final int INFO_LOG = 1;
    public static final int DEBUG_LOG = 2;
    public static final int ERROR_LOG = 3;

    protected LogProcessor nextProcessor;

    LogProcessor(LogProcessor nextProcessor) {
        this.nextProcessor = nextProcessor;
    }

    public void processLog(int loglevel, String logMessage) {
        if (nextProcessor != null) {
            nextProcessor.processLog(loglevel, logMessage);
        }
    }
}
