package com.hms.admin.servlet;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class MyNewServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private MyNewServlet servlet;

    @BeforeEach
    public void setup() {
        when(request.getContextPath()).thenReturn("/path");
    }

    @Test
    public void testDoGet() throws ServletException, IOException {
        servlet.doGet(request, response);
        assertEquals("Served at: /path", response.getWriter().toString());
    }

    @Test
    public void testDoGetNullContextPath() throws ServletException, IOException {
        when(request.getContextPath()).thenReturn(null);
        assertThrows(NullPointerException.class, () -> servlet.doGet(request, response));
    }

    @Test
    public void testDoPost() throws ServletException, IOException {
        servlet.doPost(request, response);
        assertEquals("Served at: /path", response.getWriter().toString());
    }

    @Test
    public void testDoPostNullRequest() throws ServletException, IOException {
        when(request.getContextPath()).thenReturn("/path");
        assertThrows(NullPointerException.class, () -> servlet.doPost(null, response));
    }
}