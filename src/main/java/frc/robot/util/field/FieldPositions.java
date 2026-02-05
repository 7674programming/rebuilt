package frc.robot.util.field;

import static edu.wpi.first.units.Units.Inches;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import edu.wpi.first.math.geometry.Pose3d;
import edu.wpi.first.units.measure.Distance;

public class FieldPositions {
    private FieldPositions() {}

    private static Pose3d helperPosition(double x, double y, double z) {
        return new Pose3d(
            Distance.ofBaseUnits(x, Inches),
            Distance.ofBaseUnits(y, Inches),
            Distance.ofBaseUnits(z, Inches),
            null
        );
    }

    public static Map<FieldObjects, Pose3d> map = 
        new HashMap<FieldObjects, Pose3d>();

    static {
        Map<FieldObjects, Pose3d> temp = new HashMap();

        temp.put(FieldObjects.BluHub, helperPosition(0, 72, 0));
        temp.put(FieldObjects.BluDepot, null);
        temp.put(FieldObjects.BluTower, null);
        temp.put(FieldObjects.BluOutpost, null);
        temp.put(FieldObjects.BluLeftTrench, null);
        temp.put(FieldObjects.BluRightTrench, null);
        temp.put(FieldObjects.RedHub, helperPosition(0, 72, 0));
        temp.put(FieldObjects.RedDepot, null);
        temp.put(FieldObjects.RedTower, null);
        temp.put(FieldObjects.RedOutpost, null);
        temp.put(FieldObjects.RedLeftTrench, null);
        temp.put(FieldObjects.RedRightTrench, null);
        
        map = Collections.unmodifiableMap(temp);
    }
}
