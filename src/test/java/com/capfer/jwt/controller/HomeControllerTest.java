package com.capfer.jwt.controller;

import com.capfer.jwt.config.SecurityConf;
import com.capfer.jwt.service.TokenService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MvcResult;

import static org.junit.jupiter.api.Assertions.*;

@WebMvcTest(value = {HomeController.class, AuthController.class})
@Import({SecurityConf.class, TokenService.class})
class HomeControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Test
    void tokenWhenAnonymousThenStatusIsUnauthorized() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void tokenWithBasicThenGetToken() {
        try {
            MvcResult result = mockMvc.perform(post("/token")
                            .with(httpBasic("admin", "password")))
                    .andExpect(status().isOk())
                    .andReturn();

            //assertThat(result.getResponse().getContentAsString()).isNotEmpty();

            String token = result.getResponse().getContentAsString();
            assertThat(token).isNotBlank();

        } catch (Exception e) {
            fail(e);
        }
    }

    @Test
    void rootWhenUnauthenticatedThen401() throws Exception {
        this.mockMvc.perform(get("/")).andExpect(status().isUnauthorized());
    }

    @Test
    public void rootWithBasicStatusIsUnauthorized() throws Exception {
        this.mockMvc.perform(get("/")
                .with(httpBasic("admin", "wrongpassword")))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser
    public void rootWithMockUserStatusIsOK() throws Exception {
        this.mockMvc.perform(get("/"))
                .andExpect(status().isOk());
    }
}