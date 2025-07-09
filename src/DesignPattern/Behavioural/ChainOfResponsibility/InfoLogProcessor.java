package DesignPattern.Behavioural.ChainOfResponsibility;

public class InfoLogProcessor extends LogProcessor{

    InfoLogProcessor(LogProcessor nextProcessor) {
        super(nextProcessor);
    }

    @Override
    public void processLog(int loglevel, String logMessage) {
        if (loglevel == INFO_LOG) {
            System.out.println("Info Log: " + logMessage);
        } else {
            super.processLog(loglevel, logMessage);
        }
    }

}
