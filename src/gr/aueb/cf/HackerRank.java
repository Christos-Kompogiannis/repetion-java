package gr.aueb.cf;

import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Για αρχη θα κανω εξασκηση στα files εδω για να βγουν οι ασκησεις στο hackerrank
 */
public class HackerRank {

    public static void main(String[] args) {

        Path file = Path.of("C:/tmp/students.txt");
        String content = null;

        try {
            content = Files.readString(file);
        } catch (IOException e) {
            System.out.println("Error" + e.getMessage());
        }
        System.out.println(content);

    }
}