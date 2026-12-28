import java.util.Scanner;
class grading {
    public static void main(String[] args) {
        System.out.println("Name:Dev Kumar Jangid");
        System.out.println("Roll No: AV.SC.U4CSE26028");
        System.out.println("Branch: CSE-A");
        //student information input
        Scanner input=new Scanner (System.in);
        System.out.println("enter your name: ");
        String name=input.nextLine();
        System.out.println("enter your roll number: ");
        String roll=input.nextLine();
        System.out.println("enter your subject 1 marks: ");
        float subject1=input.nextFloat();
        System.out.println("enter your subject 2 marks: ");
        float subject2=input.nextFloat();
        System.out.println("enter your subject 3 marks: ");
        float subject3=input.nextFloat();
        float sum=(subject1+subject2+subject3);
        System.out.println("the total marks secured: "+sum);
        float percentage=(sum/300)*100;
        System.out.println("the percentage secured: "+percentage);
        //grading system
        if(percentage >=40){
            System.out.println("the student is pass");
        }
        else{
            System.out.println("the student is fail");
        }
        input.close();
    }
}
