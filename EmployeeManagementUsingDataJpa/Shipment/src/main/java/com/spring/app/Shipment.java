package com.spring.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype") // new Shipment each time
public class Shipment {

    private String shipmentId;

    @Autowired
    private Item item; // because Item is prototype, each Shipment gets a fresh Item

    private String deliveryStatus;

    public String getShipmentId() { return shipmentId; }
    public void setShipmentId(String shipmentId) { this.shipmentId = shipmentId; }

    public Item getItem() { return item; }
    public void setItem(Item item) { this.item = item; }

    public String getDeliveryStatus() { return deliveryStatus; }
    public void setDeliveryStatus(String deliveryStatus) { this.deliveryStatus = deliveryStatus; }
}
