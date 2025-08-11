package org.firstinspires.ftc.teamcode;

import com.acmerobotics.roadrunner.geometry.Pose2d;
import com.acmerobotics.roadrunner.trajectory.Trajectory;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.internal.camera.delegating.DelegatingCaptureSequence;
import org.firstinspires.ftc.teamcode.drive.SampleMecanumDrive;
import org.firstinspires.ftc.teamcode.trajectorysequence.TrajectorySequence;

@Autonomous(name = "ChugJug Izquierda")
public class AutoLeftChetado extends LinearOpMode {
    DcMotor Elevador;
    DcMotor Retractor;
    Servo BrazoExt;
    Servo Garra;
    Servo Eje;
    @Override
    public void runOpMode() throws InterruptedException{
        SampleMecanumDrive drive = new SampleMecanumDrive(hardwareMap);

        Pose2d startPose = new Pose2d(-36,-62,Math.toRadians(90));
        ElapsedTime timer = new ElapsedTime();

        drive.setPoseEstimate(startPose);


        //
        Elevador = hardwareMap.get(DcMotor.class, "E");
        Elevador.setDirection(DcMotorSimple.Direction.REVERSE);
        Elevador.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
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
        Trajectory dejaPreload = drive.trajectoryBuilder(startPose)
                .lineToLinearHeading(new Pose2d(-58,-58,Math.toRadians(225)))
                .build();
        Trajectory irAPrimerSample = drive.trajectoryBuilder(dejaPreload.end())
                .lineToLinearHeading(new Pose2d(-49,-42,Math.toRadians(90)))
                .build();
        Trajectory dejarPrimerSample = drive.trajectoryBuilder(irAPrimerSample.end())
                .lineToLinearHeading(new Pose2d(-61,-62,Math.toRadians(225)))
                        .build();
        Trajectory irASegundoSample = drive.trajectoryBuilder(dejarPrimerSample.end())
                .lineToLinearHeading(new Pose2d(-56,-38,Math.toRadians(90)))
                        .build();
        Trajectory dejarSegundoSample = drive.trajectoryBuilder(irASegundoSample.end())
                .lineToLinearHeading(new Pose2d(-59.5,-59.5,Math.toRadians(225)))
                        .build();
        TrajectorySequence estacionar = drive.trajectorySequenceBuilder(dejarSegundoSample.end())
                .splineToLinearHeading(new Pose2d(-40,0,Math.toRadians(0)),Math.toRadians(90))
                .forward(15)
                        .build();
        waitForStart();//loop start
        while(!isStopRequested() && opModeIsActive()) {
            Eje.setPosition(0.1);
            powerElevador(3350,1);
            drive.followTrajectory(dejaPreload);
            Garra.setPosition(1);
            Eje.setPosition(.55);
            sleep(1000);
            powerElevador(-3200,1);
            drive.followTrajectory(irAPrimerSample);
            sleep(700);
            Eje.setPosition(.55);
            BrazoExt.setPosition(.5);
            sleep(500);
            Garra.setPosition(0);
            sleep(700);
            BrazoExt.setPosition(1);
            Eje.setPosition(.1);
            powerElevador(3350,1 );
            sleep(3100);
            drive.followTrajectory(dejarPrimerSample);
            Eje.setPosition(.5);
            sleep(700);
            Garra.setPosition(1);
            sleep(700);
            powerElevador(-3300,1);
            drive.followTrajectory(irASegundoSample);
            BrazoExt.setPosition(.5);
            sleep(500);
            Garra.setPosition(0);
            sleep(700);
            BrazoExt.setPosition(1);
            powerElevador(3300,1);
            Eje.setPosition(.1);
            sleep(3000);
            drive.followTrajectory(dejarSegundoSample);
            Eje.setPosition(.5);
            Garra.setPosition(1);
            sleep(500);
            powerElevador(-2000,1);
            drive.followTrajectorySequence(estacionar);
            BrazoExt.setPosition(.6);
            sleep(500);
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

        Elevador.setPower(speed);
        ElapsedTime lock = new ElapsedTime();
        int lastPos = 0;
        while(Elevador.isBusy() &&opModeIsActive()) {
            telemetry.addData("Elevador: ", Elevador.getCurrentPosition());
            //telemetry.addData("Retractor: ", Retractor.getCurrentPosition());
            if(Elevador.getCurrentPosition() == lastPos && lock.seconds() >=1) {
                break;
            } else if(Elevador.getCurrentPosition() != lastPos) {
                lock.reset();
                lock.startTime();
            }

            lastPos = Elevador.getCurrentPosition();
            telemetry.update();
            idle();
        }

    }

}

