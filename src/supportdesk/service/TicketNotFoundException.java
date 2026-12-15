/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package supportdesk.service;

/**
 *
 * @author saleh
 */
public class TicketNotFoundException extends Exception {

    public TicketNotFoundException(String message) {
        super(message);
    }
}