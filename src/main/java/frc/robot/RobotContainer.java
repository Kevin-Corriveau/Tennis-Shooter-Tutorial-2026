// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.Joystick;

public class RobotContainer {
  
  private final Joystick controller = new Joystick(0);

  public void bindings() {
    if(controller.getRawButton(1))
      Subsystems.shooter.spinVoltage();
    else if(controller.getRawButton(2))
      Subsystems.shooter.spinVelocity();
    else
      Subsystems.shooter.stop();
  }

}
