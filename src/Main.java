import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // This is a comment in a line
        /*
         This is a comment in many line
        */
        System.out.println("Hello World!!");
        // can also write print only ln just gives one more line below
        // can also write sout and tab as shortcut
        System.out.print("It can also be written like this\n");
        System.out.println(25);
        System.out.println(3+5-5*0);


        //Variable
        String myname = "Ram";
        int myage = 30;
        double price = 6.8;
        var myletter = 'B';
        boolean bool = false;
        System.out.println("Hello " + myname);
        System.out.println("I am "+myage+ " years old.");

        //Multiple variable
        int x = 5, y = 6, z = 50;
        System.out.println(x + y + z); // 61


        //Real life example of variables
        // Student data
        String studentName = "John Doe";
        int studentID = 15;
        int studentAge = 23;
        float studentFee = 75.25f;
        char studentGrade = 'B';
        // Print variables
        System.out.println("Student name: " + studentName);
        System.out.println("Student id: " + studentID);
        System.out.println("Student age: " + studentAge);
        System.out.println("Student fee: " + studentFee);
        System.out.println("Student grade: " + studentGrade);

        //Calculate the area of rectangle
        int length = 5;
        int breadth = 4;
        int area;
        area = length * breadth;
        System.out.println("Find area of Rectangle");
        System.out.println("Length = " + length);
        System.out.println("Breadth = "+ breadth);
        System.out.println("Area of rectangle is " + area);


        // learning User Input need to import it from utilities at the very top "import java.util.Scanner;"
        // Scanner is a class
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        scanner.nextLine();
        // name's nextLine will let you not to put the name and jump it to next section "GPA"
        // So to solve the problem add one more scanner.nextLine

        System.out.print("Enter your GPA: ");
        double gpa = scanner.nextDouble();

        System.out.print("Are you a student? (true/false): ");
        boolean isStudent = scanner.nextBoolean();

        System.out.println("Hello " + name);
        System.out.println("You are "+ age + " years old.");
        System.out.println("Your Gpa is "+ gpa);

        if(isStudent){
            System.out.println("You are enrolled as student");
        }
        else{
            System.out.println("You are NOT enrolled");
        }

        //Examples
        double width = 0;
        double height = 0;
        double areas = 0;

        System.out.print("Enter the width: ");
        width = scanner.nextDouble();

        System.out.print("Enter the height: ");
        height = scanner.nextDouble();

        areas = width* height;

        System.out.println("Area is "+ areas + "cm²");
        areas = scanner.nextDouble();


        scanner.close();
    }
}
