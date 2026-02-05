package frc.robot.subsystems;

import java.lang.reflect.Constructor;

import com.ctre.phoenix6.hardware.Pigeon2;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

//TODO: Set this system to auto run when the gyro detects too much tilt MAYBE!!
public class Stab extends SubsystemBase {
    private TalonFX stabDriver;
    private Pigeon2 pidgy;

    public Stab(TalonFX drive) {
        stabDriver = drive;
    }

    @Override
    public void periodic() {
        // if (Math.abs(pidgy.getRotation3d().getMeasureY().baseUnitMagnitude()) > 15) {
        //     this.set(0.5);
        // } else {
        //    this.set(0);
        // }

    }

    public void set(double speed) {
        stabDriver.set(speed);
    }

    public void stop() {
        this.set(0);
    }
}
