package gr.aueb.cf;

import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Για αρχη θα κανω εξασκηση στα files εδω για να βγουν οι ασκησεις στο hackerrank
 */
public class HackerRank {

    public static void main(String[] args) throws IOException{

        Path file = Path.of("C:/tmp/students.txt");
        String content = null;

        try {
            content = Files.readString(file);
        } catch (IOException e) {
            System.out.println("Error" + e.getMessage());
        }
        System.out.println(content);

        //Διαβαζω γραμμη γραμμη το αρχειο και σπαω τη γραμμη σε μικροτερα strings
        List<String> lines = null;
        try {
            lines = Files.readAllLines(file);
        } catch (IOException e) {
            System.out.println("Error" + e.getMessage());
        }

        for (String line : lines){
            String[] parts = line.split(" ");
            String firstName = parts[0];
            String lastName = parts[1];
            System.out.println(firstName + " " + lastName);
        }


    }
}