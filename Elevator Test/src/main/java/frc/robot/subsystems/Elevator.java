package frc.robot.subsystems;

import com.ctre.phoenix6.configs.MotionMagicConfigs;
import com.ctre.phoenix6.configs.MotorOutputConfigs;
import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;

import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.motorcontrol.Talon;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.FunctionalCommand;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.ElevatorConstants;

/*
 * high level breakdown of elevator
 * 
 * take in a position
 * somehow tell the pid to go there
 * input is from constant elevator setpoints that are defined elsewhere
 * 
 * mechanically
 * elevator falls to the bottom when robot is turned off
 * 
 * pid values
 * probably high p value and no i value
 * will check reefscape bot
 */

public class Elevator extends SubsystemBase {
    public enum ElevatorSetpoint {
        L2(ElevatorConstants.ELEVATOR_SETPOINT_L2);

        private final double positionRotations;

        private ElevatorSetpoint(double positionRotations) {
            this.positionRotations = positionRotations;
        }

        public double getPositionRotations() {
            return positionRotations;
        }
    }

    // TalonFX m_elevator_left, m_elevator_right;
    TalonFX m_elevator;
    DigitalInput elevator_switch;

    TalonFXConfiguration elevator_configs;

    MotionMagicConfigs momagic_configs;

    ElevatorSetpoint current_setpoint;

    /*
     * The elevator is zeroed when the robot starts
     * This updates to false when the elevator has been zeroed
     */
    boolean update_zero = true;

    // boolean manual_mode = true;
    
    public Elevator() {
        m_elevator = new TalonFX(0x43);

        momagic_configs = new MotionMagicConfigs()
            .withMotionMagicCruiseVelocity(0)
            .withMotionMagicAcceleration(0)
            .withMotionMagicJerk(0);
        
        elevator_configs = new TalonFXConfiguration()
            .withSlot0(
                new Slot0Configs()
                .withKP(0)
                .withKI(0)
                .withKD(0)
                .withKG(0)
            );


        // some configs here
        // i dont know what the open loop settings do
        // also needs some kind of limit configs

        // MotorOutputConfigs invert_motor = new MotorOutputConfigs();
        // invert_motor.Inverted = InvertedValue.CounterClockwise_Positive;

        elevator_configs.withMotionMagic(momagic_configs);
        m_elevator.getConfigurator().apply(elevator_configs);
    }

    // manual
    public void moveElevator(double voltage) {
        // manual_mode = true;
        m_elevator.setVoltage(voltage);
    }

    // if the elevator is close enough to the current_setpoint
    public boolean atSetpoint() {
        return Math.abs(
            current_setpoint.getPositionRotations() - m_elevator.getPosition().getValueAsDouble()
            ) < ElevatorConstants.ELEVATOR_ERROR_MARGIN;
    }

    /*
     * confused
     */
    public void elevatorPID(double position_rotations) {
        m_elevator.setControl(new PositionVoltage(position_rotations));
    }

    // run the pid based off a given setpoint
    // controls can call this instead of giving the position directly
    public void elevatorPID(ElevatorSetpoint target_setpoint) {
        elevatorPID(target_setpoint.getPositionRotations());
    }

    public void zeroElevator() {
        m_elevator.setPosition(0);  // changes where the motor thinks it is
    }

    /*
     * The motor has a relative encoder
     * so it needs to be zeroed when the
     * bottom limit switch is pressed
     */
    @Override
    public void periodic() {
        // SmartDashboard.putNumber("Elevator Pos Rotations", m_elevator.getPosition().getValueAsDouble());

        // only zero the elevator one time
        if (!elevator_switch.get() && update_zero) {
            zeroElevator();
            update_zero = false;
        }
    }
}
