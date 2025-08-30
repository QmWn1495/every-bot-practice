package frc.robot.subsystems.drive.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.drive.DriveSubsystem;

public class RunPercentCommand extends Command {
    @Override
    public void initialize(){

    }
    @Override
    public void execute(){
        driveSubsystem.setPercent(percentOutput);

    }
    @Override
    public void end(boolean interrupt){

    }
    @Override
    public boolean isFinished(){
        return false;
    }
    public RunPercentCommand (double percent, DriveSubsystem driveSubsystem){
        percentOutput = percent;
        this.driveSubsystem = driveSubsystem;
    }
    private double percentOutput;
    private DriveSubsystem driveSubsystem;

}

//make it so that when the command ends we set the drive percentages to 0