# 2026 Robot Code

Summary.

All robot code is located in `src/main/java/frc/robot`. This will be reffered to as the "code folder" or "sources" or  "classpath"

## Basic understanding...

when importing something with the `import` keyword, it is located at frc.robot.\<location>.

## Important files
- Keybinds are placed here [RobotContainer.java](./src/main/java/frc/robot/RobotContainer.java)
You do not need to import this file
- You can find various utility functions here [Utils.java](./src/main/java/frc/robot/util/Utils.java)
You may find yourself needing to import this file sometimes, do so with
```Java
    import frc.robot.utils.Util;
```
- The shooter, our current working project is here [Shooter.java](./src/main/java/frc/robot/subsystems/Shooter.java)
This is rarely imported. If you need to though it is imported with
```Java
    import frc.robot.subsystems.Shooter;
```