// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;
import edu.wpi.first.wpilibj.AddressableLED;

import edu.wpi.first.wpilibj.AddressableLEDBuffer;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj.util.Color;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class LEDSubsytem extends SubsystemBase {
  public Boolean rainbowMode = true;
  public Boolean randomMode = false;
  /** Creates a new LEDSubsytem. */
  private AddressableLED led = new AddressableLED(6);
  private AddressableLEDBuffer buffer = new AddressableLEDBuffer(56);
  private Color[] colors = new Color[56];
  public LEDSubsytem() {
    for (int i = 0; i < colors.length; i++) {
      colors[i] = Color.kBlack;
    }
    led.setLength(56);
    led.setData(buffer);
    led.start();
  }

  @Override
  public void periodic() {
    for (int i = 0; i < colors.length; i++) {
      buffer.setLED(i, colors[i]);
    }
    led.setData(buffer);
    // This method will be called once per scheduler run
    SmartDashboard.putString("Color", colors[0].toString());
  }

  public void setColor(double val) {
    // if(!offsetMode) {
    Color[] temp = new Color[56];
    
    for (int i = 0; i < temp.length; i++) {
      temp[i] = colors[i];
    }
    for (int j = 1; j < temp.length; j++) {
      colors[j] = temp[j-1];
    }
    colors[0] = Color.fromHSV((int)val, 255, 255);
    // } else {
    //   for (int i = 0; i < colors.length; i++) {
    //     colors[i] = Color.fromHSV((int)((i/(colors.length-1))*180 + val*180)%180, 255, 255);
    //   }


    // }
    // for (int i = 0; i < temp.length; i++) {
    //   temp[i] = buffer.getLED(i);
    // }
    // for (int i = 1; i < temp.length; i++) {
    //   buffer.setLED(i, temp[i-1]);
    // }
    // buffer.setLED(0, color);
  }

  public void update() {
    Color[] temp = new Color[56];
    for (int i = 0; i < temp.length; i++) {
      temp[i] = colors[i];
    }
    for (int j = 1; j < temp.length; j++) {
      colors[j] = temp[j-1];
    }
    colors[0] = temp[0];
    // for (int i = 0; i < temp.length; i++) {
    //   temp[i] = buffer.getLED(i);
    // }
    // for (int i = 1; i < temp.length; i++) {
    //   buffer.setLED(i, temp[i-1]);
    // }
    // buffer.setLED(0, temp[0]);
  }
}
