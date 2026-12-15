/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package supportdesk.model;
/**
 *
 * @author saleh
 */

public class Technician extends SupportAgent {

    private String specialization;

    public Technician(int id, String name, String email,
            String specialization) {

        super(id, name, email);
        this.specialization = specialization;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    @Override
    public String getRole() {
        return "Technician";
    }

    @Override
    public void handleTicket(Ticket ticket) {
        ticket.setStatus("In Progress");
    }
}