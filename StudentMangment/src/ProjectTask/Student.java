package ProjectTask;

class Student {

    int rollNo;
    String name;
    int marks1, marks2, marks3, marks4 ,marks5;

    Student(int rollNo, String name, int marks1, int marks2, int marks3, int marks4, int marks5) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks1 = marks1;
        this.marks2 = marks2;
        this.marks3 = marks3;
        this.marks4 = marks4;
        this.marks5 = marks5;
    }

    int getTotal() {
        return marks1 + marks2 + marks3 +marks4 + marks5;
    }

    double getPercentage() {
        return getTotal() / 5.0;
    }

    String getGrade() {

        double per = getPercentage();

        if (per >= 90)
            return "A";
        else if (per >= 75)
            return "B";
        else if (per >= 50)
            return "C";
        else
            return "Fail";
    }

    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Marks1: " + marks1);
        System.out.println("Marks2: " + marks2);
        System.out.println("Marks3: " + marks3);
        System.out.println("Marks4: " + marks4);
        System.out.println("Marks5: " + marks5);
        System.out.println("Total: " + getTotal());
        System.out.println("Percentage: " + getPercentage());
        System.out.println("Grade: " + getGrade());
        System.out.println("______________________________________________");
    }
}


