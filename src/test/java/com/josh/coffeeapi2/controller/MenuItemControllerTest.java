package com.josh.coffeeapi2.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class MenuItemControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getMissingItemReturns404() throws Exception {
        mockMvc.perform(get("/api/menu/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Menu item 999 not found"));
    }

    @Test
    void createNewItemReturns201() throws Exception {
        String json = """
                {"name":"Lemonade","price":2.99,"category":"cold"}
                """;

        mockMvc.perform(post("/api/menu")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Lemonade"));
    }

    @Test
    void createMenuItemWithBlankNameReturns400() throws Exception {
        String json = """
                {"name":"","price":2.99,"category":"cold"}
                """;

        mockMvc.perform(post("/api/menu")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.name").value("must not be blank"));
    }
}
