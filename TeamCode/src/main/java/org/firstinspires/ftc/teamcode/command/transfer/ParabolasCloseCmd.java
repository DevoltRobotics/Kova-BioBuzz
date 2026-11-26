package org.firstinspires.ftc.teamcode.command.transfer;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystems.AlecSubsystem;

public class ParabolasCloseCmd extends CommandBase {

    AlecSubsystem subsystem;


    public ParabolasCloseCmd(AlecSubsystem subsystem) {
        this.subsystem = subsystem;
        addRequirements(subsystem);
    }

    @Override
    public void execute() {
        subsystem.parabolasClose();
        cancel();
    }

    @Override
    public boolean isFinished() {
        return true;
    }
}
