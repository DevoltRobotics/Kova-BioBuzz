package org.firstinspires.ftc.teamcode.command.shooter;

import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystems.AlecSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.AndreaSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.FernandaSubsystem;

public class AndreaShootCmd extends CommandBase {

    AndreaSubsystem subsystem;
    AlecSubsystem transfersubsystem;
    double pollenTargetVelocity;

    ElapsedTime waitShoot = new ElapsedTime();

    public AndreaShootCmd(AndreaSubsystem subsystem, AlecSubsystem transfersubsystem, double pollenTargetVelocity) {
        this.subsystem = subsystem;
        this.transfersubsystem = transfersubsystem;
        this.pollenTargetVelocity = pollenTargetVelocity;
        addRequirements(subsystem);
    }

    @Override
    public void execute() {
        subsystem.setPollenTargetVelocity(pollenTargetVelocity);
    }

    @Override
    public void end(boolean interrupted) {
        subsystem.santiagoAmaAMechrams();
        transfersubsystem.parabolasClose();
    }

}