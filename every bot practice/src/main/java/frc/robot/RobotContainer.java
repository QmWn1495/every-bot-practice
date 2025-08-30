package frc.robot;

import edu.wpi.first.wpilibj.XboxController;
import frc.robot.subsystems.drive.DriveSubsystem;

public class RobotContainer {
    private DriveSubsystem driveSubsystem = new DriveSubsystem();
    private XboxController controller = new XboxController(0);
    public RobotContainer(){
     configureBindings();   
    }

    public void configureBindings(){
  
    }

}
