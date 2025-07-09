package DesignPattern.Behavioural.ChainOfResponsibility;

public class DebugLogProcessor extends LogProcessor{


    DebugLogProcessor(LogProcessor nextProcessor) {
        super(nextProcessor);
    }

    @Override
    public void processLog(int loglevel, String logMessage) {
        if (loglevel == DEBUG_LOG) {
            System.out.println("Debug Log: " + logMessage);
        } else {
            super.processLog(loglevel, logMessage);
        }
    }

}
