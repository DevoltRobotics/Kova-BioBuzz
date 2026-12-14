package org.firstinspires.ftc.teamcode.command.shooter;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystems.AndreaSubsystem;

public class ConstantShootCmd extends CommandBase {

    AndreaSubsystem subsystem;

    public ConstantShootCmd(AndreaSubsystem subsystem) {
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