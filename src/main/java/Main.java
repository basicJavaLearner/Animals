import animals.AbsAnimals;
import animals.pets.Cats;
import data.ColorData;
import data.CommandsData;
import factory.AnimalFactory;
import factory.AnimalTypeData;
import tools.NumbersTools;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String... args) {
        List<AbsAnimals> animals = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);


        while (true) {
            System.out.printf("Введите одну из команд: %s\n", String.join("/", getEnumNames()));
            String CommandUser = scanner.next().toLowerCase().trim();

            boolean isCommandExist = false;
            for (CommandsData commandsData : CommandsData.values()) {
                if (commandsData.name().toLowerCase().equals(CommandUser)) {
                    isCommandExist = true;
                    break;
                }
            }

            if (!isCommandExist) {
                System.out.println("Введена неверная команда. Необходимо ввести коpрректную команду");
                continue;
            }

            switch (CommandUser) {
                case "add":
                    System.out.printf("Введите тип животного: %s\n", String.join("/", getAnimalType()));
                    String animalTypeUser = scanner.next().toLowerCase().trim();

                    boolean isAnimalExist = false;
                    for (AnimalTypeData animalTypeData : AnimalTypeData.values()) {
                        if (animalTypeData.name().toLowerCase().equals(animalTypeUser)) {
                            isAnimalExist = true;
                            break;
                        }
                    }
                    if (!isAnimalExist) {
                        System.out.println("Введён некорректный тип животного. Необходимо повторить попытку.");
                        continue;
                    }

                    AnimalFactory animalFactory = new AnimalFactory();
                    AbsAnimals animalFromFactory = animalFactory.create(AnimalTypeData.valueOf(animalTypeUser));

                    System.out.printf("Введите имя животного: %s\n");
                    String name = scanner.next();


                    System.out.printf("Введите возраст животного: %s\n");
                    String age = scanner.next();


                    System.out.printf("Введите вес животного: %s\n");
                    String weight = scanner.next();

                    System.out.printf("Введите цвет животного: %s\n", String.join("/", getColor()));
                    String animalColorUser = scanner.next().toLowerCase().trim();

                    boolean isColorExist = false;
                    for (ColorData colorData : ColorData.values()) {
                        if (colorData.name().toLowerCase().equals(animalColorUser)) {
                            isColorExist = true;
                            break;
                        }
                    }
                    if (!isColorExist) {
                        System.out.println("Введён некорректный цвет. Необходимо повторить попытку.");
                        continue;
                    }

                    break;

                case "list":
                    if (animals.isEmpty()) {
                        System.out.println("Список животных пуст!");
                    } else {
                        // Работаем со списком
                        for (AbsAnimals animal : animals) {
                            System.out.println(animal);
                        }
                    }
                case "exit":
                    System.out.println("Выход");
                    System.exit(0);
            }
        }
    }
            private static List<String> getEnumNames() {
                List<String> enumNames = new ArrayList<>();
                for (CommandsData commandsData : CommandsData.values()) {
                     enumNames.add(commandsData.name().toLowerCase());
                        }
                        return enumNames;
                    }

            private static List<String> getAnimalType () {
                List<String> types = new ArrayList<>();
                for (AnimalTypeData animalTypeData : AnimalTypeData.values()) {
                    types.add(animalTypeData.name());
                }
                return types;
            }

    private static List<String> getColor () {
        List<String> types = new ArrayList<>();
        for (ColorData colorData : ColorData.values()) {
            types.add(colorData.name());
        }
        return types;
    }
        }

