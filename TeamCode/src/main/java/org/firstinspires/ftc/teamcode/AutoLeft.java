package org.firstinspires.ftc.teamcode;

import com.acmerobotics.roadrunner.geometry.Pose2d;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.drive.SampleMecanumDrive;
import org.firstinspires.ftc.teamcode.trajectorysequence.TrajectorySequence;

@Autonomous(name = "Izquierda con specimen")

public class AutoLeft extends LinearOpMode {
    DcMotor Elevador;
    DcMotor Retractor;
    Servo BrazoExt;
    Servo Garra;
    Servo Eje;
    @Override
    public void runOpMode() throws InterruptedException{
        SampleMecanumDrive drive = new SampleMecanumDrive(hardwareMap);

        Pose2d startPose = new Pose2d(12, -72, Math.toRadians(-90));
        ElapsedTime timer = new ElapsedTime();

        drive.setPoseEstimate(startPose);


        //
        Elevador = hardwareMap.get(DcMotor.class, "E");
        Elevador.setDirection(DcMotorSimple.Direction.REVERSE);
        Elevador.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        Retractor = hardwareMap.get(DcMotor.class, "R");
        Retractor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        //
        BrazoExt = hardwareMap.get(Servo.class,"B");
        BrazoExt.setPosition(1);//Brazo arriba
        Garra = hardwareMap.get(Servo.class,"G");
        Garra.setPosition(0); //cerrar garra
        Eje = hardwareMap.get(Servo.class, "EG");
        Eje.setPosition(.55);
        //
        boolean colgarEspecimen = true;
        if(gamepad1.a) {
            colgarEspecimen = false;
        }
        TrajectorySequence right ;
        right = drive.trajectorySequenceBuilder(startPose)
                .forward(35)
                .build();
        //
        TrajectorySequence disp1;
        disp1 = drive.trajectorySequenceBuilder(right.end())
                .back(3)
                .strafeLeft(31)
                .build();
        if(colgarEspecimen = false) {
            right = drive.trajectorySequenceBuilder(startPose)
                    .lineToLinearHeading(disp1.end())
                    .build();
            telemetry.addLine("SINESPECIMEN");
        }
        int vampiritochupamilton = 15;
        int sida = 47;
        TrajectorySequence disp2 = drive.trajectorySequenceBuilder(disp1.end())
                .turn(Math.toRadians(180))
                .back(28)
                .strafeRight(vampiritochupamilton - 5)
                .forward(sida+8)
                .back(sida+8)
                .strafeRight(vampiritochupamilton - 5)
                .forward(sida+3)
                .back(sida+3)
                .strafeRight(vampiritochupamilton - 4.5)
                .forward(sida+3)
                .build();
        TrajectorySequence poseacomodaestacionar = drive.trajectorySequenceBuilder(disp2.end())
                .back(50)
                .strafeLeft(30)
                .turn(Math.toRadians(90))
                .build();
        TrajectorySequence disp3 = drive.trajectorySequenceBuilder(disp2.end())
                .lineToLinearHeading(poseacomodaestacionar.end())
                .forward(10)
                .build();
        telemetry.update();
        waitForStart();//loop start
        while(!isStopRequested() && opModeIsActive()) {
            sleep(5000);
            powerElevador(1300,1);
            drive.followTrajectorySequence(right);
            powerElevador(1250,1);
            Garra.setPosition(0.8);
            sleep(1000);
            Garra.setPosition(1);
            powerElevador(-2550,1);
            drive.followTrajectorySequence(disp1);
            sleep(200);
            Garra.setPosition(1);
            drive.followTrajectorySequence(disp2);
            powerElevador(1000,1);
            drive.followTrajectorySequence(disp3);
            break;
        }
    }
    private void powerElevador(int ticks, double speed) {
        //
        Elevador.setTargetPosition(Elevador.getCurrentPosition() + ticks);
        //Retractor.setTargetPosition(Retractor.getCurrentPosition() + ticks);
        //
        Elevador.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        //Retractor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        //
        Elevador.setPower(speed);
        //Retractor.setPower(speed);
        ElapsedTime limite = new ElapsedTime();
        int lastPos = Elevador.getCurrentPosition();
        while(Elevador.isBusy() &&opModeIsActive()) {
            telemetry.addData("Elevador: ", Elevador.getCurrentPosition());
            //telemetry.addData("Retractor: ", Retractor.getCurrentPosition());

            telemetry.update();
            if(lastPos != Elevador.getCurrentPosition()) {
                limite.reset();
                limite.startTime();
            }
            if(limite.seconds() > 2) break;
            lastPos = Elevador.getCurrentPosition();
            idle();
        }

    }

}

