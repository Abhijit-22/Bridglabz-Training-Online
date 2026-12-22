//Command line argument example

public class Student {
    public static void main(String[] args)
    {
        String name = args[0];
        int age = Integer.parseInt(args[1]);
        double marks = Double.parseDouble(args[2]);

        System.out.println("Name: " +name);
        System.out.println("Age: "+age);
        System.out.println("Marks: "+marks);
    }
}
