// Main.java

// Encapsulation
class Student {
    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}


// Inheritance
class GraduateStudent extends Student {

    private String specialization;

    public GraduateStudent(
            String name,
            int age,
            String specialization
    ) {
        super(name, age);
        this.specialization = specialization;
    }

    public void displaySpecialization() {
        System.out.println(
            "Specialization: " + specialization
        );
    }
}


// Abstraction
abstract class Animal {

    abstract void makeSound();

    public void sleep() {
        System.out.println("Animal is sleeping");
    }
}


// Polymorphism
class Dog extends Animal {

    @Override
    void makeSound() {
        System.out.println("Dog says: Woof!");
    }
}


class Cat extends Animal {

    @Override
    void makeSound() {
        System.out.println("Cat says: Meow!");
    }
}


// Main class
public class Main {

    public static void main(String[] args) {

        System.out.println("=== Core Java OOP Demo ===");

        // Object creation + Encapsulation
        Student student =
                new Student("Saksham", 21);

        student.displayInfo();

        System.out.println();


        // Inheritance
        GraduateStudent graduate =
                new GraduateStudent(
                        "Rahul",
                        22,
                        "Computer Science"
                );

        graduate.displayInfo();
        graduate.displaySpecialization();

        System.out.println();


        // Runtime Polymorphism
        Animal dog = new Dog();
        Animal cat = new Cat();

        dog.makeSound();
        cat.makeSound();

        System.out.println();


        // Abstraction
        dog.sleep();

        System.out.println();
        System.out.println(
            "OOP concepts demonstrated:"
        );

        System.out.println("- Encapsulation");
        System.out.println("- Inheritance");
        System.out.println("- Polymorphism");
        System.out.println("- Abstraction");
        System.out.println("- Classes and Objects");
        System.out.println("- Constructors");
        System.out.println("- Method Overriding");
    }
}
