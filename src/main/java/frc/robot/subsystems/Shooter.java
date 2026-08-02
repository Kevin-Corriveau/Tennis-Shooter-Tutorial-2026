package frc.robot.subsystems;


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
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Shooter extends SubsystemBase {
    private final TalonFX motor = new TalonFX(ShooterConstants.MOTOR_ID);
    private final CANcoder CANcoder = new CANcoder(ShooterConstants.CANCODER_ID);

    private final VelocityVoltage velocityVoltage = new VelocityVoltage(0);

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

        CANcoderConfiguration CANcoderConfig = new CANcoderConfiguration();

        CANcoderConfig.MagnetSensor.withSensorDirection(SensorDirectionValue.Clockwise_Positive);



        this.CANcoder.getConfigurator().apply(CANcoderConfig);
        this.motor.getConfigurator().apply(motorConfig);
        
        this.setDefaultCommand(this.run(this::stop));
    }

    public void stop() {
        this.motor.stopMotor();
    }

    public void spinVoltage(double volts) {
        this.motor.setVoltage(volts);
    }

    public void spinVelocity(AngularVelocity velocity) {
        this.motor.setControl(this.velocityVoltage
            .withVelocity(velocity));
    }

    public Command stopCmd() {
        return this.runOnce(this::stop);
    }


    public Command velocityVoltageCmd(AngularVelocity velocity) {
        return this.run(()->spinVelocity(velocity));
    }

    public Command voltageSpinCmd() {
        return this.run(() -> spinVoltage(ShooterConstants.SPIN_VOLTAGE));
    }

    public AngularVelocity getvVelocity(){
        return CANcoder.getVelocity().getValue();
    }

    public Voltage getVoltage(){
        return motor.getMotorVoltage().getValue();
    }
}
