package co.istad.exception;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
public class DenoTryWithResource {
    public static void main(String[] args) throws IOException {
        try ( BufferedReader br = new BufferedReader(
                new FileReader("src/co/istad/exception/data.txt")))
              {
            br.lines().forEach(line -> System.out.println(line));
        } catch (IOException e) {
            System.out.println("File not found: "+ e.getMessage());

        }
    }
}
