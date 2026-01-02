package animals.pets;

import animals.AbsAnimals;

public class Cats extends AbsAnimals {

    // Переопределяем метод родительского класса для дочернего класса
    @Override
    public void say() {
        System.out.println("Мяу");
    }
}

