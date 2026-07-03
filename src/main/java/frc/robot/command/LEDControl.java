// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.command;

import static edu.wpi.first.units.Units.Rotation;

import java.util.function.DoubleSupplier;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj.shuffleboard.Shuffleboard;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj.util.Color;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.LEDSubsytem;
// no leds currently on the robot
/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class LEDControl extends Command {
  DoubleSupplier RightX, RightY;
  LEDSubsytem ledSubsytem;
  double hue = 0;
  /** Creates a new LEDControl. */
  public LEDControl(DoubleSupplier x, DoubleSupplier y, LEDSubsytem sub) {
  RightX = x;
  RightY = y;
  ledSubsytem = sub;
  addRequirements(sub);
  
    // Use addRequirements() here to declare subsystem dependencies.
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    SmartDashboard.putBoolean("random", ledSubsytem.randomMode);
    SmartDashboard.putBoolean("rainbow", ledSubsytem.rainbowMode);
    if(ledSubsytem.randomMode) {
      ledSubsytem.setColor((int)(Math.random()*180));
      return;
    }

    if(ledSubsytem.rainbowMode) {
      hue = (hue + 4)%180;
      ledSubsytem.setColor(hue);
      return;
    }
    double x = RightX.getAsDouble();
    double y = RightY.getAsDouble();

    Rotation2d rot = Rotation2d.fromRadians(Math.atan2(x,y));
    double distance = Math.sqrt(x*x + y*y);
    SmartDashboard.putNumber("angle", (int)Math.round((rot.getRotations()+0.5)*180));
    // if(!ledSubsytem.offsetMode){
    if(distance > 0.25) {
    ledSubsytem.setColor((int)Math.round((rot.getRotations()+0.5)*180));
    } else {
      ledSubsytem.update();
    }
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {}

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
