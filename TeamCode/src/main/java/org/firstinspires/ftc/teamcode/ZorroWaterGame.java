package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;

@TeleOp(name="ProgramaFollaNoobs", group = "Into The Deep")
public class ZorroWaterGame extends OpMode {
    DcMotor EnfrenteIzq;
    DcMotor EnfrenteDer;
    DcMotor AtrasIzq;
    DcMotor AtrasDer;
    //
    DcMotor Elevador;
    DcMotor CarreteB;
    DcMotor ElevadorColgador;
    //
    Servo BrazoExt;
    Servo Garra;
    Servo Eje;
    Servo GarraDos;
    Servo Gancho;
    //
    double rightSidePower;
    double leftSidePower;
    double regulator = .7; //Regula la velocidad total del output del motor 1 = 100% y 0 = 0%
    double gilbertoSpeed = 0.5; //UPDATE 23-FEB-2025 YA NO HACEMOS EL SLOPE DE GILBERTO PORQUE ES UNA MIERDOTA QUE HACE QUE NO SIRVA EL STRAFE
    boolean usingGilbertoSpeed = false;
    boolean cambiadoGarra = false;
    boolean cambiadoGarraDos = false;
    boolean cambiadoEjeGarraDer = false;
    boolean cambiadoEjeGarraIzq = false;
    boolean modoColgar = false;
    boolean lockCOlgar = false;
//

    public void init() {
        EnfrenteIzq = hardwareMap.get(DcMotor.class, "EI");
        EnfrenteDer = hardwareMap.get(DcMotor.class, "ED");
        AtrasIzq = hardwareMap.get(DcMotor.class, "AI");
        AtrasDer = hardwareMap.get(DcMotor.class, "AD");
        //
        CarreteB = hardwareMap.get(DcMotor.class, "CB");
        ElevadorColgador = hardwareMap.get(DcMotor.class, "EC");
        //

        EnfrenteDer.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        EnfrenteIzq.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        AtrasDer.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        AtrasIzq.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        AtrasDer.setDirection(DcMotorSimple.Direction.FORWARD);
        AtrasIzq.setDirection(DcMotorSimple.Direction.REVERSE);
        EnfrenteIzq.setDirection(DcMotorSimple.Direction.REVERSE);
        EnfrenteDer.setDirection(DcMotorSimple.Direction.FORWARD);
        //
        Garra = hardwareMap.get(Servo.class, "G");
        GarraDos = hardwareMap.get(Servo.class, "GD");
        BrazoExt = hardwareMap.get(Servo.class, "B");
        Eje = hardwareMap.get(Servo.class, "EG");

        Gancho = hardwareMap.get(Servo.class,"GC");
        //


        Elevador = hardwareMap.get(DcMotor.class, "E");
        Elevador.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        Elevador.setDirection(DcMotorSimple.Direction.REVERSE);


        Elevador.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        Elevador.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        CarreteB.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        telemetry.addData("Those Who Know:", "Mango Mango Mango Funcional");
        telemetry.addData("ServoBrazo: ", BrazoExt.getPosition());

    }

    public void loop() {
        if (modoColgar == false) {
            if (gamepad1.dpad_right) {
                usingGilbertoSpeed = true;
                power(gilbertoSpeed, -gilbertoSpeed, -gilbertoSpeed, gilbertoSpeed);
            } else if (gamepad1.dpad_left) {
                power(-gilbertoSpeed, gilbertoSpeed, gilbertoSpeed, -gilbertoSpeed);
                usingGilbertoSpeed = true;
            } else if (gamepad1.dpad_up) {
                power(gilbertoSpeed, gilbertoSpeed, gilbertoSpeed, gilbertoSpeed);
                usingGilbertoSpeed = true;
            } else if (gamepad1.dpad_down) {
                ;
                power(-gilbertoSpeed, -gilbertoSpeed, -gilbertoSpeed, -gilbertoSpeed);
                usingGilbertoSpeed = true;
            } else {
                usingGilbertoSpeed = false;
                //
                rightSidePower = -gamepad1.left_stick_y * regulator;
                leftSidePower = -gamepad1.right_stick_y * regulator;

                power(rightSidePower, rightSidePower, leftSidePower, leftSidePower);
                //
            }


            Elevador.setPower(-gamepad2.right_stick_y);

            telemetry.addData("Brazo: ", BrazoExt.getPosition());
            telemetry.addData("Eje: ", Eje.getPosition());
            telemetry.addData("RightSticky2: ", gamepad2.right_stick_y);
            telemetry.addData("Elevador: ", Elevador.getCurrentPosition());


            //
            if (gamepad2.dpad_up) {
                BrazoExt.setPosition(BrazoExt.getPosition() + .005);
            } else if (gamepad2.dpad_down && BrazoExt.getPosition() > .4) {
                BrazoExt.setPosition(BrazoExt.getPosition() - .005);
            }

            //
            if (gamepad2.dpad_left && !cambiadoEjeGarraDer) {
                Eje.setPosition(Eje.getPosition() + .15);
                cambiadoEjeGarraDer = true;
                telemetry.addData("Cambiado: ", "True");
            } else if (!gamepad2.dpad_left && cambiadoEjeGarraDer) {
                cambiadoEjeGarraDer = false;
                telemetry.addData("Sin Cambiar: ", BrazoExt.getPosition());
            }

            if (gamepad2.dpad_right && !cambiadoEjeGarraIzq) {
                Eje.setPosition(Eje.getPosition() - .15);
                cambiadoEjeGarraIzq = true;
            } else if (!gamepad2.dpad_right && cambiadoEjeGarraIzq) {
                cambiadoEjeGarraIzq = false;
            }


            //
            if (gamepad2.left_bumper && !cambiadoGarra) {
                cambiadoGarra = true;
                if (Garra.getPosition() >= .9) {
                    Garra.setPosition(.8);
                } else {
                    Garra.setPosition(1);
                }
            } else if (!gamepad2.left_bumper && cambiadoGarra) {
                cambiadoGarra = false;
            }

            telemetry.addData("GarraUno: ", Garra.getPosition());
            if (gamepad2.right_bumper && !cambiadoGarraDos) {
                cambiadoGarraDos = true;
                if (GarraDos.getPosition() != 0) {
                    GarraDos.setPosition(0);

                } else {
                    GarraDos.setPosition(0.7);
                }

            } else if (!gamepad2.right_bumper && cambiadoGarraDos) {
                cambiadoGarraDos = false;

            }
            telemetry.addData("GarraDos", GarraDos.getPosition());

            if (gamepad2.a) {

                BrazoExt.setPosition(1);
            } else if (gamepad2.b) {
                modoColgar=true;
            } else if (gamepad2.y) {
            } else if (gamepad2.x) {
                Eje.setPosition(.55);
            }

        } else {
            if (gamepad1.dpad_right) {
                usingGilbertoSpeed = true;
                power(gilbertoSpeed, -gilbertoSpeed, -gilbertoSpeed, gilbertoSpeed);
            } else if (gamepad1.dpad_left) {
                power(-gilbertoSpeed, gilbertoSpeed, gilbertoSpeed, -gilbertoSpeed);
                usingGilbertoSpeed = true;
            } else if (gamepad1.dpad_up) {
                power(gilbertoSpeed, gilbertoSpeed, gilbertoSpeed, gilbertoSpeed);
                usingGilbertoSpeed = true;
            } else if (gamepad1.dpad_down) {
                ;
                power(-gilbertoSpeed, -gilbertoSpeed, -gilbertoSpeed, -gilbertoSpeed);
                usingGilbertoSpeed = true;
            } else {
                //
                usingGilbertoSpeed = false;
                rightSidePower = -gamepad1.left_stick_y * regulator;
                leftSidePower = -gamepad1.right_stick_y * regulator;

                power(rightSidePower, rightSidePower, leftSidePower, leftSidePower);
                //
            }



            telemetry.addLine("Estas en modo colgar");
             if (gamepad2.right_bumper & gamepad2.left_bumper) {
                  lockCOlgar = true;
            } else if(gamepad2.dpad_up) {
                 lockCOlgar = false;
             }
             if(lockCOlgar) {
                 ElevadorColgador.setPower(ElevadorColgador.getPower());
                 telemetry.addLine("MODO LOCKED DALE A DPAD UP PARA SALIR");
             } else {
                 ElevadorColgador.setPower(gamepad2.right_stick_y);
             }
            CarreteB.setPower(gamepad2.left_stick_y);
            if(gamepad2.dpad_down) {
                Gancho.setPosition(Gancho.getPosition() + .01);
            } else if(gamepad2.dpad_up) {
                Gancho.setPosition(Gancho.getPosition() - .01);
            }

            if(gamepad2.a) {
                modoColgar=false;
            }
        }
        telemetry.update();

    }
    public void power(double leftSideUp, double leftSideDown, double rightSideUp, double rightSideDown) {
        EnfrenteIzq.setPower(leftSideUp);
        AtrasIzq.setPower(leftSideDown);
        EnfrenteDer.setPower(rightSideUp);
        AtrasDer.setPower(rightSideDown);
    }

}
