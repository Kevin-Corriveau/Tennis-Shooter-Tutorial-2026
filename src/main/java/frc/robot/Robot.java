// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;

public class Robot extends TimedRobot {
  private final RobotContainer m_robotContainer;

  public Robot() {
    m_robotContainer = new RobotContainer();
  }

  @Override
  public void teleopPeriodic() {
    m_robotContainer.bindings();
    
    System.out.println("Velocity: " + Subsystems.shooter.getVelocity());
    System.out.println("Voltage: " + Subsystems.shooter.getVoltage());
  }

  @Override public void robotPeriodic() {}
  @Override public void disabledInit() {}
  @Override public void disabledPeriodic() {}
  @Override public void disabledExit() {}
  @Override public void autonomousInit() {}
  @Override public void autonomousPeriodic() {}
  @Override public void autonomousExit() {}
  @Override public void teleopInit() {}
  @Override public void teleopExit() {}
  @Override public void testInit() {}
  @Override public void testPeriodic() {}
  @Override public void testExit() {}
}
