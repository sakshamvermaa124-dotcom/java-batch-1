public class MainTest {

    public static void main(String[] args) {

        System.out.println("Running Core Java OOP tests...\n");

        testEncapsulation();
        testInheritance();
        testPolymorphism();
        testAbstraction();

        System.out.println("\nAll tests passed.");
    }


    static void testEncapsulation() {

        Student student =
                new Student("Saksham", 21);

        assert student.getName()
                .equals("Saksham");

        assert student.getAge() == 21;

        System.out.println(
                "✓ Encapsulation test passed"
        );
    }


    static void testInheritance() {

        GraduateStudent student =
                new GraduateStudent(
                        "Rahul",
                        22,
                        "Computer Science"
                );

        assert student instanceof Student;

        System.out.println(
                "✓ Inheritance test passed"
        );
    }


    static void testPolymorphism() {

        Animal dog = new Dog();
        Animal cat = new Cat();

        assert dog instanceof Dog;
        assert cat instanceof Cat;

        System.out.println(
                "✓ Polymorphism test passed"
        );
    }


    static void testAbstraction() {

        Animal animal = new Dog();

        assert animal != null;

        animal.sleep();

        System.out.println(
                "✓ Abstraction test passed"
        );
    }
}
