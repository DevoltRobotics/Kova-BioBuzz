package org.firstinspires.ftc.teamcode.command.transfer;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystems.AlecSubsystem;

public class ParabolasOpenCmd extends CommandBase {

    AlecSubsystem subsystem;


    public ParabolasOpenCmd(AlecSubsystem subsystem) {
        this.subsystem = subsystem;
        addRequirements(subsystem);
    }

    @Override
    public void execute() {
        subsystem.parabolasOpen();
        cancel();
    }

}
