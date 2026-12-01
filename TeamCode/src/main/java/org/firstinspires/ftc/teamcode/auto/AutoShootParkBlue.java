package org.firstinspires.ftc.teamcode.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;

import org.firstinspires.ftc.teamcode.command.shooter.AndreaShootParabolasCmd;
import org.firstinspires.ftc.teamcode.util.Alliance;
import org.firstinspires.ftc.teamcode.util.OpModeCommand;

@Autonomous(name = "Auto Shoot Park Blue", preselectTeleOp = "Blue TeleOp")
public class AutoShootParkBlue extends OpModeCommand {

    private Command autoCommand;

    public AutoShootParkBlue() {
        super(Alliance.BLUE);
    }

    @Override
    public void initialize() {
        new SequentialCommandGroup(
                new AndreaShootParabolasCmd(shooterSubsystem, transferSubsystem, intakeSubsystem, 3000, 3000).withTimeout(6000),
                pedroSubsystem.manualTimeCmd(0.5, 0, 0, 0.5)
        ).schedule();
    }
}

