package com.example.demo.controller;

import com.example.demo.entity.*;
import com.example.demo.services.NoteService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(NoteController.class)
class NoteControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockBean
    NoteService service;

    @Autowired
    ObjectMapper mapper;

    @Test
    void testGetSuccess() throws Exception {
        Order order = new Order();
        order.setId(1L);

        when(service.getOrderById(1L)).thenReturn(Optional.of(order));

        mockMvc.perform(get("/order/1"))
                .andExpect(status().isOk());
    }

    @Test
    void testPostSuccess() throws Exception {
        Order order = new Order();
        order.setAddress("BLR");
        order.setOrderLines(Arrays.asList(new OrderLine()));

        when(service.addOrder(any())).thenReturn(1L);

        mockMvc.perform(post("/order")
                .contentType("application/json")
                .content(mapper.writeValueAsString(order)))
                .andExpect(status().isOk());
    }

    @Test
  void testPostFail() throws Exception {
      when(service.addOrder(any()))
              .thenThrow(new RuntimeException());

      mockMvc.perform(post("/order")
              .contentType("application/json")
              .content("{}"))
              .andExpect(status().isBadRequest());
  }
}


