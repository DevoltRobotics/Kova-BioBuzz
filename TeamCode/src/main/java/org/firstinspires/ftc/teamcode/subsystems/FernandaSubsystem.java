package org.firstinspires.ftc.teamcode.subsystems;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.PanelsTelemetry;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDFController;
//NECTAR
@Configurable
public class FernandaSubsystem extends SubsystemBase {

    DcMotorEx shooterNectarMotor;
    VoltageSensor batteryVoltageSensor;

    private final LLSubsystem llSb;

/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
    public static double nectarkS = 0.03;
    public static double nectarkV = 0.00024;
    public static double nectarkA = 0.00015;
    public static double nectarMaxAccel = 5000.0;
    public static double nectarBangBangThreshold = 300.0;

    public static PIDFCoefficients nectarCoefficients = new PIDFCoefficients(0.008, 0,0, 0);

    private PIDFController nectarPIDFController = new PIDFController(nectarCoefficients);

    private double nectarTargetVelocity;
    private double vRef = 0;
    private final ElapsedTime loopTimer = new ElapsedTime();
/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */

    public FernandaSubsystem(HardwareMap hMap, LLSubsystem llSb) {
        shooterNectarMotor = hMap.get(DcMotorEx.class, "shooter1");

        shooterNectarMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        shooterNectarMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        shooterNectarMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        batteryVoltageSensor = hMap.voltageSensor.iterator().next();
        this.llSb = llSb;
    }

    @Override
    public void periodic() {
/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
        double dt = loopTimer.seconds();
        loopTimer.reset();
        if (dt > 0.1 || dt <= 0) {
            dt = 0.02;
        }

        double currentVel = getNectarCurrentVelocity();
        double nectarReference = 0;

        if (nectarTargetVelocity <= 0) {
            vRef = currentVel;
            shooterNectarMotor.setPower(0);
        } else {
            double aRef = 0;
            if (vRef < nectarTargetVelocity) {
                aRef = nectarMaxAccel;
                vRef = Math.min(nectarTargetVelocity, vRef + nectarMaxAccel * dt);
            } else if (vRef > nectarTargetVelocity) {
                aRef = -nectarMaxAccel;
                vRef = Math.max(nectarTargetVelocity, vRef - nectarMaxAccel * dt);
            }

            nectarReference = (nectarkS * Math.signum(vRef))
                    + (nectarkV * vRef)
                    + (nectarkA * aRef);

            nectarPIDFController.setCoefficients(nectarCoefficients);
            nectarPIDFController.setSetPoint(vRef);

            double nectarOutput = nectarPIDFController.calculate(currentVel) + nectarReference;

            double voltage = batteryVoltageSensor.getVoltage();
            double voltageComp = (voltage > 0) ? (12.0 / voltage) : 1.0;
            double power = nectarOutput * voltageComp;

            if (nectarTargetVelocity - currentVel > nectarBangBangThreshold) {
                power = 1.0;
            }

            shooterNectarMotor.setPower(Range.clip(power, 0.0, 1.0));
        }

/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
                                                            /*TELEMETRY*\
/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
        PanelsTelemetry.INSTANCE.getTelemetry().addData("Nectar/Error", getNectarError());

        PanelsTelemetry.INSTANCE.getTelemetry().addData("Nectar/TargetVelocity", nectarTargetVelocity);

        PanelsTelemetry.INSTANCE.getTelemetry().addData("Nectar/ProfileVRef", vRef);

        PanelsTelemetry.INSTANCE.getTelemetry().addData("Nectar/CurrentVelocity", currentVel);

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