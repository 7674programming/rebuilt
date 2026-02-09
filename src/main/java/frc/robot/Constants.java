package frc.robot;

import frc.robot.util.LogLevel;

// NOTICE: When setting motor IDs and PWM/DIO channels, these are checked globally
// THE ROBOT WILL SHUTDOWN IMMEDIATELY IF THERE ARE DUPLICATES!!!
public final class Constants {
    private Constants() {}

    /**
     * Has to do with things that are logged.
     */
    public static final class LoggerConstants {
        /**
         * Sets the log level minimum to log at
         * See {@link frc.robot.util.LogLevel}
         */
        public static final LogLevel kLogLevel = LogLevel.Info;
    }

    /**
     * Everything relating to the shooter
     * See {@link frc.robot.subsystems.Shooter}
     */
    public static final class ShooterConstants {
        public static final int
            flyWheelMotorID = 15, // ID of the flywheel motor
            feedMotorID = 0;      // ID of the feed motor

        public static final String
            flyWheelMotorBus = "rio", // CANBus of the flywheel motor
            feedMotorBus = "rio";     // CANBus of the feed motor

        /**
         * If you do not know what these do, ask Glen
         * (I barely know myself...)
         */
        public static final double
            flyWheelP = 0.0,  // Proportional Gain
            flyWheelI = 0.0,  // Integral Gain
            flyWheelD = 0.0,  // Derivative Gain
            flyWheelS = 0.0;  // Static Friction FFWD

        public static final double
            feedP = 0.0, // Proportional Gain
            feedI = 0.0, // Integral Gain
            feedD = 0.0, // Derivative Gain
            feedS = 0.0; // Static Friction FFWD

    }

    // Sets the robot to debug mode
    public static final boolean kRobotDebug = true;
    // Sets the minimum log level to display on screen
    public static final LogLevel kLogThreshold = (kRobotDebug) ? LogLevel.Info : LogLevel.Advisory;
}
