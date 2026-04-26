package org.springframework.samples.petclinic.rest.controller;

import org.junit.jupiter.api.Test;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;

import static org.junit.jupiter.api.Assertions.*;

class BindingErrorsResponseTest {

    @Test
    void defaultConstructor_noErrors() {
        BindingErrorsResponse response = new BindingErrorsResponse();
        String json = response.toJSON();
        assertEquals("[]", json);
    }

    @Test
    void constructorWithNullId() {
        BindingErrorsResponse response = new BindingErrorsResponse(null);
        assertEquals("[]", response.toJSON());
    }

    @Test
    void constructorWithBodyId_addsError() {
        BindingErrorsResponse response = new BindingErrorsResponse(1);
        String json = response.toJSON();
        assertTrue(json.contains("must not be specified"));
    }

    @Test
    void constructorWithMatchingIds_noError() {
        BindingErrorsResponse response = new BindingErrorsResponse(1, 1);
        assertEquals("[]", response.toJSON());
    }

    @Test
    void constructorWithMismatchedIds_addsError() {
        BindingErrorsResponse response = new BindingErrorsResponse(1, 2);
        String json = response.toJSON();
        assertTrue(json.contains("does not match pathId"));
    }

    @Test
    void constructorWithNullPathAndNullBody() {
        BindingErrorsResponse response = new BindingErrorsResponse(null, null);
        assertEquals("[]", response.toJSON());
    }

    @Test
    void constructorWithPathAndNullBody() {
        BindingErrorsResponse response = new BindingErrorsResponse(1, null);
        assertEquals("[]", response.toJSON());
    }

    @Test
    void addAllErrors_addsFieldErrors() {
        Object target = new Object();
        BindingResult bindingResult = new BeanPropertyBindingResult(target, "owner");
        bindingResult.addError(new FieldError("owner", "firstName", null, false, null, null, "must not be empty"));
        BindingErrorsResponse response = new BindingErrorsResponse();
        response.addAllErrors(bindingResult);
        String json = response.toJSON();
        assertTrue(json.contains("firstName"));
        assertTrue(json.contains("must not be empty"));
    }

    @Test
    void toString_containsClassName() {
        BindingErrorsResponse response = new BindingErrorsResponse();
        assertTrue(response.toString().contains("BindingErrorsResponse"));
    }
}
