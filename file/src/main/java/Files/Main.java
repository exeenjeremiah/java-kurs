package Files;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        File file = new File("C:/Users/exeen/IdeaProjects/java-kurs/file/src/main/resources/note.txt");


        try {

            if (file.createNewFile()) {
                System.out.println("Utworzono plik");
            } else {
                System.out.println("Plik już istnieje");
            }

            FileWriter writer = new FileWriter(file, true);
            {
                writer.write("Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor " +
                        "incididunt ut labore et dolore magna aliqua.");

                writer.write("Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut " +
                        "aliquip ex ea commodo consequat.");
                writer.close();

                BufferedReader reader = new BufferedReader(new FileReader(file));
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
                reader.close();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}