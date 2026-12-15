/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package supportdesk.service;

/**
 *
 * @author saleh
 */
import java.io.*;
import java.net.*;

public class TicketServer extends Thread {

    private ServerSocket serverSocket;

    @Override
    public void run() {

        try {
            serverSocket = new ServerSocket(5000);

            System.out.println("SupportDesk server started on port 5000.");

            while (true) {

                Socket client = serverSocket.accept();

                BufferedReader input = new BufferedReader(
                        new InputStreamReader(client.getInputStream()));

                PrintWriter output = new PrintWriter(
                        client.getOutputStream(), true);

                String message = input.readLine();

                System.out.println("Client message: " + message);

                output.println("Server received: " + message);

                client.close();
            }

        } catch (IOException ex) {
            System.out.println("Server error: " + ex.getMessage());
        }
    }
}