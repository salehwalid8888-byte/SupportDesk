/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package supportdesk.model;
/**
 *
 * @author saleh
 */
public abstract class SupportAgent extends User implements Supportable {

    public SupportAgent(int id, String name, String email) {
        super(id, name, email);
    }

    public abstract String getRole();
}