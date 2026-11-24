package org.firstinspires.ftc.teamcode.command.shooter;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystems.AndreaSubsystem;

public class AndreaConstantShootCmd extends CommandBase {

    AndreaSubsystem subsystem;
    double pollenTargetVelocity;
    double nectarTargetVelcoity;

    public AndreaConstantShootCmd(AndreaSubsystem subsystem) {
        this.subsystem = subsystem;

        addRequirements(subsystem);

    }

    @Override
    public void execute() {
        subsystem.constantVelcocity();
    }

    public void end(boolean inturrputed) {

    }


}