package org.firstinspires.ftc.teamcode.BasicShootAutoWithEncoders;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

// This auto is adapted from the RobotAutoDriveByEncoder_Linear.java example

@Autonomous(name="Basic Shoot Auto With Encoders", group="Robot")

public class BasicShootAutoWithEncoders extends LinearOpMode {

    /* Declare OpMode members. */
    private DcMotor frontLeftDrive;
    private DcMotor frontRightDrive;
    private DcMotor backLeftDrive;
    private DcMotor backRightDrive;

    private DcMotor shooterMotor;
    private DcMotor intakeMotor;
    private DcMotor transferMotor;

    private ElapsedTime runtime = new ElapsedTime();

    @Override
    public void runOpMode() {

        // Initialize the drive system variables.
        frontLeftDrive  = hardwareMap.get(DcMotor.class, "frontLeftDrive");
        frontRightDrive = hardwareMap.get(DcMotor.class, "frontRightDrive");
        backLeftDrive   = hardwareMap.get(DcMotor.class, "backLeftDrive");
        backRightDrive  = hardwareMap.get(DcMotor.class, "backRightDrive");

         shooterMotor = hardwareMap.dcMotor.get("shooterMotor"); //port 0 expansion
        intakeMotor = hardwareMap.dcMotor.get("intakeMotor"); // port 1 expansion
        transferMotor = hardwareMap.dcMotor.get("transferMotor"); //port 2 expansion

        // To drive forward, most robots need the motor on one side to be reversed, because the axles point in opposite directions.
        // When run, this OpMode should start both motors driving forward. So adjust these two lines based on your first test drive.
        // Note: The settings here assume direct drive on left and right wheels.  Gear Reduction or 90 Deg drives may require direction flips
        frontLeftDrive.setDirection(DcMotor.Direction.FORWARD);
        frontRightDrive.setDirection(DcMotor.Direction.REVERSE);
        backLeftDrive.setDirection(DcMotor.Direction.FORWARD);
        backRightDrive.setDirection(DcMotor.Direction.REVERSE);

        frontLeftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontRightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        backLeftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        backRightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        frontLeftDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        frontRightDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backLeftDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backRightDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        // Send telemetry message to indicate successful Encoder reset
        telemetry.addData("Starting at",  "%7d :%7d",
                          frontLeftDrive.getCurrentPosition(),
                          frontRightDrive.getCurrentPosition(),
                          backLeftDrive.getCurrentPosition(),
                          backRightDrive.getCurrentPosition());
        telemetry.update();

        waitForStart();
        shoot(0.7);
        sleep(1500);
        transfer(0.6);
        sleep(3000);
        stopShoot();
        stopTransfer();
        drive(0.6, 8.5, "forward");
         sleep(5000);
        drive(0.5, 5.0, "left");
        sleep(5000);
        
        telemetry.addData("Path", "Complete");
        telemetry.update();
    }

    /*
     *  Method to perform a relative move, based on encoder counts.
     *  Encoders are not reset as the move is based on the current position.
     *  Move will stop if any of three conditions occur:
     *  1) Move gets to the desired position
     *  2) Move runs out of time
     *  3) Driver stops the OpMode running.
     */
     public void shoot(double speed){
        shooterMotor.setPower(speed);
}
    public void transfer(double speed){
        transferMotor.setPower(speed);
    }
    
    public void stopShoot(){
        shooterMotor.setPower(0.0);
    }
    
    public void stopShooter() {
        shooterMotor.setPower(0.0);
    }
    
    public void stopTransfer() {
        transferMotor.setPower(0.0);
    }


    public void drive(double speed, double target, String direction) {
        double targetPositionInches = target * 12;
        double ticksPerRev = 560/2.25; // According to REV docs if we have a 20:1 gear ratio
        double targetPositionWheelRotations = targetPositionInches / (1.5 * Math.PI);
        int targetPositionTicks = (int) (targetPositionWheelRotations * ticksPerRev);
        
        // Resets the encoder positions to make sure the target position is accurate
        frontLeftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontRightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        backLeftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        backRightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        telemetry.addData("Status", "Encoders reset");
        telemetry.update();


        if (direction.equals("forward")){
        int targetPositionTicksWithDirection = targetPositionTicks;
        frontLeftDrive.setTargetPosition(targetPositionTicksWithDirection);
        frontRightDrive.setTargetPosition(targetPositionTicksWithDirection);
        backLeftDrive.setTargetPosition(targetPositionTicksWithDirection);
        backRightDrive.setTargetPosition(targetPositionTicksWithDirection);
        telemetry.addData("Status", "Target position set");
        telemetry.update();
        
        // Tells the motors to go
        frontLeftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        frontRightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        backLeftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        backRightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        telemetry.addData("Status", "Encoders running to position");
        telemetry.update();
        
        frontLeftDrive.setPower(speed);
        frontRightDrive.setPower(speed);
        backLeftDrive.setPower(speed);
        backRightDrive.setPower(speed);
        telemetry.addData("Status", "Done driving forward");
        telemetry.update();
        }
        else if (direction.equals("backward")){
        int targetPositionTicksWithDirection = -targetPositionTicks;
        
        // frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        // frontRightDrive.setDirection(DcMotor.Direction.REVERSE);
        // backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        // backRightDrive.setDirection(DcMotor.Direction.REVERSE);
        
        frontLeftDrive.setTargetPosition(targetPositionTicksWithDirection);
        frontRightDrive.setTargetPosition(targetPositionTicksWithDirection);
        backLeftDrive.setTargetPosition(targetPositionTicksWithDirection);
        backRightDrive.setTargetPosition(targetPositionTicksWithDirection);
        telemetry.addData("Status", "Target position set");
        telemetry.update();
        
        //if (!(frontRightDrive.getCurrentPosition() > targetPositionTicksWithDirection - 3) || !(frontRightDrive.getCurrentPosition() < targetPositionTicksWithDirection + 3)){
        // Tells the motors to go
        frontLeftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        frontRightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        backLeftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        backRightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        telemetry.addData("Status", "Encoders running to position");
        telemetry.update();
        
        frontLeftDrive.setPower(speed);
        frontRightDrive.setPower(speed);
        backLeftDrive.setPower(speed);
        backRightDrive.setPower(speed);
        telemetry.addData("Status", "Still trying");
        telemetry.update();
       // } else{
        // Resets the encoder positions to make sure the target position is accurate
        // frontLeftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        // frontRightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        // backLeftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        // backRightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        // telemetry.addData("Status", "Encoders reset");
        // telemetry.update();
        
        // frontLeftDrive.setTargetPosition(0);
        // frontRightDrive.setTargetPosition(0);
        // backLeftDrive.setTargetPosition(0);
        // backRightDrive.setTargetPosition(0);
        // telemetry.addData("Status", "Target position set to 0");
        // telemetry.update();
        
        // frontLeftDrive.setPower(0.0);
        // frontRightDrive.setPower(0.0);
        // backLeftDrive.setPower(0.0);
        // backRightDrive.setPower(0.0);
        // telemetry.addData("Status", "Done driving backward");
        // telemetry.update();
     //   }

        

        }  else if (direction.equals("left")){
        
        // frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        // frontRightDrive.setDirection(DcMotor.Direction.REVERSE);
        // backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        // backRightDrive.setDirection(DcMotor.Direction.REVERSE);
        
        frontLeftDrive.setTargetPosition(-targetPositionTicks);
        frontRightDrive.setTargetPosition(targetPositionTicks);
        backLeftDrive.setTargetPosition(targetPositionTicks);
        backRightDrive.setTargetPosition(-targetPositionTicks);
        telemetry.addData("Status", "Target position set");
        telemetry.update();
        
        // Tells the motors to go
        frontLeftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        frontRightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        backLeftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        backRightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        telemetry.addData("Status", "Encoders running to position");
        telemetry.update();
        
        frontLeftDrive.setPower(speed);
        frontRightDrive.setPower(speed);
        backLeftDrive.setPower(speed);
        backRightDrive.setPower(speed);
        telemetry.addData("Status", "Done strafing left");
        telemetry.update();
        }  else if (direction.equals("right")){
        
        // frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        // frontRightDrive.setDirection(DcMotor.Direction.REVERSE);
        // backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        // backRightDrive.setDirection(DcMotor.Direction.REVERSE);
        
        frontLeftDrive.setTargetPosition(targetPositionTicks);
        frontRightDrive.setTargetPosition(-targetPositionTicks);
        backLeftDrive.setTargetPosition(-targetPositionTicks);
        backRightDrive.setTargetPosition(targetPositionTicks);
        telemetry.addData("Status", "Target position set");
        telemetry.update();
        
        // Tells the motors to go
        frontLeftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        frontRightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        backLeftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        backRightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        telemetry.addData("Status", "Encoders running to position");
        telemetry.update();
        
        frontLeftDrive.setPower(speed);
        frontRightDrive.setPower(speed);
        backLeftDrive.setPower(speed);
        backRightDrive.setPower(speed);
        telemetry.addData("Status", "Done strafing right");
        telemetry.update();
        } 
        
    }   
}
