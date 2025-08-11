package org.firstinspires.ftc.teamcode.drive.opmode;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.acmerobotics.roadrunner.geometry.Pose2d;
import com.acmerobotics.roadrunner.trajectory.Trajectory;
import com.qualcomm.robotcore.hardware.DcMotor;
import org.firstinspires.ftc.teamcode.drive.SampleMecanumDrive;

public class ECDM
{
    public void GirarIzq(float degrees, DcMotor motor)
    {

    }
    public void PowerMotor(float speed, int ticks, DcMotor motor, boolean opmodeactive)
    {
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        //Modo encoder
        motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        //Reset encoder
        motor.setTargetPosition(ticks);
        //Mover x ticks
        motor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        //Definir modo "ir a posicion"
        motor.setPower(speed); //Accion
        while(motor.isBusy() && opmodeactive) {
            telemetry.addData("", motor.getCurrentPosition());
            telemetry.update();
        }
    }
    public void MoverEnfrente (float cm, SampleMecanumDrive drive, Pose2d pose)
    {
        Trajectory ecdm = drive.trajectoryBuilder(pose).forward(cm).build();
        drive.followTrajectory(ecdm);
    }
    public void MoverIzq(float cm, SampleMecanumDrive drive, Pose2d pose)
    {
        Trajectory ecdm = drive.trajectoryBuilder(pose).strafeLeft(cm).build();
        drive.followTrajectory(ecdm);
    }
    public void MoverDer(float cm, SampleMecanumDrive drive, Pose2d pose)
    {
        Trajectory ecdm = drive.trajectoryBuilder(pose).strafeRight(cm).build();
        drive.followTrajectory(ecdm);
    }
    public void Rotar(float degrees, SampleMecanumDrive drive)
    {
        drive.turn(Math.toRadians(degrees));
    }
}
