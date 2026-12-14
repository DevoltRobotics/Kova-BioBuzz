package org.firstinspires.ftc.teamcode.TeleOps;

import com.bylazar.configurables.annotations.Configurable;
import com.seattlesolvers.solverslib.command.button.Trigger;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

//import org.firstinspires.ftc.teamcode.command.intake.BallDetectedCmd;
import org.firstinspires.ftc.teamcode.command.intake.FlorGetOutCmd;
import org.firstinspires.ftc.teamcode.command.intake.FlorInCmd;
import org.firstinspires.ftc.teamcode.command.intake.IntakeInCmd;
import org.firstinspires.ftc.teamcode.command.intake.IntakeOutCmd;
import org.firstinspires.ftc.teamcode.command.shooter.FernandaChargeNectarShootCmd;
import org.firstinspires.ftc.teamcode.command.shooter.AndreaChargePollenShootCmd;
import org.firstinspires.ftc.teamcode.command.shooter.FernandaLLShootParabolasNectarCmd;
import org.firstinspires.ftc.teamcode.command.shooter.AndreaAutoShootParabolasPollenCmd;
import org.firstinspires.ftc.teamcode.command.shooter.AndreaShootParabolasCmd;
import org.firstinspires.ftc.teamcode.command.shooter.FernandaShootParabolasCmd;
import org.firstinspires.ftc.teamcode.command.transfer.TransferInCmd;
import org.firstinspires.ftc.teamcode.command.transfer.TransferOutCmd;
import org.firstinspires.ftc.teamcode.subsystems.PedroSubsystem;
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


    public static double pollenTargetVelocity = 3170;
    public static double nectarTargetVelocity = 3250;

    @Override
    public void initialize() {

        Dani = new GamepadEx(gamepad2);
        Ines = new GamepadEx(gamepad1);


       // pollenSubsystem.setDefaultCommand(new AndreaConstantShootCmd(pollenSubsystem));

        pedroSubsystem.setDefaultCommand(pedroSubsystem.fieldCentricCmd(gamepad1));

        pedroSubsystem.setPoseCmd(PedroSubsystem.lastPose);

       // intakeSubsystem.setDefaultCommand(new BallDetectedCmd(intakeSubsystem));


        Trigger shooterAutoShootNectar = new Trigger(() -> gamepad2.left_trigger > 0.3);
        Trigger shooterAutoShootPollen = new Trigger(() -> gamepad2.right_trigger > 0.3);

        Dani.getGamepadButton(GamepadKeys.Button.A)
                .whileHeld(new IntakeInCmd(intakeSubsystem))
                .whileHeld(new TransferInCmd(transferSubsystem));

        Dani.getGamepadButton(GamepadKeys.Button.B)
                .whileHeld(new TransferOutCmd(transferSubsystem))
                .whileHeld(new IntakeOutCmd(intakeSubsystem));

        Dani.getGamepadButton(GamepadKeys.Button.DPAD_UP)
                .whileHeld(new AndreaShootParabolasCmd(pollenSubsystem, transferSubsystem, intakeSubsystem, pollenTargetVelocity))
                .whileHeld(new FernandaShootParabolasCmd(nectarSubsystem, transferSubsystem, intakeSubsystem, nectarTargetVelocity));

        Dani.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER)
                .whileHeld(new AndreaChargePollenShootCmd(pollenSubsystem, transferSubsystem, nectarTargetVelocity));

        Dani.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER)
                .whileHeld(new FernandaChargeNectarShootCmd(nectarSubsystem, transferSubsystem, nectarTargetVelocity));


        Ines.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT)
                .whileHeld(new FlorInCmd(intakeSubsystem));

        Ines.getGamepadButton(GamepadKeys.Button.DPAD_LEFT)
                .whileHeld(new FlorGetOutCmd(intakeSubsystem));

        Ines.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER)
                .whileHeld(new TransferInCmd(transferSubsystem));

        Ines.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER)
                .whileHeld(new TransferOutCmd(transferSubsystem));


        shooterAutoShootNectar.whileActiveOnce(new FernandaLLShootParabolasNectarCmd(nectarSubsystem, pedroSubsystem, transferSubsystem, intakeSubsystem, llSubsystem));
        shooterAutoShootPollen.whileActiveOnce(new AndreaAutoShootParabolasPollenCmd(pollenSubsystem, pedroSubsystem, transferSubsystem, intakeSubsystem, llSubsystem));

    }
}

