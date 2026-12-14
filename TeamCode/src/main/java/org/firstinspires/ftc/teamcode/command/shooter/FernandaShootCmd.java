package org.firstinspires.ftc.teamcode.command.shooter;

import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystems.AlecSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.AndreaSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.FernandaSubsystem;

public class FernandaShootCmd extends CommandBase {

    FernandaSubsystem subsystem;
    AlecSubsystem transferSubsystem;
    double nectarTargetVelcoity;

    public FernandaShootCmd(FernandaSubsystem subsystem, AlecSubsystem transferSubsystem, double nectarTargetVelocity) {
        this.subsystem = subsystem;
        this.transferSubsystem = transferSubsystem;
        this.nectarTargetVelcoity = nectarTargetVelocity;
        addRequirements(subsystem);
    }

    @Override
    public void execute() {
        subsystem.setNectarTargetVelocity(nectarTargetVelcoity);
    }

    @Override
    public void end(boolean interrupted) {
        subsystem.santiagoAmaAMechrams();
        transferSubsystem.parabolasClose();
    }

}