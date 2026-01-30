/*package frc.robot.commands;

import java.util.function.DoubleSupplier;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Blower;

public class spinBlowMotor {
    private Blower sysBlower;
    private final DoubleSupplier left_joystick;

    public spinBlowMotor(Blower sysBlower, DoubleSupplier left_joystick) {
        this.sysBlower = sysBlower;
        this.left_joystick = left_joystick;
        addRequirements(sysBlower);
            }
        
        
            public void execute() {
        sysBlower.setMotorSpeed(left_joystick.getAsDouble());
    }
}*/
