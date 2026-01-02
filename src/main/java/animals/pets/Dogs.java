package animals.pets;

import animals.AbsAnimals;

public class Dogs extends AbsAnimals {

    // Переопределяем метод родительского класса для дочернего класса
    @Override
    public void say() {
        System.out.println("Гав");
    }

}

