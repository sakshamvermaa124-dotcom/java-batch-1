// MainTest.java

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

    public String getSpecialization() {
        return specialization;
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


// Tests
public class MainTest {

    public static void main(String[] args) {

        System.out.println("Running Core Java OOP tests...\n");

        testEncapsulation();
        testInheritance();
        testPolymorphism();
        testAbstraction();

        System.out.println("\nAll tests passed successfully.");
    }


    // Test Encapsulation
    static void testEncapsulation() {

        Student student =
                new Student("Saksham", 21);

        assert student.getName().equals("Saksham");
        assert student.getAge() == 21;

        System.out.println(
                "PASS: Encapsulation"
        );
    }


    // Test Inheritance
    static void testInheritance() {

        GraduateStudent student =
                new GraduateStudent(
                        "Rahul",
                        22,
                        "Computer Science"
                );

        assert student instanceof Student;
        assert student.getSpecialization()
                .equals("Computer Science");

        System.out.println(
                "PASS: Inheritance"
        );
    }


    // Test Polymorphism
    static void testPolymorphism() {

        Animal dog = new Dog();
        Animal cat = new Cat();

        assert dog instanceof Dog;
        assert cat instanceof Cat;

        dog.makeSound();
        cat.makeSound();

        System.out.println(
                "PASS: Polymorphism"
        );
    }


    // Test Abstraction
    static void testAbstraction() {

        Animal animal = new Dog();

        assert animal != null;

        animal.sleep();

        System.out.println(
                "PASS: Abstraction"
        );
    }
}
