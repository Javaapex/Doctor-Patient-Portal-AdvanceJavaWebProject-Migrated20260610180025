package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.dao.DoctorDAO;
import com.hms.dao.UserDAO;
import com.hms.db.DBConnection;
import com.hms.entity.Doctor;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DoctorLoginServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private HttpSession session;

    @Mock
    private DoctorDAO doctorDAO;

    @Mock
    private DBConnection dbConnection;

    @InjectMocks
    private DoctorLoginServlet doctorLoginServlet;

    @BeforeEach
    public void setup() throws ServletException {
        when(request.getParameter("email")).thenReturn("testEmail");
        when(request.getParameter("password")).thenReturn("testPassword");
        when(request.getSession()).thenReturn(session);
        when(DBConnection.getConn()).thenReturn(dbConnection);
    }

    @Test
    public void testDoPostValidCredentials() throws ServletException, IOException {
        when(doctorDAO.loginDoctor(anyString(), anyString())).thenReturn(new Doctor());

        doctorLoginServlet.doPost(request, response);

        assertEquals("doctor/index.jsp", response.sendRedirect());
        assertEquals("doctorObj", session.getAttribute("doctorObj"));
    }

    @Test
    public void testDoPostInvalidCredentials() throws ServletException, IOException {
        when(doctorDAO.loginDoctor(anyString(), anyString())).thenReturn(null);

        doctorLoginServlet.doPost(request, response);

        assertEquals("doctor_login.jsp", response.sendRedirect());
        assertEquals("Invalid email or password", session.getAttribute("errorMsg"));
    }

    @Test
    public void testDoPostNullEmail() throws ServletException, IOException {
        when(request.getParameter("email")).thenReturn(null);

        assertThrows(NullPointerException.class, () -> doctorLoginServlet.doPost(request, response));
    }

    @Test
    public void testDoPostNullPassword() throws ServletException, IOException {
        when(request.getParameter("password")).thenReturn(null);

        assertThrows(NullPointerException.class, () -> doctorLoginServlet.doPost(request, response));
    }
}