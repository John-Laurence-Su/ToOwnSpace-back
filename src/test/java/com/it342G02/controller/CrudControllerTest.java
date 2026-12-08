package com.it342G02.controller;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.it342G02.entity.UserEntity;
import com.it342G02.service.UserService;

class CrudControllerTest {

    @Test
    void inheritedCrudRouteReturnsConcreteEntity() throws Exception {
        UserService service = mock(UserService.class);
        when(service.getAll()).thenReturn(List.of(new UserEntity(1, "mira", "mira@example.com", "Mira", null)));
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(new UserController(service)).build();

        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].userId").value(1))
                .andExpect(jsonPath("$[0].username").value("mira"));
    }

    @Test
    void healthRoutesReturnOk() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(new HealthController()).build();

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));

        mockMvc.perform(get("/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.service").value("toownspace"));
    }
}