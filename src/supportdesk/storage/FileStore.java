/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package supportdesk.storage;
/**
 *
 * @author saleh
 */

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

public class FileStore {

    public static void saveData(Object data, String fileName)
            throws IOException {

        ObjectOutputStream output =
                new ObjectOutputStream(
                        new FileOutputStream(fileName));

        output.writeObject(data);
        output.close();
    }

    public static Object loadData(String fileName)
            throws IOException, ClassNotFoundException {

        ObjectInputStream input =
                new ObjectInputStream(
                        new FileInputStream(fileName));

        Object data = input.readObject();
        input.close();

        return data;
    }
}
