package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @Test
    void testStudentDetails() {
        Student student = new Student(
            101, "Rahul", "ENTC", 85.0
        );

        assertEquals(101, student.getId());
        assertEquals("Rahul", student.getName());
        assertEquals("ENTC", student.getCourse());
        assertEquals(85.0, student.getMarks());
    }
}