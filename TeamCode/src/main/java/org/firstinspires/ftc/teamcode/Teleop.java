package org.firstinspires.ftc.teamcode.Teleop;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
//import org.firstinspires.ftc.teamcode.Robot;

@TeleOp(name="Gamma Ray Teleop")
public class Teleop extends LinearOpMode {

    //3333-RC
    //stem stem
    //http://192.168.43.1:8080
    private ElapsedTime runtime = new ElapsedTime();
   // Robot robot;
    private DcMotor frontLeftDrive;
    private DcMotor frontRightDrive;
    private DcMotor backLeftDrive;
    private DcMotor backRightDrive;

     //Define mechanism motors
    private DcMotor shooterMotor;
    private DcMotor intakeMotor;
    private DcMotor transferMotor;

    private Gamepad driverController;
    private Gamepad operatorController;

     private double shooterPower;
    private double intakePower;
     private double transferPower;

    @Override
    public void runOpMode() {
        // Initialize controllers
        driverController = new Gamepad();
        operatorController = new Gamepad();
        
        driverController.setGamepadId(0);
        operatorController.setGamepadId(1);
        
        // Initialize drive motors
        frontLeftDrive  = hardwareMap.dcMotor.get("frontLeftDrive"); //port 0
        frontRightDrive = hardwareMap.dcMotor.get("frontRightDrive"); //port 1
        backLeftDrive = hardwareMap.dcMotor.get("backLeftDrive"); //port 2
        backRightDrive = hardwareMap.dcMotor.get("backRightDrive"); //port 3

        shooterMotor = hardwareMap.dcMotor.get("shooterMotor"); //port 0 expansion
        intakeMotor = hardwareMap.dcMotor.get("intakeMotor"); // port 1 expansion
        transferMotor = hardwareMap.dcMotor.get("transferMotor"); // port 2 expansion


        //If the robot drives backwards, reverse the left side motors instead
        frontRightDrive.setDirection(DcMotor.Direction.REVERSE);
        backRightDrive.setDirection(DcMotor.Direction.REVERSE);
      //  shooterMotor.setDirection(DcMotor.Direction.REVERSE);


        // We're using encoders... right??
        // I wrote these in here for when we're ready for encoders, but for our first test they may not be implemented yet.
        // frontLeftDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        // frontRightDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        // backLeftDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        // backRightDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        shooterMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        intakeMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
         transferMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        //Telemetry prints status updates and sensor data to the driver hub
        telemetry.addData("Status", "Initialized");
        telemetry.update();
        // Robot code won't start until the start button on the driver hub is pressed
        waitForStart();
        runtime.reset();

        while (opModeIsActive()) {
            telemetry.addData("Status", "Made it to the active loop");
            int driver_id = driverController.getGamepadId();
            telemetry.addData("ID", driver_id);
            driverController = gamepad1;
            operatorController = gamepad2;
            driveRobot(-driverController.left_stick_y, driverController.left_stick_x, driverController.right_stick_x);
           
            //Shooter is set to use the right trigger right now
            if(operatorController.right_trigger > 0.05){
                if (operatorController.right_trigger < 0.5){
                    shooterPower = 0.5;
                } else if (operatorController.right_trigger > 0.5){
                    shooterPower = 0.65;
                }
                setShooterPower(shooterPower);
            } 
            else if (operatorController.left_trigger > 0.05){
                shooterPower = -0.4;
                setShooterPower(shooterPower);
            }
            else{
                shooterPower = 0.0;
                setShooterPower(shooterPower);
            }

            //Intake is set to use button b right now
            if (operatorController.b){
                intakePower = 0.5;
                intakeMotor.setPower(intakePower);
            } else if (operatorController.x){
                intakePower = -0.5;
                intakeMotor.setPower(intakePower);
            }
                else{
                intakePower = 0.0;
                intakeMotor.setPower(intakePower);
            }
            
             //Transfer is set to use button y right now
            if (operatorController.y){
                transferPower = 0.9;
                transferMotor.setPower(transferPower);
            } else if (operatorController.a){
                //Transfer reverse is set to use button a right now
                transferPower = -0.9;
                transferMotor.setPower(transferPower);
            } else{
                transferPower = 0.0;
                transferMotor.setPower(transferPower);
            }          


           telemetry.update();
        }
    }

    public void driveRobot(double y, double x, double rx) {
            // maxPower is the largest motor power possible (absolute value) 1 or 100%
            double maxPower = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1);
            
            //Basically what this does is it reads the value of the joysticks (a value between -1 and 1) 
            //in each direction (x is horizontal, y is vertical, and rx is rotational) 
            //and then divides it by the max total power (100% speed represented by 1.0). 
            double frontLeftPower = (y + x + rx) / maxPower;
            double backLeftPower = (y - x + rx) / maxPower;
            double frontRightPower = (y - x - rx) / maxPower;
            double backRightPower = (y + x - rx) / maxPower;

            // Output the values to the motor drives.
            frontLeftDrive.setPower(frontLeftPower);
            backLeftDrive.setPower(backLeftPower);
            frontRightDrive.setPower(frontRightPower);
            backRightDrive.setPower(backRightPower);
    }

     public void setShooterPower(double power) {
        shooterMotor.setPower(power);
    }

    public void setIntakePower(double power) {
        intakeMotor.setPower(power);
    }
}