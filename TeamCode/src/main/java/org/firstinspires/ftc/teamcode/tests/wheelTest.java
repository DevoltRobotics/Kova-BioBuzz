package org.firstinspires.ftc.teamcode.tests;

import com.bylazar.telemetry.PanelsTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;

@TeleOp
public class wheelTest extends OpMode {

    DcMotorEx frontLeft;
    DcMotorEx frontRight;
    DcMotorEx backLeft;
    DcMotorEx backRight;

    DcMotorEx intake;
    DcMotorEx transfer;

    DcMotorEx shooter1;
    DcMotorEx shooter2;


    @Override
    public void init() {
        frontLeft = hardwareMap.get(DcMotorEx.class, "fl");
        frontRight = hardwareMap.get(DcMotorEx.class, "fr");
        backLeft = hardwareMap.get(DcMotorEx.class, "bl");
        backRight = hardwareMap.get(DcMotorEx.class, "br");

        intake = hardwareMap.get(DcMotorEx.class, "intake");
        transfer = hardwareMap.get(DcMotorEx.class, "transfer");

        shooter1 = hardwareMap.get(DcMotorEx.class, "shooter1");
        shooter2 = hardwareMap.get(DcMotorEx.class, "shooter2");


    }

    @Override
    public void loop() {

        if(gamepad1.a) {
            intake.setPower(1);
        }else {
            intake.setPower(0);
        }
        if(gamepad1.b) {
            transfer.setPower(1);
        }else {
            transfer.setPower(0);
        }
        if(gamepad1.x) {
            shooter1.setPower(1);
        }else {
            shooter1.setPower(0);
        }
        if(gamepad1.y) {
            shooter2.setPower(1);
        }else {
            shooter2.setPower(0);
        }

        if(gamepad2.a) {
            frontRight.setPower(1);
        }else {
            frontRight.setPower(0);
        }
        if(gamepad2.b) {
            backRight.setPower(1);
        }else {
            backRight.setPower(0);
        }
        if(gamepad2.x) {
            frontLeft.setPower(1);
        }else {
            frontLeft.setPower(0);
        }
        if(gamepad2.y) {
            backLeft.setPower(1);
        }else {
            backLeft.setPower(0);
        }


        PanelsTelemetry.INSTANCE.getTelemetry().addData("current intake", intake.getCurrent(CurrentUnit.AMPS));
        PanelsTelemetry.INSTANCE.getTelemetry().addData("current transfer", transfer.getCurrent(CurrentUnit.AMPS));
        PanelsTelemetry.INSTANCE.getTelemetry().addData("current shooter1", shooter1.getCurrent(CurrentUnit.AMPS));
        PanelsTelemetry.INSTANCE.getTelemetry().addData("current shooter2", shooter2.getCurrent(CurrentUnit.AMPS));


        PanelsTelemetry.INSTANCE.getTelemetry().addData("current frontLeft", frontLeft.getCurrent(CurrentUnit.AMPS));
        PanelsTelemetry.INSTANCE.getTelemetry().addData("current frontRight", frontRight.getCurrent(CurrentUnit.AMPS));
        PanelsTelemetry.INSTANCE.getTelemetry().addData("current backLeft", backLeft.getCurrent(CurrentUnit.AMPS));
        PanelsTelemetry.INSTANCE.getTelemetry().addData("current backRight", backRight.getCurrent(CurrentUnit.AMPS));

        PanelsTelemetry.INSTANCE.getTelemetry().update();


    }
}
