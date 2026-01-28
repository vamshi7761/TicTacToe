package com.tictactoe.tictactor.Util;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Collectors;

public class InputUtil {


    public static <T> List<T> promptList(Scanner scanner, String prompt, Function<String, T> mapper) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) return Collections.emptyList();
            String line = scanner.nextLine().trim();

            if (line.equalsIgnoreCase("CANCEL")) return null;
            if (line.isEmpty()) {
                System.err.println("No input detected. Please enter comma-separated values (or type CANCEL).");
                continue;
            }

                List<T> result = Arrays.stream(line.split(","))
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .map(mapper)
                        .collect(Collectors.toList());
                return result;
        }
    }


    public static String promptString(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            if (line == null) continue;
            line = line.trim();
            if (line.equalsIgnoreCase("CANCEL")) return null;
            if (!line.isEmpty()) return line;
            System.err.println("Value cannot be empty. Try again (or type CANCEL).");
        }
    }


    public static Integer promptInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            if (line == null) continue;
            line = line.trim();
            if (line.equalsIgnoreCase("CANCEL")) return null;
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.err.println("Please enter a valid integer (or type CANCEL).");
            }
        }
    }

    public static <E extends Enum<E>> E promptEnum(Scanner scanner, String prompt, Class<E> enumClass) {
        String allowed = Arrays.stream(enumClass.getEnumConstants())
                .map(e -> e.name())
                .collect(Collectors.joining(", "));
        while (true) {
            System.out.print(prompt + " [" + allowed + "]: ");
            String line = scanner.nextLine();
            if (line == null) continue;
            line = line.trim();
            if (line.equalsIgnoreCase("CANCEL")) return null;

            try {
                return Enum.valueOf(enumClass, line.toUpperCase());
            } catch (IllegalArgumentException e) {
                System.err.println("Invalid value. Allowed: " + allowed + " (or type CANCEL).");
            }
        }
    }


}
