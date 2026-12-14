package org.firstinspires.ftc.teamcode.subsystems;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.PanelsTelemetry;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDFController;
//NECTAR
@Configurable
public class FernandaSubsystem extends SubsystemBase {

    DcMotorEx shooterNectarMotor;

    private final LLSubsystem llSb;

/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
    public static double nectarkV = 0.00024;

    public static PIDFCoefficients nectarCoefficients = new PIDFCoefficients(0.008, 0,0, 0);

    private PIDFController nectarPIDFController = new PIDFController(nectarCoefficients);

    private double nectarTargetVelocity;
/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */

    public FernandaSubsystem(HardwareMap hMap, LLSubsystem llSb) {
        shooterNectarMotor = hMap.get(DcMotorEx.class, "shooter1");

        shooterNectarMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        shooterNectarMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        shooterNectarMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        this.llSb = llSb;
    }

    @Override
    public void periodic() {
/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
        nectarPIDFController.setCoefficients(nectarCoefficients);
        nectarPIDFController.setSetPoint(nectarTargetVelocity);

        double nectarOutput = nectarPIDFController.calculate(getNectarCurrentVelocity()) + (nectarkV * nectarTargetVelocity);

        double nectarReference = nectarkV * nectarTargetVelocity;

        if(nectarTargetVelocity == 0) {
            shooterNectarMotor.setPower(0);
        } else {
            shooterNectarMotor.setPower(nectarOutput);
        }

/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
                                                            /*TELEMETRY*\
/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
        PanelsTelemetry.INSTANCE.getTelemetry().addData("Nectar/Error", getNectarError());

        PanelsTelemetry.INSTANCE.getTelemetry().addData("Nectar/TargetVelocity", nectarTargetVelocity);

        PanelsTelemetry.INSTANCE.getTelemetry().addData("Nectar/CurrentVelocity", getNectarCurrentVelocity());

        PanelsTelemetry.INSTANCE.getTelemetry().addData("shooterNectarPowerPID", shooterNectarMotor.getPower());

        PanelsTelemetry.INSTANCE.getTelemetry().addData("shooterNectarPower", nectarReference);
/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
    }
/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
    public void constantVelcocity() {
        nectarTargetVelocity = 1600;
    }

    public void setNectarTargetVelocity(double nectarTargetVelocity) {
        this.nectarTargetVelocity = nectarTargetVelocity;
    }

    public double getNectarCurrentVelocity() {
        return (shooterNectarMotor.getVelocity() / 28d) * 60;
    }

    public double getNectarError() {
        return nectarTargetVelocity - getNectarCurrentVelocity();
    }

    public void santiagoAmaAMechrams() {
        nectarTargetVelocity = 0;
    }
/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */

}