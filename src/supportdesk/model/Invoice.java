/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package supportdesk.model;
/**
 *
 * @author saleh
 */

public class Invoice {

    private int invoiceId;
    private Ticket ticket;
    private double amount;
    private String paymentMethod;
    private String paymentStatus;

    public Invoice(int invoiceId, Ticket ticket, double amount,
            String paymentMethod) {

        this.invoiceId = invoiceId;
        this.ticket = ticket;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = "Unpaid";
    }

    public int getInvoiceId() {
        return invoiceId;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
}
