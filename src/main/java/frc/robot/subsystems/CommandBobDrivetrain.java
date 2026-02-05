package frc.robot.subsystems;

import static edu.wpi.first.units.Units.Degrees;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.Pigeon2;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class CommandBobDrivetrain extends SubsystemBase {
    private Pigeon2 pigeon;

    private TalonFX motorL;
    private TalonFX motorR;

    private TalonFXConfiguration configL;
    private TalonFXConfiguration configR;

    private double speedL; 
    private double speedR;

    private Angle facing;
    private Angle targetDirection;

    public CommandBobDrivetrain(int idL, int idR, CANBus bus) {
        CommandScheduler.getInstance().registerSubsystem(this);

        this.motorL = new TalonFX(idL, bus);
        this.motorR = new TalonFX(idR, bus);

        this.configL = new TalonFXConfiguration();
        this.configR = new TalonFXConfiguration();
    
        this.speedL = 0;
        this.speedR = 0;

        this.facing = Angle.ofBaseUnits(0, Degrees);
    }
    
    @Override
    public void periodic() {
        // This is open loop driving at the set speed parameters.
        this.motorL.set(this.speedL);
        this.motorR.set(this.speedR);
        this.facing = pigeon.getYaw().getValue();
    }

    /**
     * Sets the motor speeds, also sends a control to the motors once.
     * @param left
     * @param right
     */
    public void set(double left, double right) {
        this.speedL = left;
        this.speedR = right;
        this.motorL.set(left);
        this.motorR.set(right);
    }

    public Angle getFacing() {
        return this.facing;
    }

    public void newTarget(Angle direction) {
        this.targetDirection = direction;
    }

    public void newTarget(double speed) {
        this.speedL = this.speedR = speed;
    }
}