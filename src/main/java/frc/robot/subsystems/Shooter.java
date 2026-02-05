package frc.robot.subsystems;

import static edu.wpi.first.units.Units.RotationsPerSecond;

import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.Slot1Configs;
import com.ctre.phoenix6.controls.StaticBrake;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.wpilibj.Servo;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.commands.LogCommands;
import frc.robot.util.DontValidate;
import frc.robot.util.LogLevel;
import frc.robot.util.Utils;

@DontValidate("failsafe")
public class Shooter extends SubsystemBase {
    private boolean failsafeMotorNotActivated;

    private TalonFX shooterMotor;
    private TalonFX feederMotor;
    private Slot0Configs slot0;
    private Servo angleServo;

    private static final double kFlapZeroDegrees = 130.00f;
    private static final double kFlapFullDegrees = 81.00f;

    public double flapAngle  = 5.00f;
    public double servoAngle = 130.00f;

    public Shooter(TalonFX shooter, int servoChan) {
        CommandScheduler.getInstance().registerSubsystem(this);

        shooterMotor = shooter;
        angleServo = new Servo(servoChan);

        // FIXME: These were never tuned!!!
        // NOTE: This is where you put the values for the shooter PID
        // for P, I, and D; the values are set in the withKP, withKI, and withKD methods below.
        slot0 = new Slot0Configs()
            .withKP(0.01)
            .withKI(0.01)
            .withKD(0.01);

        

        this.failsafeMotorNotActivated = !shooterMotor.getIsProLicensed().getValue().booleanValue();

        if (failsafeMotorNotActivated) {
            LogCommands.log(LogLevel.Warning, "Motor not PRO Licensed, not using pro features");
        } else {
            shooterMotor.getConfigurator().apply(slot0);
        }
    }

    @Override
    public void periodic() {
        this.setAngle(flapAngle);
    }

    /**
     * Sets the shooter wheel speed
     * @param speed wheel speed in RPS
     */
    public void set(double speed) {
        if (!failsafeMotorNotActivated) {
            shooterMotor.setControl(new VelocityVoltage(AngularVelocity.ofBaseUnits(-speed, RotationsPerSecond)));
        } else {
            shooterMotor.set((-speed / 1.5) / (60 / 1.5));
        }
    }

    public void halt() {
        if (!failsafeMotorNotActivated) {
            shooterMotor.setControl(new StaticBrake());
        } else {
            shooterMotor.set(0);
        }
    }

    public void feedStart() {
        feederMotor.set(0.25);
    }

    public void feedStop() {
        feederMotor.set(0);
    }

    /**
     * Does some math to set the flap angle
     * @param angle
     */
    public void setAngle(double angle) {
        double angleInput = (double) Utils.clamp(angle, (double) 30.0, (double) 5.0);
        // NOTE: This is the regression model for the flap, do not touch this!
        double angleApplied = (-1.56 * angleInput)+127.8;
        double angleFinal = Utils.clamp(angleApplied, kFlapZeroDegrees, kFlapFullDegrees); 
        Commands.print("Applying " + angleFinal + " Degrees");
        angleServo.setAngle(angleFinal);
    }
}
