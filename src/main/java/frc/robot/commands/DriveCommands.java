package frc.robot.commands;

import static edu.wpi.first.units.Units.Degrees;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.CommandBobDrivetrain;

public class DriveCommands {
    private DriveCommands() {}

    public static Command rotateBy(Angle angle, CommandBobDrivetrain drive) {
        Angle finalAngle = angle.plus(drive.getFacing());
        return Commands.runOnce(() -> drive.newTarget(finalAngle), drive);
    }
}
