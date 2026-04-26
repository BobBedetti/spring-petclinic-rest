package org.springframework.samples.petclinic.util;

import org.aspectj.lang.ProceedingJoinPoint;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CallMonitoringAspectTest {

    private CallMonitoringAspect aspect;

    @Mock
    private ProceedingJoinPoint joinPoint;

    @BeforeEach
    void setUp() {
        aspect = new CallMonitoringAspect();
    }

    @Test
    void enabledByDefault() {
        assertTrue(aspect.isEnabled());
    }

    @Test
    void setEnabled() {
        aspect.setEnabled(false);
        assertFalse(aspect.isEnabled());
    }

    @Test
    void callCount_initiallyZero() {
        assertEquals(0, aspect.getCallCount());
    }

    @Test
    void callTime_zeroWhenNoCall() {
        assertEquals(0, aspect.getCallTime());
    }

    @Test
    void invoke_enabled_incrementsCount() throws Throwable {
        when(joinPoint.proceed()).thenReturn("result");
        when(joinPoint.toShortString()).thenReturn("execution(test)");
        Object result = aspect.invoke(joinPoint);
        assertEquals("result", result);
        assertEquals(1, aspect.getCallCount());
        assertTrue(aspect.getCallTime() >= 0);
    }

    @Test
    void invoke_disabled_delegates() throws Throwable {
        aspect.setEnabled(false);
        when(joinPoint.proceed()).thenReturn("result");
        Object result = aspect.invoke(joinPoint);
        assertEquals("result", result);
        assertEquals(0, aspect.getCallCount());
    }

    @Test
    void reset_clearsCounters() throws Throwable {
        when(joinPoint.proceed()).thenReturn("result");
        when(joinPoint.toShortString()).thenReturn("execution(test)");
        aspect.invoke(joinPoint);
        assertEquals(1, aspect.getCallCount());
        aspect.reset();
        assertEquals(0, aspect.getCallCount());
        assertEquals(0, aspect.getCallTime());
    }

    @Test
    void invoke_enabled_throwsException() throws Throwable {
        when(joinPoint.proceed()).thenThrow(new RuntimeException("fail"));
        when(joinPoint.toShortString()).thenReturn("execution(test)");
        assertThrows(RuntimeException.class, () -> aspect.invoke(joinPoint));
        assertEquals(1, aspect.getCallCount());
    }
}
