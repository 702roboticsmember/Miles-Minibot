// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.TalonSRXControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class DriveSubsystem extends SubsystemBase {
  private TalonSRX leftMotor = new TalonSRX(60);
  private TalonSRX rightMotor = new TalonSRX(61);
  public double death = 0;
  public boolean tank = false;
  
  /** Creates a new DriveSubsystem. */
  public DriveSubsystem() {}

  @Override
  public void periodic() {
    if(death > 0 ) {
      death = death - 0.01;
    }
    if(death < 0) {
      death = death + 0.01;
    }
    // This method will be called once per scheduler run
  }

  public void setLeft(double speed) {
    leftMotor.set(TalonSRXControlMode.PercentOutput, speed);
  }
  public void setRight(double speed) {
    rightMotor.set(TalonSRXControlMode.PercentOutput, speed);
  }
  public void set(double left, double right) {
    setLeft(left + death);
    setRight(right + death);
  }

  public void spinLeft() {
    death = 1;
  }

  public void spinRight() {
    death = -1;
  }
}
