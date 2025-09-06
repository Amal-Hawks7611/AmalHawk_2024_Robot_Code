package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.swervedrive.SwerveSubsystem;
import frc.robot.PhotonVisionHelper;
import edu.wpi.first.math.geometry.Translation2d;

public class DriveToPhotonTag extends Command {

    private final SwerveSubsystem swerve;
    private final PhotonVisionHelper vision;

    private final double kX = 0.05;
    private final double kY = 0.05;
    private final double kRot = 0.02;

    public DriveToPhotonTag(SwerveSubsystem swerve, PhotonVisionHelper vision) {
        this.swerve = swerve;
        this.vision = vision;
        addRequirements(swerve);
    }

    @Override
    public void execute() {
        vision.update();

        if (vision.hasTarget()) {
            double xSpeed = kX * vision.getX(); 
            double ySpeed = kY * vision.getZ(); 
            double rotSpeed = kRot * vision.getYaw(); 

            swerve.drive(
                new Translation2d(xSpeed, ySpeed),
                rotSpeed,
                false 
            );
        } else {
            swerve.drive(new Translation2d(0,0), 0, true);
        }
    }

    @Override
    public boolean isFinished() {
        if (!vision.hasTarget()) return false;
        return Math.abs(vision.getX()) < 0.5 &&
               Math.abs(vision.getZ()) < 0.5 &&
               Math.abs(vision.getYaw()) < 1.0;
    }
}
