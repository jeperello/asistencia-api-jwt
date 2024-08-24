package com.gestion.asistencia.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gestion.asistencia.dto.UserDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import static org.hamcrest.Matchers.hasSize;
import static org.hibernate.Hibernate.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup;

@SpringBootTest
@AutoConfigureMockMvc
class UserControllerTest {
    private final String url_base = "/admin/user";
    @Autowired
    private UserController userController;

    @Autowired
    private MockMvc mockMvc;

    @BeforeEach
    public void setup() {
        this.mockMvc = standaloneSetup(userController)
                .build();
    }

    @Test
    @WithMockUser(username="admin", roles={"USER","ADMIN"})
    void getAllUserOk() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get(url_base)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                // Lo puedo usar para ver bien la respuesta
                //.andExpect(MockMvcResultMatchers.jsonPath("$.dni").exists());
                // TODO se deberia agregar que contiene el objeto DTO que retorna la lista
                .andExpect(jsonPath("$[0].dni").exists())
                // DATA from https://mkyong.com/spring-boot/testing-json-in-spring-boot/
                // TODO tambien mostrar que no deberia traer el dto contra la entity
                .andExpect(jsonPath("$.bookName").doesNotExist())
                .andExpect(jsonPath("$", hasSize(4)));
    }

    // el standAlone me hizo perder la inautorizacin del usuario
//    @Test
//    void getAllUserUnauthorized() throws Exception {
//        mockMvc.perform(MockMvcRequestBuilders.get(url_base)
//                        .contentType(MediaType.APPLICATION_JSON))
//                .andExpect(status().isUnauthorized());
//    }

    // EXAMPLE FOR
    // https://howtodoinjava.com/spring-boot2/testing/spring-boot-mockmvc-example/
    @Test
    void createUser() throws Exception {
        mockMvc.perform( MockMvcRequestBuilders
                        .post(url_base)
                        .content(asJsonString(
                                UserDto.builder()
                                        .firstName("firstName4")
                                        .lastName("lastName4")
                                        .email("email4@mail.com").dni(32595945L).build()
                        ))
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.dni").exists());
    }

    // TODO, gran candidato a util
    public static String asJsonString(final Object obj) {
        try {
            return new ObjectMapper().writeValueAsString(obj);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void getUser() {
    }

    @Test
    void updateUser() throws Exception {
        mockMvc.perform( MockMvcRequestBuilders
                        .put(url_base+"/{dni}", 31595945)
                        .content(asJsonString(
                                UserDto.builder()
                                        .firstName("firstName4")
                                        .lastName("lastName4")
                                        .email("email4@mail.com").build()
                        ))
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.firstName").value("firstName4"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.lastName").value("lastName4"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.email").value("email4@mail.com"));
    }

    @Test
    void deleteUser() {
    }
}