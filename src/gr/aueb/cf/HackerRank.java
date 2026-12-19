package gr.aueb.cf;

import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Για αρχη θα κανω εξασκηση στα files εδω για να βγουν οι ασκησεις στο hackerrank
 */

interface MathOperation{
    int calculate(int a, int b);
}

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

        //Trying out LAMBDA EXPRESSIONS
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(8);
        numbers.add(6);
        numbers.add(10);
        numbers.add(3);

        for (int n : numbers) System.out.println(n);
        numbers.forEach(n -> System.out.println(n));

        MathOperation add = (a, b) ->a + b;
        MathOperation multiply = (a, b) -> a * b;
        System.out.println(add.calculate(3, 6));
    }
}