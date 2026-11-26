package org.firstinspires.ftc.teamcode;

import com.bylazar.configurables.annotations.Configurable;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.button.Trigger;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.command.intake.FlorGetOutCmd;
import org.firstinspires.ftc.teamcode.command.intake.FlorInCmd;
import org.firstinspires.ftc.teamcode.command.intake.IntakeInCmd;
import org.firstinspires.ftc.teamcode.command.intake.IntakeOutCmd;
import org.firstinspires.ftc.teamcode.command.shooter.AndreaConstantShootCmd;
import org.firstinspires.ftc.teamcode.command.shooter.AndreaLLShootCmd;
import org.firstinspires.ftc.teamcode.command.shooter.AndreaLLShootParabolasCmd;
import org.firstinspires.ftc.teamcode.command.shooter.AndreaShootCmd;
import org.firstinspires.ftc.teamcode.command.shooter.AndreaShootParabolasCmd;
import org.firstinspires.ftc.teamcode.command.transfer.ParabolasCloseCmd;
import org.firstinspires.ftc.teamcode.command.transfer.ParabolasOpenCmd;
import org.firstinspires.ftc.teamcode.command.transfer.TransferInCmd;
import org.firstinspires.ftc.teamcode.command.transfer.TransferOutCmd;
import org.firstinspires.ftc.teamcode.subsystems.PedroSubsystem;
import org.firstinspires.ftc.teamcode.util.OpModeCommand;


//MAIN CODE
@Configurable
public class KovaTeleOp extends OpModeCommand {

    public GamepadEx ines;
    public GamepadEx dani;

    public KovaTeleOp(Alliance alliance) {
        super(alliance);
    }

    public static double pollenTargetVelocity = 3200;
    public static double nectarTargetVelocity = 3400;

    @Override
    public void initialize() {

        dani = new GamepadEx(gamepad2);
        ines = new GamepadEx(gamepad1);


        shooterSubsystem.setDefaultCommand(new AndreaConstantShootCmd(shooterSubsystem));

        pedroSubsystem.setDefaultCommand(pedroSubsystem.fieldCentricCmd(gamepad1));

        Trigger shooterLLShoot = new Trigger(() -> gamepad2.right_trigger > 0.3);
        Trigger shooterShoot = new Trigger(() -> gamepad2.left_trigger > 0.3);



        dani.getGamepadButton(GamepadKeys.Button.A)
                .whileHeld(new IntakeInCmd(intakeSubsystem))
                .whileHeld(new TransferInCmd(transferSubsystem));

        dani.getGamepadButton(GamepadKeys.Button.B)
                .whileHeld(new TransferOutCmd(transferSubsystem))
                .whileHeld(new IntakeOutCmd(intakeSubsystem));

        dani.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT)
                .whileHeld(new FlorInCmd(intakeSubsystem));
        dani.getGamepadButton(GamepadKeys.Button.DPAD_LEFT)
                .whileHeld(new FlorGetOutCmd(intakeSubsystem));



        shooterShoot.whileActiveOnce(new InstantCommand(() -> new AndreaShootParabolasCmd(shooterSubsystem, transferSubsystem, intakeSubsystem, pollenTargetVelocity, nectarTargetVelocity).schedule()));

        shooterLLShoot.whileActiveOnce(new AndreaLLShootParabolasCmd(shooterSubsystem, transferSubsystem, intakeSubsystem, llSubsystem));

    }
}

