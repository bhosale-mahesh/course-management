package com.mb.controller;

import com.mb.dto.request.InstructorRequest;
import com.mb.dto.response.InstructorResponse;
import com.mb.service.InstructorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(InstructorController.class)
class InstructorControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    InstructorService instructorService;

    private static final String INSTRUCTOR_URL = "/v1/api/instructors";

    private List<InstructorResponse> getInstructorsList() {
        return List.of();
    }

    private static InstructorResponse getInstructorResponse() {
        return InstructorResponse.builder()
                .id(3L)
                .name("Remus Lupin")
                .email("lupin@hogwarts.edu.in")
                .build();
    }

    private Page<InstructorResponse> getInstructors() {
        List<InstructorResponse> instructors = getInstructorsList();
        return new PageImpl<>(
                instructors,
                PageRequest.of(0, 10),
                instructors.size()
        );
    }

    @Test
    void getAllInstructors() throws Exception {
        when(instructorService.getAllInstructors(any(Pageable.class)))
                .thenReturn(getInstructors());

        mockMvc.perform(MockMvcRequestBuilders.get(INSTRUCTOR_URL)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    void saveInstructor() throws Exception {
        when(instructorService.saveInstructor(any(InstructorRequest.class)))
                .thenReturn(getInstructorResponse());

        mockMvc.perform(MockMvcRequestBuilders.post(INSTRUCTOR_URL)
                        .content(new ObjectMapper().writeValueAsBytes(
                                new InstructorRequest("Remus Lupin"
                                        , "lupin@hogwarts.edu.in")
                        ))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated());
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
