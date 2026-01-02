package animals;

import data.ColorData;

public abstract class AbsAnimals {
    // Свойства: name, age, weight, color
    private String name;
    private Integer age;
    private Integer weight;
    private ColorData colorData = null;

    // Методы:Getter and Setter для наших свойств
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Integer getWeight() {
        return weight;
    }

    public void setWeight(Integer weight) {
        this.weight = weight;
    }

    public ColorData getColorData() {return colorData;}

    public void setColorData(ColorData colorData) {this.colorData = colorData;}

    // Say (Вывод на экран: «Я говорю»)
    public void say() {
        System.out.println("Я говорю");
    }

    // Go (Вывод на экран: «Я иду»)
    public void go() {
        System.out.println("Я иду");
    }

    // Drink (Вывод на экран: «Я пью»)
    public void drink() {
        System.out.println("Я пью");
    }

    // Eat (Вывод на экран: «Я ем»).
    public void eat() {
        System.out.println("Я ем");
    }

    public String toString() {
        return String.format("Привет! Меня зовут %s, мне %d %s, я вешу - %.1f кг, мой цвет - %s",
                name, age, ageWord(), weight, colorData.getName());
    }

    private String ageWord(){
        int ost = age % 10;  // Вычисляем остаток при делении на 10

        if(age>=11 && age<=14) {
            return "лет";
        }
        if(ost==1){
            return "год";
            }
        if(ost>=2 && ost<=4){
            return "года";
        }
        return "лет";
    }
}
