package com.example.demo;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class WebsiteApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void contextLoads() {
        
    }

    @Test
    void testHomePageLoads() throws Exception {
        mockMvc.perform(get("/"))
               .andExpect(status().isOk())
               .andExpect(view().name("home"));
    }

    @Test
    void testGetQuestionLoadsFirstQuestion() throws Exception {
        MockHttpSession session = new MockHttpSession();

        mockMvc.perform(get("/").session(session))
               .andExpect(status().isOk());

        mockMvc.perform(get("/get_question").session(session))
               .andExpect(status().isOk())
               .andExpect(view().name("question"))
               .andExpect(model().attributeExists("myString"));
    }

    @Test
    void testSubmitAnswerUpdatesScoreAndAdvances() throws Exception {
        MockHttpSession session = new MockHttpSession();
   
        mockMvc.perform(get("/").session(session));
        mockMvc.perform(get("/get_question").session(session));

        mockMvc.perform(post("/get_question")
                .session(session)
                .param("answer", "true"))
               .andExpect(status().isOk())
               .andExpect(view().name("question"))
               .andExpect(model().attribute("currentScore", 1))
               .andExpect(model().attribute("feedback", "Correct!"));
    }
}