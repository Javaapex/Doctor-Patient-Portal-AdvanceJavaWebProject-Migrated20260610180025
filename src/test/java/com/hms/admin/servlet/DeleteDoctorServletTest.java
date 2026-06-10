package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.dao.DoctorDAO;
import com.hms.db.DBConnection;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class DeleteDoctorServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private DoctorDAO doctorDAO;

    @Mock
    private DBConnection dbConnection;

    @InjectMocks
    private DeleteDoctorServlet deleteDoctorServlet;

    @BeforeEach
    public void setup() {
        when(request.getParameter("id")).thenReturn("1");
        when(dbConnection.getConn()).thenReturn(null);
    }

    @Test
    public void testDoGetValidId() throws ServletException, IOException {
        when(doctorDAO.deleteDoctorById(anyInt())).thenReturn(true);
        deleteDoctorServlet.doGet(request, response);
        verify(response).sendRedirect("admin/view_doctor.jsp");
        verify(request).getSession();
        assertEquals("successMsg", request.getSession().getAttribute("successMsg"));
    }

    @Test
    public void testDoGetInvalidId() throws ServletException, IOException {
        when(doctorDAO.deleteDoctorById(anyInt())).thenReturn(false);
        deleteDoctorServlet.doGet(request, response);
        verify(response).sendRedirect("admin/view_doctor.jsp");
        verify(request).getSession();
        assertEquals("errorMsg", request.getSession().getAttribute("errorMsg"));
    }

    @Test
    public void testDoGetNullId() throws ServletException, IOException {
        when(request.getParameter("id")).thenReturn(null);
        assertThrows(NumberFormatException.class, () -> deleteDoctorServlet.doGet(request, response));
    }

    @Test
    public void testDoGetEmptyId() throws ServletException, IOException {
        when(request.getParameter("id")).thenReturn("");
        assertThrows(NumberFormatException.class, () -> deleteDoctorServlet.doGet(request, response));
    }

    @Test
    public void testDoGetNegativeId() throws ServletException, IOException {
        when(request.getParameter("id")).thenReturn("-1");
        assertThrows(NumberFormatException.class, () -> deleteDoctorServlet.doGet(request, response));
    }

    @Test
    public void testDoGetNonIntegerId() throws ServletException, IOException {
        when(request.getParameter("id")).thenReturn("a");
        assertThrows(NumberFormatException.class, () -> deleteDoctorServlet.doGet(request, response));
    }
}