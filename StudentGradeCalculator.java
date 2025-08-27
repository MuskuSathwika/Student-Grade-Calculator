import java.util.Scanner;
public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student Name : ");
        String studentName = sc.nextLine();
        System.out.print("Enter 5 Subjects Marks : ");
        int Marks1= sc.nextInt();
        int Marks2= sc.nextInt();
        int Marks3= sc.nextInt();
        int Marks4= sc.nextInt();
        int Marks5= sc.nextInt();
        int totalMarks = Marks1+Marks2+Marks3+Marks4+Marks5;
        int averageMarks = totalMarks/5;
        if(averageMarks>=90){
            System.out.println("GRADE A");
        }else if(averageMarks>=75){
            System.out.println("GRADE B");
        }else if(averageMarks>=50){
            System.out.println("GRADE C");
        }else {
            System.out.println("FAIL");
        }
        sc.close();
    }

}
