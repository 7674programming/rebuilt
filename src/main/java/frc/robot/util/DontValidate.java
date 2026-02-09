package frc.robot.util;

import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// Largely, don't touch...
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Inherited
/**
 * Prevents the robot program from handling errors via the Error interface for this subsystem
 * This can be done for the following reasons...
 * "inoperable" -> This subsystem cant have errors handleable by the interface
 * "failsafe" -> This subsystem has failsafes built in
 * "dont_wanna" -> You just dont want error recovery (Use for non-native things...)
 */
public @interface DontValidate {
    String value() default "inoperable";
}