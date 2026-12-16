package com.rest.demo;

import com.rest.demo.controller.MyRestController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.hamcrest.Matchers.containsString;


@WebMvcTest(MyRestController.class)
public class MyRestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testGetRoot() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string("Good day!"));
    }

    @Test
    public void testSayHiBack() throws Exception {
        mockMvc.perform(post("/say-hi-back")
                .contentType(MediaType.APPLICATION_JSON)
                .param("data", "Hi_there"))
                .andExpect(status().isCreated())
                .andExpect(content().string("Echo: Hi_there"));
    }
       @Test
    public void testValidEmail() throws Exception {
        mockMvc.perform(post("/email-address-valid")
                .contentType(MediaType.APPLICATION_JSON)
                .param("email", "alan@ias.edu"))
                .andExpect(status().isCreated())
                .andExpect(content().string(containsString("Valid email address.")));
    }

    @Test
    public void testInvalidEmail() throws Exception {
        mockMvc.perform(post("/email-address-valid")
                .contentType(MediaType.APPLICATION_JSON)
                .param("email", "alan@iasedu"))
                .andExpect(status().isCreated())
                .andExpect(content().string(containsString("Invalid email address.")));
    }

    @Test
    public void testWeakPassword() throws Exception {
        mockMvc.perform(post("/password-quality")
                .contentType(MediaType.APPLICATION_JSON)
                .param("password", "abc"))
                .andExpect(status().isCreated())
                .andExpect(content().string(containsString("Weak")));
    }
    
    @Test
    public void testStrongPassword() throws Exception {
        mockMvc.perform(post("/password-quality")
                .contentType(MediaType.APPLICATION_JSON)
                .param("password", "StrongPass123!"))
                .andExpect(status().isCreated())
                .andExpect(content().string(containsString("Strong")));
    }
}