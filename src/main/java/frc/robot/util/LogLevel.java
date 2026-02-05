package frc.robot.util;

public enum LogLevel {
    Debug(0),
    Info(1),
    Advisory(2),
    Warning(3),
    Error(4),
    Critical(5), 
    Fatal(6);

    private int intValue;
    
    private LogLevel(int i) {
        this.intValue = i;
    }

    public int toInteger() {
        return this.intValue;
    }    
}
