package frc.robot.util.field;

import static edu.wpi.first.units.Units.Seconds;

import java.util.NoSuchElementException;

import edu.wpi.first.units.measure.Time;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.DriverStation.Alliance;

/**
 * Specifies a lot of functions for collecting data from the field.
 * Good for getting match score info, RP information. Relatively useless.
 * Part of the auto framework
 * Mostly wraps DriverStation with some exception handling
 */
public class FMSInterface {
    private FMSInterface() {}

    /**
     * Exact same as getAlliance but does not handle the NoSuchElementException.
     * @return current alliance
     * @throws NoSuchElementException if element is not found.
     */
    public static Alliance getAllianceNoHandler() throws NoSuchElementException {
        try {
            return DriverStation.getAlliance().get();
        } catch (NoSuchElementException e) {
            throw e;
        }        
    }

    public static Time getMatchTimeRemainingTime() {
        return Time.ofBaseUnits(DriverStation.getMatchTime(), Seconds);
    }

    public static String getEventName() {
        // Who touched my codebase?
        return DriverStation.getEventName();
    }
}
