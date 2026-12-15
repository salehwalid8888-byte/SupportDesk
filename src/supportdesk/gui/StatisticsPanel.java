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
import java.util.ArrayList;
import supportdesk.model.Ticket;

public class StatisticsPanel extends JPanel {

    private ArrayList<Ticket> tickets;

    public StatisticsPanel(ArrayList<Ticket> tickets) {
        this.tickets = tickets;
        setPreferredSize(new Dimension(220, 200));
        setBackground(Color.WHITE);
    }

    public void refreshStatistics() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int total = tickets.size();
        int open = 0;
        int resolved = 0;

        for (Ticket ticket : tickets) {
            if (ticket.getStatus().equalsIgnoreCase("Open")) {
                open++;
            } else if (ticket.getStatus().equalsIgnoreCase("Resolved")) {
                resolved++;
            }
        }

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.drawString("Ticket Statistics", 20, 30);

        g.setFont(new Font("Arial", Font.PLAIN, 15));

        g.drawString("Total Tickets: " + total, 20, 70);
        g.drawString("Open Tickets: " + open, 20, 105);
        g.drawString("Resolved Tickets: " + resolved, 20, 140);

        int barWidth = 160;

        if (total > 0) {
            g.setColor(Color.BLUE);
            g.fillRect(20, 165, barWidth * open / total, 12);

            g.setColor(Color.GREEN);
            g.fillRect(20 + barWidth * open / total, 165,
                    barWidth * resolved / total, 12);
        }
    }
}

