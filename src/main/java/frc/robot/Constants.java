package frc.robot;

import frc.robot.util.LogLevel;

public final class Constants {
    private Constants() {}

    // Sets the robot to debug mode
    public static final boolean kRobotDebug = true;

    // Sets the minimum log level to display on screen
    public static final LogLevel kLogThreshold = (kRobotDebug) ? LogLevel.Info : LogLevel.Advisory;
}
