package org.springframework.samples.petclinic.rest.advice;

import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExceptionControllerAdviceTest {

    private ExceptionControllerAdvice advice;

    @Mock
    private HttpServletRequest request;

    @BeforeEach
    void setUp() {
        advice = new ExceptionControllerAdvice();
        lenient().when(request.getRequestURL()).thenReturn(new StringBuffer("http://localhost/api/test"));
        lenient().when(request.getMethod()).thenReturn("GET");
        lenient().when(request.getRequestURI()).thenReturn("/api/test");
    }

    @Test
    void handleGeneralException_returns500() {
        ResponseEntity<ProblemDetail> response = advice.handleGeneralException(
            new RuntimeException("test error"), request);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("RuntimeException", response.getBody().getTitle());
    }

    @Test
    void handleDataIntegrityViolation_returns404() {
        ResponseEntity<ProblemDetail> response = advice.handleDataIntegrityViolationException(
            new DataIntegrityViolationException("constraint"), request);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    @Test
    void handleMethodArgumentNotValid_withErrors() throws Exception {
        Object target = new Object();
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(target, "owner");
        bindingResult.addError(new FieldError("owner", "firstName", null, false, null, null, "must not be empty"));
        MethodArgumentNotValidException ex = new MethodArgumentNotValidException(null, bindingResult);

        ResponseEntity<ProblemDetail> response = advice.handleMethodArgumentNotValidException(ex, request);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    @Test
    void handleMethodArgumentNotValid_withoutErrors() throws Exception {
        Object target = new Object();
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(target, "owner");
        MethodArgumentNotValidException ex = new MethodArgumentNotValidException(null, bindingResult);

        ResponseEntity<ProblemDetail> response = advice.handleMethodArgumentNotValidException(ex, request);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    @Test
    void handleMethodArgumentNotValid_fieldWithNullRejectedValue() throws Exception {
        Object target = new Object();
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(target, "owner");
        bindingResult.addError(new FieldError("owner", "telephone", null, false, null, null, null));
        MethodArgumentNotValidException ex = new MethodArgumentNotValidException(null, bindingResult);

        ResponseEntity<ProblemDetail> response = advice.handleMethodArgumentNotValidException(ex, request);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }
}
