package frc.robot.util;

import edu.wpi.first.math.geometry.Pose3d;

public class Limelight {
    private String name;

    public Limelight(String name) {
        System.out.println("Setting up limelight: " + name);
        this.name = LimelightHelpers.sanitizeName(name);
    }

    public Pose3d getBotPose() {
        return new Pose3d(LimelightHelpers.getBotPoseEstimate_wpiBlue(this.name).pose);
    }

    public boolean seesTag(int id) {
        return (int) LimelightHelpers.getFiducialID(name) == id;
    }

    public String getName() {
        return this.name;
    }
}
