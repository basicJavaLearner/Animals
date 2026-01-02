package factory;

import animals.AbsAnimals;
import animals.birds.Ducks;
import animals.pets.Cats;
import animals.pets.Dogs;
import data.ColorData;

public class AnimalFactory {

    public AbsAnimals create(AnimalTypeData animalTypeData){
        switch (animalTypeData){
            case CAT:
                return new Cats();
            case DOG:
                return new Dogs();
            case DUCK:
                return new Ducks();
        }

        return null;
    }
}
