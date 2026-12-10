package practica6;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class files {

    private static final String DEFAULT_FILE_NAME = "practica.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        run(scanner);
    }

    public static void run(Scanner scanner) {
        System.out.print("Введите имя файла (или нажмите Enter для \"" + DEFAULT_FILE_NAME + "\"): ");
        String inputFileName = scanner.nextLine().trim();
        String fileName = inputFileName.isEmpty() ? DEFAULT_FILE_NAME : inputFileName;

        boolean running = true;
        while (running) {
            printMenu(fileName);
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.println("Задание 1: Запись в файл");
                    writeToFile(fileName, readMultilineInput(scanner), false);
                    break;
                case "2":
                    System.out.println("Задание 2: Вывод содержимого файла");
                    readFromFile(fileName);
                    break;
                case "3":
                    System.out.println("Задание 3: Замена информации в файле");
                    writeToFile(fileName, readMultilineInput(scanner), false);
                    break;
                case "4":
                    System.out.println("Задание 4: Добавление текста в конец файла");
                    writeToFile(fileName, readMultilineInput(scanner), true);
                    break;
                case "0":
                    running = false;
                    System.out.println("Завершение работы с файлами.");
                    break;
                default:
                    System.out.println("Неизвестная команда. Выберите пункт от 0 до 4.");
            }
        }
    }

    private static void printMenu(String fileName) {
        System.out.println("\nРабота с файлом: " + fileName);
        System.out.println("1. Записать в файл информацию с клавиатуры");
        System.out.println("2. Вывести информацию из файла на экран");
        System.out.println("3. Заменить информацию в файле новой информацией с клавиатуры");
        System.out.println("4. Добавить текст в конец файла");
        System.out.println("0. Выход");
        System.out.print("Ваш выбор: ");
    }

    private static String readMultilineInput(Scanner scanner) {
        System.out.println("Введите текст (для завершения ввода введите строку END):");
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = scanner.nextLine();
            if ("END".equals(line)) {
                break;
            }
            sb.append(line).append(System.lineSeparator());
        }
        return sb.toString();
    }

    public static void writeToFile(String fileName, String text, boolean append) {
        try (FileWriter writer = new FileWriter(fileName, StandardCharsets.UTF_8, append)) {
            writer.write(text);
            writer.flush();
            System.out.println(append
                    ? "Текст успешно добавлен в конец файла \"" + fileName + "\"."
                    : "Информация успешно записана в файл \"" + fileName + "\".");
        } catch (IOException ex) {
            System.err.println("Ошибка при записи в файл: " + ex.getMessage());
        }
    }

    public static void readFromFile(String fileName) {
        try (FileReader fileReader = new FileReader(fileName, StandardCharsets.UTF_8);
             BufferedReader bufferedReader = new BufferedReader(fileReader)) {
            String line;
            boolean hasContent = false;
            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
                hasContent = true;
            }
            if (!hasContent) {
                System.out.println("(Файл пуст)");
            }
        } catch (IOException ex) {
            System.err.println("Ошибка при чтении файла: " + ex.getMessage());
        }
    }
}
