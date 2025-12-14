package com.sweetshop.controller;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sweetshop.model.Sweet;
import com.sweetshop.service.SweetService;

import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;

@WebMvcTest(SweetController.class)
@AutoConfigureMockMvc(addFilters = false)
public class SweetControllerTest 
{
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private SweetService sweetService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldCreateSweet() throws Exception {
        Sweet input = new Sweet(null, "ladoo", "indian", 10.0, 50);
        Sweet saved = new Sweet(1L, "ladoo", "indian", 10.0, 50);

        when(sweetService.addSweet(input)).thenReturn(saved);

        mockMvc.perform(post("/api/sweets")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isCreated());
    }
    
    @Test
    void shouldReturnAllSweets() throws Exception {

        List<Sweet> sweets = List.of(
                new Sweet(1L, "ladoo", "indian", 10.0, 50),
                new Sweet(2L, "barfi", "indian", 15.0, 30)
        );

        when(sweetService.getAllSweets()).thenReturn(sweets);

        mockMvc.perform(get("/api/sweets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2))
                .andExpect(jsonPath("$[0].name").value("ladoo"));
    }
    
    @Test
    void shouldSearchSweetsByName() throws Exception 
    {

        List<Sweet> sweets = List.of(
                new Sweet(1L, "ladoo", "indian", 10.0, 50)
        );

        when(sweetService.searchSweets("ladoo", null, null, null))
                .thenReturn(sweets);

        mockMvc.perform(get("/api/sweets/search")
                .param("name", "ladoo"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[0].name").value("ladoo"));
    }
    
    @Test
    void shouldDeleteSweetById() throws Exception 
    {
        Long sweetId = 1L;
        // service method does nothing, just verifies call
        doNothing().when(sweetService).deleteSweetById(sweetId);

        mockMvc.perform(delete("/api/sweets/{id}", sweetId))
                .andExpect(status().isNoContent());
    }
    @Test
    void shouldUpdateSweetDeatils() throws JsonProcessingException, Exception
    {
    	Long sweetId=1L;
    	
    	Sweet input=new Sweet(null, "kajukatli","indian",20.0, 40);
    	Sweet updated=new Sweet(1L, "kajukatli","indian",20.0, 40);
    	
    	when(sweetService.updateSweet(sweetId, input)).thenReturn(updated);

        mockMvc.perform(put("/api/sweets/{id}", sweetId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("kajukatli"))
                .andExpect(jsonPath("$.price").value(20.0));
    }
    
    @Test
    void shouldPurchaseSweet() throws Exception 
    {
        Long sweetId = 1L;
        Sweet updated = new Sweet(1L, "ladoo", "indian", 10.0, 45);

        when(sweetService.purchaseSweet(sweetId, 5)).thenReturn(updated);

        mockMvc.perform(post("/api/sweets/{id}/purchase", sweetId)
                .param("quantity", "5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.quantity").value(45));
    }

    @Test
    void shouldRestockSweet() throws Exception 
    {
        Long sweetId = 1L;
        Sweet updated = new Sweet(1L, "ladoo", "indian", 10.0, 60);

        when(sweetService.restockSweet(sweetId, 10)).thenReturn(updated);

        mockMvc.perform(post("/api/sweets/{id}/restock", sweetId)
                .param("quantity", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.quantity").value(60));
    }


}
