/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package supportdesk.model;
/**
 *
 * @author saleh
 */

import java.io.Serializable;

public class Ticket implements Serializable {

    private static final long serialVersionUID = 1L;

    // Static member shared by all Ticket objects
    public static final String DEFAULT_STATUS = "Open";

    private int ticketId;
    private String title;
    private String description;
    private String status;
    private String priority;
    private Customer customer;
    private Technician technician;

    public Ticket(int ticketId, String title, String description,
            String priority, Customer customer) {

        this.ticketId = ticketId;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.customer = customer;
        this.status = DEFAULT_STATUS;
        this.technician = null;
    }

    public int getTicketId() {
        return ticketId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public String getPriority() {
        return priority;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Technician getTechnician() {
        return technician;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setTechnician(Technician technician) {
        this.technician = technician;
    }
}