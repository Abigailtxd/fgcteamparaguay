package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "Armrvoresl (Blocks to Java)")
public class Armrvoresl extends LinearOpMode {

  private DcMotor front_leftmotor;
     private DcMotor front_rightmotor;
    private DcMotor back_leftmotor;
    private DcMotor back_rightmotor;
    private DcMotor intake_motor;
    private DcMotor climber_motor;
    private DcMotor climber_motor2;
    private Servo left_servo;
    private Servo right_servo;
    private DcMotor accelerator;
    double left_power;
    double right_power;
    
    public void moveServo(){
       if (gamepad1.right_bumper) {
            right_servo.setPosition(1);
            left_servo.setPosition(0);
             telemetry.addData("Servos", "Extendiendose");//extending the barrier pushing mechanism
        } 
    }

   public void accelerate(){
       if(gamepad1.left_bumper){
            accelerator.setPower(1);
             telemetry.addData("acelerando", "velocidad max:"); telemetry.update(); //this activates the accelerator module      
            }else{
           accelerator.setPower(0);
        }
   }
    public void moveDriveTrain(){
        left_power = -gamepad1.left_stick_y; 
        right_power = gamepad1.right_stick_y; 
        front_rightmotor.setPower(right_power); 
        back_rightmotor.setPower(right_power); 
        front_leftmotor.setPower(left_power); 
        back_leftmotor.setPower(left_power); 
         telemetry.addData("velocidad de izquierda", left_power); 
        telemetry.addData("velocidad de derecha", right_power); 
        telemetry.update();  //tank configuration for better precision 
        
    }
    
    public void reversebarrier(){
         if(gamepad1.x || gamepad1.y){
            left_servo.setPosition(0.6);
            right_servo.setPosition(0);   //both barrier arms set to 60 degreees (its orginal position)
             telemetry.addData("revirtiendo el barrier pusher", "revirtiendo"); telemetry.update();
        }
    }
    public void climb(){
        if(gamepad1.left_trigger>0.1){
            climber_motor.setPower(gamepad1.left_trigger);
            climber_motor2.setPower(gamepad1.left_trigger);
            telemetry.addData("climber activado", gamepad1.left_trigger);
            telemetry.update();  //climber speed based proportional to trigger pushing
        }else{
           climber_motor.setPower(0);
       }
    }
    
    public void intake(){
        if(gamepad1.right_trigger>0.1){
            intake_motor.setPower(gamepad1.right_trigger);
            telemetry.addData("intake, velocidad:", gamepad1.right_trigger); telemetry.update(); //intake speed proportional to trigger pushing
        }else{
            intake_motor.setPower(0);
       }
    }
     
    public void reverseclimb(){
         if(gamepad1.a || gamepad1.b){
             climber_motor.setPower(-1);
             telemetry.addData("desenrollando el rope", "velocidad max"); telemetry.update(); //reserse climbin at maximum speed 
        }else{
             climber_motor.setPower(0);
         }
    }
     
     @Override
     public void runOpMode() {
       front_leftmotor  = hardwareMap.get(DcMotor.class, "front_left");
        front_rightmotor = hardwareMap.get(DcMotor.class, "front_right");
        back_leftmotor   = hardwareMap.get(DcMotor.class, "back_left");
        back_rightmotor  = hardwareMap.get(DcMotor.class, "back_right");
        intake_motor = hardwareMap.get(DcMotor.class, "intake");
        climber_motor = hardwareMap.get(DcMotor.class, "climber");
        climber_motor = hardwareMap.get(DcMotor.class, "climber2");
        accelerator = hardwareMap.get(DcMotor.class, "accelerator");
        left_servo = hardwareMap.get(Servo.class, "left_servo");
        right_servo = hardwareMap.get(Servo.class, "right_servo");
        telemetry.addData("Status", "Initialized");
        telemetry.update();
//         // Wait for the game to start (driver presses PLAY)
        waitForStart();
        left_servo.setPosition(0.6);
        right_servo.setPosition(0); //position the servos to its original state
        
//         // run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {
            moveServo();
            moveDriveTrain();
            accelerate();
            intake();
            reversebarrier();
            climb();
            reverseclimb();
           //functions constantly check driver input
            telemetry.addData("Status", "Running");
            telemetry.update();

        }
   }
}

