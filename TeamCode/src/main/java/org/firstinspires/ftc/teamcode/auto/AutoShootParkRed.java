package org.firstinspires.ftc.teamcode.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;

import org.firstinspires.ftc.teamcode.command.shooter.AndreaShootParabolasCmd;
import org.firstinspires.ftc.teamcode.util.Alliance;
import org.firstinspires.ftc.teamcode.util.OpModeCommand;

@Autonomous(name = "Auto Shoot Park Red", preselectTeleOp = "Red TeleOp")
public class AutoShootParkRed extends OpModeCommand {

    private Command autoCommand;

    public AutoShootParkRed() {
        super(Alliance.RED);
    }

    @Override
    public void initialize() {
        new SequentialCommandGroup(
                new AndreaShootParabolasCmd(shooterSubsystem, transferSubsystem, intakeSubsystem, 3400, 3400).withTimeout(12000),

                pedroSubsystem.manualTimeCmd(0, -0.3, 0, 2.5),
                pedroSubsystem.manualTimeCmd(-0.4, 0, 0, 2),
                pedroSubsystem.manualTimeCmd(0, -0.5, 0, 1)
        ).schedule();
    }
}

