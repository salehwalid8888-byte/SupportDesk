/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package supportdesk;

/**
 *
 * @author saleh
 */
import javax.swing.SwingUtilities;
import supportdesk.gui.SupportDeskFrame;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            SupportDeskFrame frame = new SupportDeskFrame();
            frame.setVisible(true);
        });
    }
}