package com.hms.admin.servlet;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Date;

public class AppointmentTest {

    private Appointment appointment;

    @BeforeEach
    public void setup() {
        appointment = new Appointment();
    }

    @Test
    public void testDefaultConstructor() {
        Appointment defaultAppointment = new Appointment();
        assertEquals(0, defaultAppointment.getId());
        assertEquals(0, defaultAppointment.getUserId());
        assertEquals("", defaultAppointment.getFullName());
        assertEquals("", defaultAppointment.getGender());
        assertEquals("", defaultAppointment.getAge());
        assertEquals("", defaultAppointment.getAppointmentDate());
        assertEquals("", defaultAppointment.getEmail());
        assertEquals("", defaultAppointment.getPhone());
        assertEquals("", defaultAppointment.getDiseases());
        assertEquals(0, defaultAppointment.getDoctorId());
        assertEquals("", defaultAppointment.getAddress());
        assertEquals("", defaultAppointment.getStatus());
    }

    @Test
    public void testFullConstructor() {
        Appointment appointment = new Appointment(1, 2, "John Doe", "Male", "30", "2022-01-01", "john@example.com", "1234567890", "Disease 1", 3, "Address 1", "Scheduled");
        assertEquals(1, appointment.getId());
        assertEquals(2, appointment.getUserId());
        assertEquals("John Doe", appointment.getFullName());
        assertEquals("Male", appointment.getGender());
        assertEquals("30", appointment.getAge());
        assertEquals("2022-01-01", appointment.getAppointmentDate());
        assertEquals("john@example.com", appointment.getEmail());
        assertEquals("1234567890", appointment.getPhone());
        assertEquals("Disease 1", appointment.getDiseases());
        assertEquals(3, appointment.getDoctorId());
        assertEquals("Address 1", appointment.getAddress());
        assertEquals("Scheduled", appointment.getStatus());
    }

    @Test
    public void testSetters() {
        Appointment appointment = new Appointment();
        appointment.setUserId(1);
        appointment.setFullName("John Doe");
        appointment.setGender("Male");
        appointment.setAge("30");
        appointment.setAppointmentDate("2022-01-01");
        appointment.setEmail("john@example.com");
        appointment.setPhone("1234567890");
        appointment.setDiseases("Disease 1");
        appointment.setDoctorId(3);
        appointment.setAddress("Address 1");
        appointment.setStatus("Scheduled");
        assertEquals(1, appointment.getUserId());
        assertEquals("John Doe", appointment.getFullName());
        assertEquals("Male", appointment.getGender());
        assertEquals("30", appointment.getAge());
        assertEquals("2022-01-01", appointment.getAppointmentDate());
        assertEquals("john@example.com", appointment.getEmail());
        assertEquals("1234567890", appointment.getPhone());
        assertEquals("Disease 1", appointment.getDiseases());
        assertEquals(3, appointment.getDoctorId());
        assertEquals("Address 1", appointment.getAddress());
        assertEquals("Scheduled", appointment.getStatus());
    }

    @Test
    public void testNullInput() {
        assertThrows(NullPointerException.class, () -> new Appointment(null, 2, "John Doe", "Male", "30", "2022-01-01", "john@example.com", "1234567890", "Disease 1", 3, "Address 1", "Scheduled"));
    }
}