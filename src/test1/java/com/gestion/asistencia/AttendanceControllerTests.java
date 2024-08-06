package com.gestion.asistencia;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AttendanceControllerTests {
	@Autowired
	private MockMvc mockMvc;


	@Test
	@WithMockUser("student")
	public void GetAllAttendanceListStatusOK() throws Exception{
		mockMvc.perform(MockMvcRequestBuilders.get("/attendance")
				.contentType(MediaType.APPLICATION_JSON))
				.andExpect(status().isOk())
				.andExpect(MockMvcResultMatchers
						.content()
						.contentTypeCompatibleWith(MediaType.APPLICATION_JSON));
	}

	@Test
	@WithMockUser("student")
	void shouldReturnAdminViewAlternative() throws Exception {
		this.mockMvc.perform(MockMvcRequestBuilders.get("/attendance"))
				.andExpect(status().is(200));
	}

}
