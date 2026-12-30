package com.example.demo.event.listener;

import com.example.demo.event.event.OrderCreatedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class InventoryListener {

    @EventListener
    public void updateInventory(
            OrderCreatedEvent event) {

        System.out.println(
                "InventoryListener: Updating inventory"
        );

        System.out.println(
                "Product: " + event.productName()
        );

        System.out.println(
                "Quantity: " + event.quantity()
        );

        System.out.println(
                "Inventory updated successfully"
        );
    }
}