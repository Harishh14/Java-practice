package variables;

public class notes {
    int instanceVar = 10; // Instance variable
    static String staticVar = "I am a static variable"; // Static variable

    public static void main(String[] args) {
        // Local variable
        int localVar = 5;

        // Primitive data types
        byte b = 100;
        short s = 30000;
        int i = 123456789;
        long l = 12345678901L;
        float f = 12.34f;
        double d = 12345.6789;
        char c = 'A';
        boolean bool = true;

        // Creating an instance of the class to access the instance variable
        notes obj = new notes();

        // Printing variables
        System.out.println("Local Variable: " + localVar);
        System.out.println("Instance Variable: " + obj.instanceVar);
        System.out.println("Static Variable: " + staticVar);

        // Printing Primitive Data Types
        System.out.println("byte: " + b);
        System.out.println("short: " + s);
        System.out.println("int: " + i);
        System.out.println("long: " + l);
        System.out.println("float: " + f);
        System.out.println("double: " + d);
        System.out.println("char: " + c);
        System.out.println("boolean: " + bool);

        // Non-primitive data type
        String str = "Hello, Java!";
        System.out.println("String: " + str);
    }
}