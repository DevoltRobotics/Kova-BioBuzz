package org.firstinspires.ftc.teamcode.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.RunCommand;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;

import org.firstinspires.ftc.teamcode.util.Alliance;
import org.firstinspires.ftc.teamcode.util.OpModeCommand;

@Autonomous(name = "Auto Park Red", preselectTeleOp = "Red TeleOp")
public class AutoParkRed extends OpModeCommand {
    public AutoParkRed() {
        super(Alliance.RED);
    }

    @Override
    public void initialize() {
        new SequentialCommandGroup(
                pedroSubsystem.manualTimeCmd(0.5, 0, 0, 0.5)
        ).schedule();
    }
}

