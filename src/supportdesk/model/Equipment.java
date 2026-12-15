/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package supportdesk.model;

/**
 *
 * @author saleh
 */
public class Equipment {

    private int equipmentId;
    private String name;
    private int quantity;
    private double price;

    public Equipment(int equipmentId, String name, int quantity, double price) {
        this.equipmentId = equipmentId;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public int getEquipmentId() {
        return equipmentId;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isAvailable() {
        return quantity > 0;
    }
}
