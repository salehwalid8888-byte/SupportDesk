/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package supportdesk.service;

/**
 *
 * @author saleh
 */
public class TicketNotificationThread extends Thread {

    private int ticketId;
    private String ticketTitle;

    public TicketNotificationThread(int ticketId, String ticketTitle) {
        this.ticketId = ticketId;
        this.ticketTitle = ticketTitle;
    }

    @Override
    public void run() {

        System.out.println("Notification thread started.");

        try {
            Thread.sleep(2000);

            System.out.println(
                    "NEW TICKET NOTIFICATION: Ticket #"
                    + ticketId + " - " + ticketTitle);

        } catch (InterruptedException ex) {
            System.out.println("Notification was interrupted.");
            Thread.currentThread().interrupt();
        }
    }
}