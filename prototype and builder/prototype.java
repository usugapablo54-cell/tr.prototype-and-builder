public interface AnimalPrototype {
    AnimalPrototype clone();
}

public class Dog implements AnimalPrototype {
    private String name;
    private int age;

    public Dog(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public AnimalPrototype clone() {
        return new Dog(this.name, this.age);
    }

    @Override
    public String toString() {
        return "Dog{name='" + name + "', age=" + age + "}";
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
}

public class Main {
    public static void main(String[] args) {
        Dog original = new Dog("Fido", 3);
        Dog copia = (Dog) original.clone();

        System.out.println(original);
        System.out.println(copia);

        copia.setAge(4);

        System.out.println(original);
        System.out.println(copia);
    }
}