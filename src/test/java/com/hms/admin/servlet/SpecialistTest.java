package com.hms.admin.servlet;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SpecialistTest {

    @Mock
    private Specialist specialist;

    @InjectMocks
    private Specialist specialistInstance;

    @BeforeEach
    void setup() {
        specialistInstance = new Specialist();
    }

    @Test
    void testDefaultConstructor() {
        Specialist defaultSpecialist = new Specialist();
        assertEquals(0, defaultSpecialist.getId());
        assertEquals(null, defaultSpecialist.getSpecialistName());
    }

    @Test
    void testParameterizedConstructor() {
        Specialist specialist = new Specialist(1, "John Doe");
        assertEquals(1, specialist.getId());
        assertEquals("John Doe", specialist.getSpecialistName());
    }

    @Test
    void testGetId() {
        Specialist specialist = new Specialist(1, "John Doe");
        assertEquals(1, specialist.getId());
    }

    @Test
    void testSetId() {
        Specialist specialist = new Specialist(1, "John Doe");
        specialist.setId(2);
        assertEquals(2, specialist.getId());
    }

    @Test
    void testGetSpecialistName() {
        Specialist specialist = new Specialist(1, "John Doe");
        assertEquals("John Doe", specialist.getSpecialistName());
    }

    @Test
    void testSetSpecialistName() {
        Specialist specialist = new Specialist(1, "John Doe");
        specialist.setSpecialistName("Jane Doe");
        assertEquals("Jane Doe", specialist.getSpecialistName());
    }

    @Test
    void testSetIdNull() {
        Specialist specialist = new Specialist(1, "John Doe");
        assertThrows(NullPointerException.class, () -> specialist.setId(null));
    }

    @Test
    void testSetSpecialistNameNull() {
        Specialist specialist = new Specialist(1, "John Doe");
        assertThrows(NullPointerException.class, () -> specialist.setSpecialistName(null));
    }
}