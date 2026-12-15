/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package supportdesk.service;
/**
 *
 * @author saleh
 */

import java.util.ArrayList;
import java.util.HashMap;
import supportdesk.model.*;


public class SupportDeskService {

    private ArrayList<Ticket> tickets;
    private ArrayList<Equipment> equipmentList;
    private ArrayList<Invoice> invoices;
    private HashMap<Integer, User> users;

    private int nextTicketId = 1;

    public SupportDeskService() {
        tickets = new ArrayList<Ticket>();
        equipmentList = new ArrayList<Equipment>();
        invoices = new ArrayList<Invoice>();
        users = new HashMap<Integer, User>();
    }

    public void addUser(User user) {
        users.put(user.getId(), user);
    }

    public void createTicket(String title, String description,
            String priority, Customer customer)
            throws InvalidTicketException {

        if (title == null || title.trim().isEmpty()) {
            throw new InvalidTicketException("Ticket title is required.");
        }

        if (customer == null) {
            throw new InvalidTicketException("A customer is required.");
        }

        Ticket ticket = new Ticket(nextTicketId, title,
                description, priority, customer);

        tickets.add(ticket);
        nextTicketId++;
    }

    public Ticket findTicket(int ticketId)
            throws TicketNotFoundException {

        for (Ticket ticket : tickets) {
            if (ticket.getTicketId() == ticketId) {
                return ticket;
            }
        }

        throw new TicketNotFoundException(
                "Ticket " + ticketId + " was not found.");
    }

    public void assignTicket(int ticketId, Technician technician)
            throws TicketNotFoundException {

        Ticket ticket = findTicket(ticketId);
        ticket.setTechnician(technician);
    }

    public void updateTicketStatus(int ticketId, String status)
            throws TicketNotFoundException {

        Ticket ticket = findTicket(ticketId);
        ticket.setStatus(status);
    }

    public void addEquipment(Equipment equipment) {
        equipmentList.add(equipment);
    }

    public void addInvoice(Invoice invoice) {
        invoices.add(invoice);
    }

    public ArrayList<Ticket> getTickets() {
        return tickets;
    }

    public ArrayList<Equipment> getEquipmentList() {
        return equipmentList;
    }

    public ArrayList<Invoice> getInvoices() {
        return invoices;
    }

    public HashMap<Integer, User> getUsers() {
        return users;
    }
    
    public void restoreTickets(ArrayList<Ticket> savedTickets) {
    tickets = savedTickets;
    nextTicketId = 1;

    for (Ticket ticket : tickets) {
        if (ticket.getTicketId() >= nextTicketId) {
            nextTicketId = ticket.getTicketId() + 1;
        }
    }
}
}