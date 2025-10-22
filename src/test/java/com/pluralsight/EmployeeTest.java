package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {

    @Test
    public void punchIn_StartTimeNotSet_StartTimeSetToGivenTime() {
        // Arrange
        Employee employee = new Employee(1, "Ray", "Software", 50.0);
        double startTime = 5.0;
        double expectedStartTime = 5.0;

        // Act
        employee.punchIn(startTime);

        // Assert
        double actualStartTime = employee.getStartTime();
        assertEquals(expectedStartTime, actualStartTime);
    }

    @Test
    public void punchOut_HoursNotSet_HoursWorkedSetCorrectly() {
        // Arrange
        Employee employee = new Employee(2, "Zain", "Software", 50.0);
        double endTime = 15;
        employee.punchIn(7.0);
        double expectedHoursWorked = 6.5;

        // Act
        employee.punchOut(endTime);

        // Assert
        double actualHoursWorked = employee.getHoursWorked();
        assertEquals(expectedHoursWorked, actualHoursWorked);
    }


}