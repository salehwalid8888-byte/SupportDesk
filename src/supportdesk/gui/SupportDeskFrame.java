/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package supportdesk.gui;

/**
 *
 * @author saleh
 */

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;

import supportdesk.model.*;
import supportdesk.service.*;
import supportdesk.storage.FileStore;

public class SupportDeskFrame extends JFrame {

    private SupportDeskService service;

    private JTextField titleField;
    private JTextField descriptionField;
    private JTextArea ticketArea;
    private JComboBox<String> priorityBox;
    private JTextField ticketIdField;

    private Customer customer;
    private Technician technician;

    private StatisticsPanel statisticsPanel;

    public SupportDeskFrame() {

        service = new SupportDeskService();

        customer = new Customer(1, "Ahmed", "ahmed@email.com");
        technician = new Technician(
                2, "Mohamed", "mohamed@email.com", "Hardware");

        service.addUser(customer);
        service.addUser(technician);

        setTitle("SupportDesk - IT Helpdesk System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        createInterface();
        loadTickets();
    }

    private void createInterface() {

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        JLabel heading = new JLabel(
                "SupportDesk - IT Helpdesk Dashboard",
                SwingConstants.CENTER);

        heading.setFont(new Font("Arial", Font.BOLD, 22));
        mainPanel.add(heading, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(0, 2, 8, 8));

        titleField = new JTextField();
        descriptionField = new JTextField();

        priorityBox = new JComboBox<>(
                new String[]{"Low", "Medium", "High"});

        ticketIdField = new JTextField();

        JButton createButton = new JButton("Create Ticket");
        JButton viewButton = new JButton("View Tickets");
        JButton assignButton = new JButton("Assign Technician");
        JButton statusButton = new JButton("Resolve Ticket");

        formPanel.add(new JLabel("Ticket Title:"));
        formPanel.add(titleField);

        formPanel.add(new JLabel("Description:"));
        formPanel.add(descriptionField);

        formPanel.add(new JLabel("Priority:"));
        formPanel.add(priorityBox);

        formPanel.add(createButton);
        formPanel.add(viewButton);

        formPanel.add(new JLabel("Ticket ID:"));
        formPanel.add(ticketIdField);

        formPanel.add(assignButton);
        formPanel.add(statusButton);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        statisticsPanel = new StatisticsPanel(service.getTickets());
        mainPanel.add(statisticsPanel, BorderLayout.EAST);

        ticketArea = new JTextArea();
        ticketArea.setEditable(false);
        ticketArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JScrollPane scrollPane = new JScrollPane(ticketArea);
        scrollPane.setPreferredSize(new Dimension(600, 200));

        mainPanel.add(scrollPane, BorderLayout.SOUTH);

        createButton.addActionListener(e -> createTicket());
        viewButton.addActionListener(e -> viewTickets());
        assignButton.addActionListener(e -> assignTechnician());
        statusButton.addActionListener(e -> resolveTicket());

        add(mainPanel);
    }

    private void createTicket() {

        try {
            String title = titleField.getText();
            String description = descriptionField.getText();
            String priority = (String) priorityBox.getSelectedItem();

            service.createTicket(
                    title, description, priority, customer);

            saveTickets();

            int ticketId = service.getTickets().get(
                    service.getTickets().size() - 1).getTicketId();

            TicketNotificationThread notification =
                    new TicketNotificationThread(ticketId, title);

            notification.start();

            JOptionPane.showMessageDialog(
                    this, "Ticket created successfully!");

            titleField.setText("");
            descriptionField.setText("");

            viewTickets();
            refreshStatistics();

        } catch (InvalidTicketException ex) {

            JOptionPane.showMessageDialog(
                    this, ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void viewTickets() {

        ticketArea.setText("");

        for (Ticket ticket : service.getTickets()) {

            ticketArea.append(
                    "ID: " + ticket.getTicketId() + "\n"
                    + "Title: " + ticket.getTitle() + "\n"
                    + "Description: " + ticket.getDescription() + "\n"
                    + "Priority: " + ticket.getPriority() + "\n"
                    + "Status: " + ticket.getStatus() + "\n"
                    + "Customer: " + ticket.getCustomer().getName() + "\n"
                    + "Technician: "
                    + (ticket.getTechnician() == null
                    ? "Not assigned"
                    : ticket.getTechnician().getName())
                    + "\n-----------------------------\n");
        }
    }

    private void assignTechnician() {

        try {
            int id = Integer.parseInt(ticketIdField.getText());

            service.assignTicket(id, technician);
            saveTickets();

            JOptionPane.showMessageDialog(
                    this, "Technician assigned successfully!");

            viewTickets();
            refreshStatistics();

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this, "Enter a valid ticket ID.");

        } catch (TicketNotFoundException ex) {

            JOptionPane.showMessageDialog(
                    this, ex.getMessage());
        }
    }

    private void resolveTicket() {

        try {
            int id = Integer.parseInt(ticketIdField.getText());

            service.updateTicketStatus(id, "Resolved");
            saveTickets();

            JOptionPane.showMessageDialog(
                    this, "Ticket resolved successfully!");

            viewTickets();
            refreshStatistics();

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this, "Enter a valid ticket ID.");

        } catch (TicketNotFoundException ex) {

            JOptionPane.showMessageDialog(
                    this, ex.getMessage());
        }
    }

    private void refreshStatistics() {
        statisticsPanel.refreshStatistics();
    }

    private void saveTickets() {

        try {
            FileStore.saveData(
                    service.getTickets(), "tickets.dat");

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(
                    this, "Error saving tickets: " + ex.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void loadTickets() {

        try {
            ArrayList<Ticket> savedTickets =
                    (ArrayList<Ticket>) FileStore.loadData("tickets.dat");

            service.restoreTickets(savedTickets);
            viewTickets();
            refreshStatistics();

        } catch (IOException ex) {
            // No saved file exists yet.

        } catch (ClassNotFoundException ex) {

            JOptionPane.showMessageDialog(
                    this, "Error loading saved tickets.");
        }
    }
}
