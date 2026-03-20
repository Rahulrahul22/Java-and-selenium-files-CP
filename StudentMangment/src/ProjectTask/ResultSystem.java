package ProjectTask;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class ResultSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n ________________ Student Result Management ________________");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student by Roll Number");
            System.out.println("4. Display Topper");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Roll Number: ");
                    int roll = sc.nextInt();
                    sc.nextLine();
                    
                    boolean exists =false;
                     
                    for(Student st : students) {
                    	if(st.rollNo==roll) {
                    		exists=true;
                    	}
                    }
                    if(exists){
                   System.out.println("Roll no Already Exists");
                    break;
                    
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Marks1: ");
                    int m1 = sc.nextInt();

                    System.out.print("Enter Marks2: ");
                    int m2 = sc.nextInt();

                    System.out.print("Enter Marks3: ");
                    int m3 = sc.nextInt();
                    
                    System.out.print("Enter Marks4: ");
                    int m4 = sc.nextInt();
                    
                    System.out.print("Enter Marks5: ");
                    int m5 = sc.nextInt();

                    Student s = new Student(roll, name, m1, m2, m3, m4, m5);
                    students.add(s);

                    System.out.println("Student Added Successfully!");

                    break;

                case 2:

                    if (students.isEmpty()) {
                        System.out.println("No Students Found.");
                    } else {

                        for (Student st : students) {
                            st.display();
                        }

                    }

                    break;

                case 3:

                    System.out.print("Enter Roll Number to Search: ");
                    int searchRoll = sc.nextInt();

                    boolean found = false;

                    for (Student st : students) {

                        if (st.rollNo == searchRoll) {
                            st.display();
                            found = true;
                            break;
                        }

                    }

                    if (!found)
                        System.out.println("Student Not Found!");

                    break;

                case 4:

                    if (students.isEmpty()) {
                        System.out.println("No Students Available.");
                        break;
                    }

                    Student topper = students.get(0);

                    for (Student st : students) {

                        if (st.getTotal() > topper.getTotal()) {
                            topper = st;
                        }

                    }

                    System.out.println("(((((((( Topper Details )))))))");
                    topper.display();

                    break;

                case 5:

                    System.out.print("Enter Roll Number to Delete: ");
                    int deleteRoll = sc.nextInt();

                    boolean removed = false;

                    Iterator<Student> it = students.iterator();

                    while (it.hasNext()) {

                        Student st = it.next();

                        if (st.rollNo == deleteRoll) {

                            it.remove();
                            removed = true;
                            System.out.println("Student Deleted Successfully!");
                            break;
                        }

                    }

                    if (!removed)
                        System.out.println("Student Not Found!");

                    break;

                case 6:

                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid Choice!");

            }

        } while (choice != 6);

        sc.close();
    }
}