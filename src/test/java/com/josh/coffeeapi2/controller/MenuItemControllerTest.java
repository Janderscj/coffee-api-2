package com.josh.coffeeapi2.controller;

import static org.mockito.Answers.valueOf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import com.josh.coffeeapi2.model.MenuItem;
import com.josh.coffeeapi2.repository.MenuItemRepository;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class MenuItemControllerTest {

    @Autowired
    private MenuItemRepository menuItemRepository;

    private MenuItem savedItem;

    @Autowired
    private MockMvc mockMvc;

    @BeforeEach
    void setup() {
        MenuItem item = new MenuItem();
        item.setName("Coffee");
        item.setPrice(BigDecimal.valueOf(2.55));
        item.setCategory("hot");
        savedItem = menuItemRepository.save(item);

    }

    @Test
    void getAllMenuItemsReturns200() throws Exception {
        mockMvc.perform(get("/api/menu"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Coffee"));
    }

    @Test
    void getMenuItemByIdReturns200AndMenuItem() throws Exception {
        mockMvc.perform(get("/api/menu/{id}", savedItem.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Coffee"));
    }

    @Test
    void getMissingItemByIdReturns404() throws Exception {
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

    @Test
    void updateMenuItemReturns200AndUpdatedPrice() throws Exception {
        String json = """
                {"name":"Coffee","price":2.25,"category":"hot"}
                """;

        mockMvc.perform(put("/api/menu/{id}", savedItem.getId())
                .contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.price").value(2.25));
    }

    @Test
    void updateMenuItemWithInvalidBodyReturns400() throws Exception {
        String json = """
                {"name":"","price":2.25,"category":""}
                """;

        mockMvc.perform(put("/api/menu/{id}", savedItem.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest());
    }

    @Test
    void deleteMenuItemThatDoesntExistReturns404() throws Exception {
        mockMvc.perform(delete("/api/menu/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteItemReturns204AndDeletesIt() throws Exception {
        mockMvc.perform(delete("/api/menu/{id}", savedItem.getId()))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/menu/{id}", savedItem.getId()))
                .andExpect(status().isNotFound());
    }

    @Test
    void updateMenuItemThatDoesntExistReturns404() throws Exception {
        String json = """
                {"name":"Coffee","price":2.25,"category":"hot"}
                """;

        mockMvc.perform(put("/api/menu/999")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isNotFound());
    }

}
