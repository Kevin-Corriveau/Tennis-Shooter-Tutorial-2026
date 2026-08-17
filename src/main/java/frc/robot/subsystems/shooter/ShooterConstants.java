package frc.robot.subsystems.shooter;

import static edu.wpi.first.units.Units.RotationsPerSecond;


import edu.wpi.first.units.measure.AngularVelocity;

public abstract class ShooterConstants {
    public static final int MOTOR_ID = 11;
    public static final int CANCODER_ID = 10;

    public static final double KP = 0.5;
    ;
    public static final double KS = 0;
    public static final double KV = 1;
                

    public static final double SPIN_VOLTAGE = 6;
    public static final AngularVelocity SPIN_VELOCITY = RotationsPerSecond.of(100);
    public static final double SENSOR_TO_MECHANISM_RATIO = 1.0;
    public static final double ROTOR_TO_SENSOR_RATIO = 12/58;
}

