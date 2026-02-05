package frc.robot.commands;

import java.util.function.Function;

import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.PrintCommand;
import frc.robot.Constants;
import frc.robot.util.LogLevel;

public class LogCommands {
    private LogCommands() {}

    public static PrintCommand log(LogLevel level, String x) {
        String prefix = "";
        if (level.toInteger() >= Constants.kLogThreshold.toInteger()) {
            switch (level) {
                case Advisory:
                    prefix = "ADVISORY: ";
                    break;
                case Critical:
                    prefix = "CRITICAL: ";
                    break;
                case Debug:
                    prefix = "DEBUG: ";
                    break;
                case Error:
                    prefix = "ERROR: ";
                    break;
                case Fatal:
                    prefix = "FATAL: ";
                    break;
                case Info:
                    prefix = "INFO: ";
                    break;
                case Warning:
                    prefix = "WARNING: ";
                    break;
            }
            return (PrintCommand) Commands.print(prefix + x);
        } else return (PrintCommand) Commands.none();
    } 
}
