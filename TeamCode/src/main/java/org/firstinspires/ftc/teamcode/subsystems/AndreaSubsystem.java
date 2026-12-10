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

@Configurable
public class AndreaSubsystem extends SubsystemBase {

    DcMotorEx shooterNectarMotor;
    DcMotorEx shooterPollenMotor;
    private final LLSubsystem llSb;



/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
    double errorPIDNectar;
    double errorPIDPollen;

    public static double nectarkV = 0.00038;
    public static double pollenkV = 0.00029;
    public static PIDFCoefficients pollenCoefficients = new PIDFCoefficients(0.0015, 0, 0, 0);
    public static PIDFCoefficients nectarCoefficients = new PIDFCoefficients(0.003, 0,0, 0);

    private PIDFController pollenPIDFController = new PIDFController(pollenCoefficients);
    private PIDFController nectarPIDFController = new PIDFController(nectarCoefficients);

    private double nectarTargetVelocity;
    private double pollenTargetVelocity;
/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */

    public AndreaSubsystem(HardwareMap hMap, LLSubsystem llSb) {
        shooterNectarMotor = hMap.get(DcMotorEx.class, "shooter1");
        shooterPollenMotor = hMap.get(DcMotorEx.class, "shooter2");

        shooterPollenMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        shooterNectarMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        shooterNectarMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        shooterNectarMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        shooterPollenMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        this.llSb = llSb;
    }

    @Override
    public void periodic() {
/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
        nectarPIDFController.setCoefficients(nectarCoefficients);
        nectarPIDFController.setSetPoint(nectarTargetVelocity);

        pollenPIDFController.setCoefficients(pollenCoefficients);
        pollenPIDFController.setSetPoint(pollenTargetVelocity);


        errorPIDNectar = getNectarCurrentVelocity() - nectarTargetVelocity;

        errorPIDPollen = getPollenCurrentVelocity() - pollenTargetVelocity;

        double pollenOutput = pollenPIDFController.calculate(getPollenCurrentVelocity()) + (pollenkV * pollenTargetVelocity);
        double nectarOutput = nectarPIDFController.calculate(getNectarCurrentVelocity()) + (nectarkV * nectarTargetVelocity);

        double pollenReference = pollenkV * pollenTargetVelocity;
        double nectarReference = nectarkV * nectarTargetVelocity;

        if(pollenTargetVelocity == 0) {
            shooterPollenMotor.setPower(0);
        } else {
            shooterPollenMotor.setPower(pollenOutput);
        }

        if(nectarTargetVelocity == 0) {
            shooterNectarMotor.setPower(0);
        } else {
            shooterNectarMotor.setPower(nectarOutput);
        }

/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
                                                            /*TELEMETRY*\
/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
        PanelsTelemetry.INSTANCE.getTelemetry().addData("errorNectar", errorPIDNectar);
        PanelsTelemetry.INSTANCE.getTelemetry().addData("errorPollen", errorPIDPollen);

        PanelsTelemetry.INSTANCE.getTelemetry().addData("Nectar/TargetVelocity", nectarTargetVelocity);
        PanelsTelemetry.INSTANCE.getTelemetry().addData("Pollen/TargetVelocity", pollenTargetVelocity);

        PanelsTelemetry.INSTANCE.getTelemetry().addData("Nectar/CurrentVelocity", getNectarCurrentVelocity());
        PanelsTelemetry.INSTANCE.getTelemetry().addData("Pollen/CurrentVelocity", getPollenCurrentVelocity());

        PanelsTelemetry.INSTANCE.getTelemetry().addData("shooterPollenPowerPID", shooterPollenMotor.getPower());
        PanelsTelemetry.INSTANCE.getTelemetry().addData("shooterNectarPowerPID", shooterNectarMotor.getPower());

        PanelsTelemetry.INSTANCE.getTelemetry().addData("shooterPollenPower", pollenReference);
        PanelsTelemetry.INSTANCE.getTelemetry().addData("shooterNectarPower", nectarReference);
/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
    }
/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
    public void constantVelcocity() {
        nectarTargetVelocity = 1600;
        pollenTargetVelocity = 1600;
    }

    public void setNectarTargetVelocity(double nectarTargetVelocity) {
        this.nectarTargetVelocity = nectarTargetVelocity;
    }

    public void setPollenTargetVelocity(double pollenTargetVelocity) {
        this.pollenTargetVelocity = pollenTargetVelocity;
    }

    public double getNectarCurrentVelocity() {
        return (shooterNectarMotor.getVelocity() / 28d) * 60;
    }

    public double getPollenCurrentVelocity() {
        return (shooterPollenMotor.getVelocity() / 28d) * 60;
    }

    public double getPollenError() {
        return errorPIDPollen;
    }


    public double getNectarError() {
        return errorPIDNectar;
    }

    public void shootersStop() {
        nectarTargetVelocity = 0;
        pollenTargetVelocity = 0;
    }
/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */

}