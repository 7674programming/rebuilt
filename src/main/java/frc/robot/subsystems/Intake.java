package frc.robot.subsystems;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Intake extends SubsystemBase {
    private TalonFX intakeMotor;

    public Intake(int id, CANBus bus) {
        CommandScheduler.getInstance().registerSubsystem(this);

        intakeMotor = new TalonFX(id, bus);
    }

    //NOTE: it could be a good idea to Agitate the balls when intaking
    // A good way to do this in theory is spinning the feeder backwards.

    public void startIntake() {
        intakeMotor.set(-0.6);
        
    }

    public void stopIntake() {
        intakeMotor.set(0);
    }
}