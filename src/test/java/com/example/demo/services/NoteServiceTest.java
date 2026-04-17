package com.example.demo.services;

import com.example.demo.entity.Order;
import com.example.demo.entity.OrderLine;
import com.example.demo.repository.Order1Repository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NoteServiceTest {

    @Mock
    private Order1Repository order1Repository;

    @InjectMocks
    private NoteService noteService;

    // 1. Missing Item Name
    @Test
    void testMissingItemName() {

        Order order = new Order();

        OrderLine line = new OrderLine();
        line.setItem(""); // invalid
        line.setPrice(100);
        line.setQuantity(1);

        ArrayList<OrderLine> list = new ArrayList<>();
        list.add(line);
        order.setOrderLines(list);

        assertThrows(RuntimeException.class, () -> {
            noteService.addOrder(order);
        });
    }

    // 2. Price >= 0
    @Test
    void testNegativePrice() {
        Order order = new Order();
        OrderLine line = new OrderLine();
        line.setItem("Keyboard");
        line.setPrice(-10);
        line.setQuantity(1);

        ArrayList<OrderLine> list = new ArrayList<>();
        list.add(line);
        order.setOrderLines(list);

        assertThrows(RuntimeException.class, () -> {
            noteService.addOrder(order);
        });
    }

    // 3. Invalid Address
    @Test
    void testInvalidAddress() {

        Order order = new Order();
        order.setAddress(""); // invalid
        order.setOrderLines(new ArrayList<>());
        assertThrows(RuntimeException.class, () -> {
            noteService.addOrder(order);
        });
    }
    
   // 4. Zero OrerLines
    @Test
    void testZeroOrderLines() {

        Order order = new Order();
        order.setOrderLines(new ArrayList<>());

        assertThrows(RuntimeException.class, () -> {
            noteService.addOrder(order);
        });
    }

    // 5. Quantity >= 1
    @Test	
    void testInvalidQuantity() {

        Order order = new Order();
        OrderLine line = new OrderLine();
        line.setItem("Mouse");
        line.setPrice(100);
        line.setQuantity(0); // invalid

        ArrayList<OrderLine> list = new ArrayList<>();
        list.add(line);
        order.setOrderLines(list);

        assertThrows(RuntimeException.class, () -> {
            noteService.addOrder(order);
        });
    }
}
   

