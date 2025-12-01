/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HYPE AMD
 */
import java.io.*;

public class FileIOExample {
    public static void main(String[] args) {

        // 1. CREATE AND WRITE TO FILE
        try {
            FileWriter writer = new FileWriter("data.txt");
            writer.write("Hello! This is a sample text written into data.txt.\n");
            writer.write("File I/O with exception handling example.");
            writer.close();
            System.out.println("File 'data.txt' created and text written successfully.");
        } 
        catch (IOException e) {
            System.out.println("Error while writing to the file: " + e.getMessage());
        }

        // 2. READ CONTENTS OF FILE
        try {
            FileReader reader = new FileReader("data.txt");
            BufferedReader br = new BufferedReader(reader);

            System.out.println("\nContents of data.txt:");
            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();
            reader.close();
        } 
        catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } 
        catch (IOException e) {
            System.out.println("Error while reading the file: " + e.getMessage());
        }
    }
}

