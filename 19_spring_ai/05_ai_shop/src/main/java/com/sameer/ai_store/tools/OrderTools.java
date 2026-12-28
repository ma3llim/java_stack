package com.sameer.ai_store.tools;

import com.sameer.ai_store.data.ShopDate;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class OrderTools {
    private final ShopDate shopData;

    public OrderTools(ShopDate shopData) {
        this.shopData = shopData;
    }

    @Tool(description = "Look up an order by its ID, for example O-1001. Returns the customer, product, price, status and delivery date.")
    public String lookupOrder(@ToolParam(description = "The order ID, for example O-1001") String orderId) {
        return shopData.findOrder(orderId)
                .map(order -> "Order %s: customer %s, %s, $%.2f, status %s, delivered on %s".formatted(
                        order.id(), order.customerId(), order.product(), order.price(), order.status(),
                        order.deliveredOn() == null ? "not delivered yet" : order.deliveredOn()))
                .orElse("No order found with ID " + orderId);
    }
}
