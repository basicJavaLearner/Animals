package factory;

public enum AnimalTypeData {
    CAT("Кошка"),
    DOG("собачка"),
    DUCK("утка");

    private String name;

    AnimalTypeData(String name){
        this.name = name;
    }

    public String getName() {
        return name;
}
}
