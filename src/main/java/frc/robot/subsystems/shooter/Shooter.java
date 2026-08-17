package frc.robot.subsystems.shooter;

import com.ctre.phoenix6.configs.CANcoderConfiguration;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.CANcoder;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.FeedbackSensorSourceValue;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.ctre.phoenix6.signals.SensorDirectionValue;

import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Voltage;

public class Shooter {
    private final TalonFX motor = new TalonFX(ShooterConstants.MOTOR_ID);
    private final CANcoder cancoder = new CANcoder(ShooterConstants.CANCODER_ID);

    private final VelocityVoltage velocityVoltage = new VelocityVoltage(ShooterConstants.SPIN_VELOCITY);

    public Shooter() {
        TalonFXConfiguration motorConfig = new TalonFXConfiguration();

        motorConfig.MotorOutput.NeutralMode = NeutralModeValue.Coast;
        motorConfig.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;

        motorConfig.Feedback.FeedbackSensorSource = FeedbackSensorSourceValue.FusedCANcoder;
        motorConfig.Feedback.FeedbackRemoteSensorID = ShooterConstants.CANCODER_ID;
        motorConfig.Feedback.SensorToMechanismRatio = ShooterConstants.SENSOR_TO_MECHANISM_RATIO;
        motorConfig.Feedback.RotorToSensorRatio = ShooterConstants.ROTOR_TO_SENSOR_RATIO;

        motorConfig.Slot0.kP = ShooterConstants.KP;
        motorConfig.Slot0.kS = ShooterConstants.KS;
        motorConfig.Slot0.kV = ShooterConstants.KV;

        motor.getConfigurator().apply(motorConfig);

        CANcoderConfiguration CANcoderConfig = new CANcoderConfiguration();

        CANcoderConfig.MagnetSensor.SensorDirection = SensorDirectionValue.Clockwise_Positive;

        cancoder.getConfigurator().apply(CANcoderConfig);
    }

    public Voltage getVoltage() {
        return motor.getMotorVoltage().getValue();
    }

    public AngularVelocity getVelocity() {
        return cancoder.getVelocity().getValue();
    }

    public void stop() {
        motor.stopMotor();
    }

    public void spinVoltage() {
        motor.setVoltage(ShooterConstants.SPIN_VOLTAGE);
    }

    public void spinVelocity() {
        motor.setControl(velocityVoltage);
    }

}
