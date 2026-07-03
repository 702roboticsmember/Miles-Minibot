// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.util.Color;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.command.ArcadeDrive;
import frc.robot.command.LEDControl;
import frc.robot.subsystems.DriveSubsystem;
import frc.robot.subsystems.LEDSubsytem;

public class RobotContainer {
  private final DriveSubsystem driveSubsystem = new DriveSubsystem();
  private final CommandXboxController cont = new CommandXboxController(0);
  // private final LEDSubsytem ledSubsytem = new LEDSubsytem();
  public RobotContainer() {
    // ledSubsytem.setDefaultCommand(new LEDControl(() -> cont.getRightX(), () -> cont.getRightY(), ledSubsytem));
    driveSubsystem.setDefaultCommand(new ArcadeDrive(() -> cont.getRightX(), () -> cont.getLeftY(), driveSubsystem));
    configureBindings();
  }

  private void configureBindings() {
    cont.leftTrigger().whileTrue(new InstantCommand(() -> driveSubsystem.spinRight()));
    cont.rightTrigger().whileTrue(new InstantCommand(() -> driveSubsystem.spinLeft()));
    // cont.a().whileTrue(new InstantCommand(() -> ledSubsytem.rainbowMode=!ledSubsytem.rainbowMode));
    // cont.b().whileTrue(new InstantCommand(() -> ledSubsytem.randomMode=!ledSubsytem.randomMode));
  }

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}