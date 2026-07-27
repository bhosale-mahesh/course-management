package com.mb.controller;

import com.mb.service.InstructorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.*;

@WebMvcTest(InstructorController.class)
class InstructorControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    InstructorService instructorService;

    private static final String INSTRUCTOR_URL = "/v1/api/instructors";

    @Test
    void getAllInstructors() {
    }

    @Test
    void saveInstructor() {
    }

    @Test
    void updateInstructor() {
    }

    @Test
    void getInstructorById() {
    }

    @Test
    void getInstructorsByName() {
    }
}