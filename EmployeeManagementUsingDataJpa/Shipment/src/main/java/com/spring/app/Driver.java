package com.spring.app;

import java.util.Scanner;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(ApplicationConfig.class);

        Scanner sc = new Scanner(System.in);

        // Shipment 1
        System.out.println("Shipment Details1");
        System.out.println("Enter the Item Name");
        String itemName1 = sc.nextLine();

        System.out.println("Enter the Item Price");
        double price1 = Double.parseDouble(sc.nextLine().trim());

        System.out.println("Enter the ShipmentId");
        String shipmentId1 = sc.nextLine();

        System.out.println("Enter the Delivery Status");
        String status1 = sc.nextLine();

        Shipment s1 = context.getBean(Shipment.class); // prototype instance
        s1.setShipmentId(shipmentId1);
        s1.getItem().setItemName(itemName1);
        s1.getItem().setPrice(price1);
        s1.setDeliveryStatus(status1);

        // Shipment 2
        System.out.println("Shipment Details2");
        System.out.println("Enter the Item Name");
        String itemName2 = sc.nextLine();

        System.out.println("Enter the Item Price");
        double price2 = Double.parseDouble(sc.nextLine().trim());

        System.out.println("Enter the ShipmentId");
        String shipmentId2 = sc.nextLine();

        System.out.println("Enter the Delivery Status");
        String status2 = sc.nextLine();

        Shipment s2 = context.getBean(Shipment.class); // another prototype instance
        s2.setShipmentId(shipmentId2);
        s2.getItem().setItemName(itemName2);
        s2.getItem().setPrice(price2);
        s2.setDeliveryStatus(status2);

        // Output (must match expected format)
        System.out.println("Delivery status of shipment ID: " + s1.getShipmentId() + " is " + s1.getDeliveryStatus());
        System.out.println("Delivery status of shipment ID: " + s2.getShipmentId() + " is " + s2.getDeliveryStatus());

        sc.close();
        context.close();
    }
}
