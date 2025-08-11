package com.example.meepmeeptesting;

import com.acmerobotics.roadrunner.geometry.Pose2d;
import com.acmerobotics.roadrunner.geometry.Vector2d;

import org.rowlandhall.meepmeep.MeepMeep;
import org.rowlandhall.meepmeep.roadrunner.DefaultBotBuilder;
import org.rowlandhall.meepmeep.roadrunner.entity.RoadRunnerBotEntity;
import org.rowlandhall.meepmeep.roadrunner.trajectorysequence.TrajectorySequence;

public class MeepMeepTesting {
    public static void main(String[] args) {

        MeepMeep meepMeep = new MeepMeep(600);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                //Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
                .setConstraints(60, 60, 4, 4, 13)

                .followTrajectorySequence(drive -> drive.trajectorySequenceBuilder(new Pose2d(-38,-62,Math.toRadians(90)))

                        .lineToLinearHeading(new Pose2d(-58,-58,Math.toRadians(225)))
                        .lineToLinearHeading(new Pose2d(-48,-40,Math.toRadians(90)))
                        .lineToLinearHeading(new Pose2d(-58,-58,Math.toRadians(225)))
                        .lineToLinearHeading(new Pose2d(-59,-40,Math.toRadians(90)))
                        .lineToLinearHeading(new Pose2d(-58,-58,Math.toRadians(225)))
                        .setReversed(true)
                        .splineToLinearHeading(new Pose2d(-40,0,Math.toRadians(0)),Math.toRadians(90))
                        .forward(15)

                /* .followTrajectorySequence(drive -> drive.trajectorySequenceBuilder(new Pose2d(12, -72, Math.toRadians(90)))

                        .forward(35)
                        .waitSeconds(3)
                        .back(10)
                        .splineToSplineHeading(new Pose2d(30,-48,Math.toRadians(-90)),Math.toRadians(0))
                        .splineToConstantHeading(new Vector2d(40,-10),Math.toRadians(0))
                        .splineToConstantHeading(new Vector2d(43,-65),Math.toRadians(90))
                        .back(20)
                        .forward(28)
                        .waitSeconds(1)
                        .lineToSplineHeading(new Pose2d(20, -60, Math.toRadians(90)))
                        .splineToConstantHeading(new Vector2d(0, -32),Math.toRadians(90))
                        .waitSeconds(2)
                        .back(10).setReversed(true)
                        .splineToLinearHeading(new Pose2d(40,-48,Math.toRadians(-90)),Math.toRadians(180))
                        .forward(10)
                        .lineToSplineHeading(new Pose2d(20, -60, Math.toRadians(90)))
                        .splineToConstantHeading(new Vector2d(-0, -31),Math.toRadians(90))
                        .waitSeconds(2)

                 */
                        .build());




        meepMeep.setBackground(MeepMeep.Background.FIELD_INTOTHEDEEP_OFFICIAL)
                .setDarkMode(true)
                .setBackgroundAlpha(0.95f)
                .addEntity(myBot)
                .start();
    }
}