package org.firstinspires.ftc.teamcode.subsystems;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.PanelsTelemetry;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDFController;
//POLLEN
@Configurable
public class AndreaSubsystem extends SubsystemBase {

    DcMotorEx shooterPollenMotor;
    VoltageSensor batteryVoltageSensor;

    private final LLSubsystem llSb;



/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */

    public static double pollenkS = 0.03;
    public static double pollenkV = 0.00025;
    public static double pollenkA = 0.00015;
    public static double pollenMaxAccel = 5000.0;
    public static double pollenBangBangThreshold = 300.0;

    public static PIDFCoefficients pollenCoefficients = new PIDFCoefficients(0.0012, 0, 0, 0);

    private PIDFController pollenPIDFController = new PIDFController(pollenCoefficients);

    private double pollenTargetVelocity;
    private double vRef = 0;
    private final ElapsedTime loopTimer = new ElapsedTime();

/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */

    public AndreaSubsystem(HardwareMap hMap, LLSubsystem llSb) {
        shooterPollenMotor = hMap.get(DcMotorEx.class, "shooter2");

        shooterPollenMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);


        shooterPollenMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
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

        double currentVel = getPollenCurrentVelocity();
        double pollenReference = 0;

        if (pollenTargetVelocity <= 0) {
            vRef = currentVel;
            shooterPollenMotor.setPower(0);
        } else {
            double aRef = 0;
            if (vRef < pollenTargetVelocity) {
                aRef = pollenMaxAccel;
                vRef = Math.min(pollenTargetVelocity, vRef + pollenMaxAccel * dt);
            } else if (vRef > pollenTargetVelocity) {
                aRef = -pollenMaxAccel;
                vRef = Math.max(pollenTargetVelocity, vRef - pollenMaxAccel * dt);
            }

            pollenReference = (pollenkS * Math.signum(vRef))
                    + (pollenkV * vRef)
                    + (pollenkA * aRef);

            pollenPIDFController.setCoefficients(pollenCoefficients);
            pollenPIDFController.setSetPoint(vRef);

            double pollenOutput = pollenPIDFController.calculate(currentVel) + pollenReference;

            double voltage = batteryVoltageSensor.getVoltage();
            double voltageComp = (voltage > 0) ? (12.0 / voltage) : 1.0;
            double power = pollenOutput * voltageComp;

            if (pollenTargetVelocity - currentVel > pollenBangBangThreshold) {
                power = 1.0;
            }

            shooterPollenMotor.setPower(Range.clip(power, 0.0, 1.0));
        }


/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
                                                            /*TELEMETRY*\
/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
        PanelsTelemetry.INSTANCE.getTelemetry().addData("Pollen/Error", getPollenError());

        PanelsTelemetry.INSTANCE.getTelemetry().addData("Pollen/TargetVelocity", pollenTargetVelocity);

        PanelsTelemetry.INSTANCE.getTelemetry().addData("Pollen/ProfileVRef", vRef);

        PanelsTelemetry.INSTANCE.getTelemetry().addData("Pollen/CurrentVelocity", currentVel);

        PanelsTelemetry.INSTANCE.getTelemetry().addData("shooterPollenPowerPID", shooterPollenMotor.getPower());

        PanelsTelemetry.INSTANCE.getTelemetry().addData("shooterPollenPower", pollenReference);
/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
    }
/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
    public void constantVelcocity() {
        pollenTargetVelocity = 1600;
    }

    public void setPollenTargetVelocity(double pollenTargetVelocity) {
        this.pollenTargetVelocity = pollenTargetVelocity;
    }

    public double getPollenCurrentVelocity() {
        return (shooterPollenMotor.getVelocity() / 28d) * 60;
    }

    public double getPollenError() {
        return pollenTargetVelocity - getPollenCurrentVelocity();
    }


    public void santiagoAmaAMechrams() {
        pollenTargetVelocity = 0;
    }
/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */

}