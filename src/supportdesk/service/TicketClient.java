/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package supportdesk.service;

import java.io.*;
import java.net.*;

/**
 *
 * @author saleh
 */
public class TicketClient {

    public static String sendMessage(String message) {

        try {
            Socket socket = new Socket("localhost", 5000);

            PrintWriter output = new PrintWriter(
                    socket.getOutputStream(), true);

            BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            output.println(message);

            String response = input.readLine();

            socket.close();

            return response;

        } catch (IOException ex) {
            return "Connection error: " + ex.getMessage();
        }
    }
}
