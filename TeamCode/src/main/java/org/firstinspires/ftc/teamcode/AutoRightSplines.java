package org.firstinspires.ftc.teamcode;

import androidx.annotation.NonNull;

import com.acmerobotics.roadrunner.geometry.Pose2d;
import com.acmerobotics.roadrunner.geometry.Vector2d;
import com.acmerobotics.roadrunner.trajectory.Trajectory;
import com.acmerobotics.roadrunner.trajectory.constraints.TrajectoryAccelerationConstraint;
import com.acmerobotics.roadrunner.trajectory.constraints.TrajectoryVelocityConstraint;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.drive.DriveConstants;
import org.firstinspires.ftc.teamcode.drive.SampleMecanumDrive;
import org.firstinspires.ftc.teamcode.trajectorysequence.TrajectorySequence;

@Autonomous(name = "AutoRightSplined")
public class AutoRightSplines extends LinearOpMode {
    DcMotor Elevador;
    Servo BrazoExt;
    Servo Garra;
    Servo Eje;
    Servo GarraDos;
    @Override
    public void runOpMode() throws InterruptedException{
        SampleMecanumDrive drive = new SampleMecanumDrive(hardwareMap);

        Pose2d startPose = new Pose2d(12, -72, Math.toRadians(90));

        drive.setPoseEstimate(startPose);


        //
        Elevador = hardwareMap.get(DcMotor.class, "E");
        Elevador.setDirection(DcMotorSimple.Direction.REVERSE);
        Elevador.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        Elevador.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        Elevador.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        //
        BrazoExt = hardwareMap.get(Servo.class,"B");
        BrazoExt.setPosition(1);//Brazo arriba
        Garra = hardwareMap.get(Servo.class,"G");
        Garra.setPosition(0); //cerrar garra
        Eje = hardwareMap.get(Servo.class, "EG");
        Eje.setPosition(.55);
        GarraDos = hardwareMap.get(Servo.class, "GD");
        //
        Trajectory right = drive.trajectoryBuilder(startPose)
                .forward(35)
                .build();
        TrajectorySequence regresaDePrimerSpecimenEmpujaSegundo = drive.trajectorySequenceBuilder(right.end())
                .back(10)
                .setAccelConstraint(SampleMecanumDrive.getAccelerationConstraint(30))
                .splineToSplineHeading(new Pose2d(30,-48,Math.toRadians(-90)),Math.toRadians(0))
                .splineToConstantHeading(new Vector2d(38,-10),Math.toRadians(0))
                .splineToConstantHeading(new Vector2d(43,-60),Math.toRadians(90))
                .back(20)
                .forward(28)
                .build();
        TrajectorySequence cuelgaSegundo = drive.trajectorySequenceBuilder(regresaDePrimerSpecimenEmpujaSegundo.end())
                .lineToSplineHeading(new Pose2d(20, -60, Math.toRadians(90)))
                .splineToConstantHeading(new Vector2d(0  , -32), Math.toRadians(90))
                .build();
        TrajectorySequence vePorTercero = drive.trajectorySequenceBuilder(cuelgaSegundo.end())
                .back(10)
                .setReversed(true)
                .splineToLinearHeading(new Pose2d(40,-48, Math.toRadians(-90)), Math.toRadians(180))
                .forward(14)
                .build();
        TrajectorySequence cuelgaTercero = drive.trajectorySequenceBuilder(vePorTercero.end())
                .lineToSplineHeading(new Pose2d(20, -60, Math.toRadians(90)))
                .splineToConstantHeading(new Vector2d(-0, -32),Math.toRadians(0))
                .build();

        GarraAbiertaDos(true);
        waitForStart();//loop start
        while(!isStopRequested() && opModeIsActive()) {
            powerElevador(1500,1);
            drive.followTrajectory(right);
            powerElevador(1330,1);
            sleep(300);
            Garra.setPosition(1);
            sleep(500);
            powerElevador(-2850,1);
            GarraAbiertaDos(true);
            drive.followTrajectorySequence(regresaDePrimerSpecimenEmpujaSegundo);
            GarraAbiertaDos(false);
            sleep(300);
            powerElevador(2500,1);
            sleep(500);
            drive.followTrajectorySequence(cuelgaSegundo);
            powerElevador(-2500,1);
            sleep(700);
            GarraAbiertaDos(true);
            sleep(300);
            drive.followTrajectorySequence(vePorTercero);
            sleep(300);
            GarraAbiertaDos(false);
            powerElevador(2750,1);
            sleep(300);
            drive.followTrajectorySequence(cuelgaTercero);
            powerElevador(-2750,1);
            sleep(5000);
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
            if(Elevador.getCurrentPosition() == lastPos && lock.milliseconds() >=500) {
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
    private void GarraAbiertaDos(boolean sida) {
        if (sida) {
            GarraDos.setPosition(.6);
        }else {
            GarraDos.setPosition(0);
        }
    }
    private void GarraAbierta(boolean sida)
    {
        if (sida) {
            Garra.setPosition(1);
        }else {
            Garra.setPosition(0);
        }
    }
}

