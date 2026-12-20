package DesignPattern.Behavioural.ChainOfResponsibility;

public class ErrorLogProcessor extends LogProcessor {
    ErrorLogProcessor(LogProcessor nextProcessor) {
        super(nextProcessor);
    }

    @Override
    public void processLog(int loglevel, String logMessage) {
        if (loglevel == ERROR_LOG) {
            System.out.println("Error Log: " + logMessage);
        } else {
            super.processLog(loglevel, logMessage);
        }
    }
}
