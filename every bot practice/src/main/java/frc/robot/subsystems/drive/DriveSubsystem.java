package frc.robot.subsystems.drive;

import com.ctre.phoenix.motorcontrol.TalonSRXControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;

public class DriveSubsystem{ 
    private TalonSRX frontLeft = new TalonSRX(0);
    private TalonSRX frontRight = new TalonSRX(1);
    private TalonSRX backLeft = new TalonSRX(2);
    private TalonSRX backRight = new TalonSRX(3);

   public void setPercent(double percent) {
        frontLeft.set(TalonSRXControlMode.PercentOutput, percent);
        frontRight.set(TalonSRXControlMode.PercentOutput, percent);
        backLeft.set(TalonSRXControlMode.PercentOutput, percent);
        backRight.set(TalonSRXControlMode.PercentOutput, percent);
   }}