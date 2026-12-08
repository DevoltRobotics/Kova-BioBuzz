package org.firstinspires.ftc.teamcode.TeleOps;

import com.bylazar.configurables.annotations.Configurable;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.button.Trigger;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.command.intake.FlorGetOutCmd;
import org.firstinspires.ftc.teamcode.command.intake.FlorInCmd;
import org.firstinspires.ftc.teamcode.command.intake.IntakeInCmd;
import org.firstinspires.ftc.teamcode.command.intake.IntakeOutCmd;
import org.firstinspires.ftc.teamcode.command.shooter.AndreaChargeShootCmd;
import org.firstinspires.ftc.teamcode.command.shooter.AndreaConstantShootCmd;
import org.firstinspires.ftc.teamcode.command.shooter.AndreaLLShootParabolasCmd;
import org.firstinspires.ftc.teamcode.command.shooter.AndreaShootCmd;
import org.firstinspires.ftc.teamcode.command.shooter.AndreaShootParabolasCmd;
import org.firstinspires.ftc.teamcode.command.transfer.TransferInCmd;
import org.firstinspires.ftc.teamcode.command.transfer.TransferOutCmd;
import org.firstinspires.ftc.teamcode.util.Alliance;
import org.firstinspires.ftc.teamcode.util.OpModeCommand;


//MAIN CODE
@Configurable
public class KovaTeleOp extends OpModeCommand {

    public GamepadEx Ines;
    public GamepadEx Dani;

    public KovaTeleOp(Alliance alliance) {
        super(alliance);
    }


    //AJUSTAR VELOCIDAD INICIAL PARA LOS DOS!!!!
    public static double pollenTargetVelocity = 3050;
    public static double nectarTargetVelocity = 3200;

    @Override
    public void initialize() {

        Dani = new GamepadEx(gamepad2);
        Ines = new GamepadEx(gamepad1);


        shooterSubsystem.setDefaultCommand(new AndreaConstantShootCmd(shooterSubsystem));

        pedroSubsystem.setDefaultCommand(pedroSubsystem.fieldCentricCmd(gamepad1));

        Trigger shooterAutoShoot = new Trigger(() -> gamepad2.right_trigger > 0.3);
        Trigger shooterCharge = new Trigger(() -> gamepad2.left_trigger > 0.3);


        Dani.getGamepadButton(GamepadKeys.Button.A)
                .whileHeld(new IntakeInCmd(intakeSubsystem))
                .whileHeld(new TransferInCmd(transferSubsystem));

        Dani.getGamepadButton(GamepadKeys.Button.B)
                .whileHeld(new TransferOutCmd(transferSubsystem))
                .whileHeld(new IntakeOutCmd(intakeSubsystem));

        Dani.getGamepadButton(GamepadKeys.Button.DPAD_UP)
                .whileHeld(new AndreaShootParabolasCmd(shooterSubsystem, transferSubsystem, intakeSubsystem, pollenTargetVelocity, nectarTargetVelocity));

        Ines.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT)
                .whileHeld(new FlorInCmd(intakeSubsystem));

        Ines.getGamepadButton(GamepadKeys.Button.DPAD_LEFT)
                .whileHeld(new FlorGetOutCmd(intakeSubsystem));

        Ines.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER)
                .whileHeld(new TransferInCmd(transferSubsystem));

        Ines.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER)
                .whileHeld(new TransferOutCmd(transferSubsystem));



        shooterCharge.whileActiveOnce((new AndreaChargeShootCmd(shooterSubsystem, transferSubsystem, pollenTargetVelocity, nectarTargetVelocity)));

        shooterAutoShoot.whileActiveOnce(new AndreaLLShootParabolasCmd(shooterSubsystem, pedroSubsystem, transferSubsystem, intakeSubsystem, llSubsystem));

    }
}

