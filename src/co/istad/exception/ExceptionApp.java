package co.istad.exception;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;


public class ExceptionApp {
    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            while (true) {
                try {
                    System.out.print("Enter option (1, 2, or 0 to exit): ");
                    int op = Integer.parseInt(scanner.nextLine());

                    if (op == 0) {
                        System.out.println("👋 Exit program");
                        break;
                    }

                    Path path;

                    switch (op) {
                        case 1 -> path = Paths.get("src/co/istad/exception/data.txt");
                        case 2 -> path = Paths.get("src/co/istad/exception/data1.txt");
                        default -> {
                            throw new IllegalStateException("❌ Invalid menu option!");
                        }
                    }

                    String data = Files.readString(path);
                    System.out.println("Data is " + data);
                } catch (IOException | NumberFormatException | IllegalStateException e) {
                    System.out.println(e.getClass().getSimpleName() + " : " + e.getMessage());
                }finally {
                    System.out.println("i am finally block!");
                }
            }
        }
    }

