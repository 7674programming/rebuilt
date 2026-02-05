package frc.robot.subsystems;

import java.util.Vector;

import edu.wpi.first.math.estimator.PoseEstimator3d;
import edu.wpi.first.math.geometry.Pose3d;
import edu.wpi.first.math.geometry.Quaternion;
import edu.wpi.first.math.geometry.Rotation3d;
import edu.wpi.first.math.geometry.Translation3d;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.util.Limelight;

public class Vision extends SubsystemBase {
    private Vector<Limelight> limelights = new Vector<Limelight>();
    private Pose3d lastGoodPose = new Pose3d();

    public Vision() {
        CommandScheduler.getInstance().registerSubsystem(this);
    }

    public Vision withLimelight(Limelight lime) {
        this.limelights.addElement(lime);
        return this;        
    }

    // TODO:

    private double calcStdev(Vector<Double> set) {
        if (set.size() <= 1) return 0.0;
        double sum = 0.0;

        for (double n : set) sum += n;
        double mean = sum / set.size();

        double sqrDiffSum = 0.0;
        for (double n : set) sqrDiffSum += (n - mean)*(n - mean);

        double variance = sqrDiffSum / set.size();
        return Math.sqrt(variance);
    }

    private Pose3d getPoseStandardDeviation(Vector<Pose3d> poses) {
        if (poses.size() == 0) return new Pose3d();

        Vector<Double> X  = new Vector();
        Vector<Double> Y  = new Vector();
        Vector<Double> Z  = new Vector();
        Vector<Double> RX = new Vector();
        Vector<Double> RY = new Vector();
        Vector<Double> RZ = new Vector();
        Vector<Double> RW = new Vector();
        Pose3d fin;
        Quaternion finr;
        
        for (Pose3d p : poses) {
            X.addElement(p.getX());
            Y.addElement(p.getY());
            Z.addElement(p.getZ());
            RX.addElement(p.getRotation().getQuaternion().getX());
            RY.addElement(p.getRotation().getQuaternion().getY());
            RZ.addElement(p.getRotation().getQuaternion().getZ());
            RW.addElement(p.getRotation().getQuaternion().getZ());
        }

        finr = new Quaternion(
              calcStdev(RW)
            , calcStdev(RX)
            , calcStdev(RY)
            , calcStdev(RZ)
        );

        fin = new Pose3d(
              calcStdev(X)
            , calcStdev(Y)
            , calcStdev(Z)
            , new Rotation3d(finr)
        );
        
        return fin;
    }

    private boolean isStdevAcceptable(Pose3d stdevPose) {
        if (stdevPose.getX() >= 1 || stdevPose.getX() <= -1) return false;
        if (stdevPose.getY() >= 1 || stdevPose.getY() <= -1) return false;
        if (stdevPose.getZ() >= 1 || stdevPose.getZ() <= -1) return false;
        if (stdevPose.getRotation().getQuaternion().getW() >= 1
         || stdevPose.getRotation().getQuaternion().getW() <= -1) return false;
        if (stdevPose.getRotation().getQuaternion().getX() >= 1
         || stdevPose.getRotation().getQuaternion().getX() <= -1) return false;
        if (stdevPose.getRotation().getQuaternion().getY() >= 1
         || stdevPose.getRotation().getQuaternion().getY() <= -1) return false;
        if (stdevPose.getRotation().getQuaternion().getZ() >= 1
         || stdevPose.getRotation().getQuaternion().getZ() <= -1) return false;
        return true;
    }

    public Pose3d getRobotPose3d() {
        Pose3d position = new Pose3d();
        Translation3d transFinal = new Translation3d(0, 0, 0);
        Quaternion rotFinal = new Quaternion();

        Vector<Pose3d> poses = new Vector<Pose3d>();

        for (Limelight lime : limelights)
            poses.addElement(lime.getBotPose());

        for (Pose3d pose : poses) {
            transFinal = transFinal.plus(pose.getTranslation());
            rotFinal = rotFinal.times(pose.getRotation().getQuaternion());
        }

        rotFinal.normalize();

        Translation3d avgTrans = transFinal.div(poses.size());
        Rotation3d avgRot = new Rotation3d(rotFinal);
        Pose3d stdev = getPoseStandardDeviation(poses);

        return (isStdevAcceptable(stdev)) ? lastGoodPose : (new Pose3d(avgTrans, avgRot));
    }
}
