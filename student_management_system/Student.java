package com.mycompany.student_management_system;
import java.util.Scanner;
public class Student {
  
    private String studentID;
    private String name;
    private String letterGrade;
    private int subject;
    private double[] grade;
    private double average;
    
   public Student(String studentID , String name , int subject){
       this.studentID = studentID;
       this.name = name;
       this.subject = subject;
       grade = new double[subject];
   }
   
   public String getStudentID() {return studentID;}
   public String getName() {return name;}
   public String getLetterGrade() {return letterGrade;}
   public int getSubject() {return subject;}
   public double[] getGrade() {return grade;}
   public double getAverage() {return average;}
   
   public void setId(String studentID) {this.studentID=studentID;}
   public void setName(String name) {this.name=name;}
   public void setLetterGrade(String LetterGrade) {this.letterGrade=LetterGrade;}
   public void setSubject(int subject) {this.subject=subject;}
    public void setGrade(Scanner input) {
    double score;
    for (int i = 0;i<subject; i++) {
        do {
            System.out.print("Enter grade for subject " + (i + 1) + ": ");
            score = input.nextDouble();

            if (score < 0 || score > 100) {
                System.out.println("Invalid Score. Enter a grade between 0 and 100.");
            }
        } while (score < 0 || score > 100);
        grade[i] = score;
    }
    }

   public void setAverage(double average){this.average=average;}
   
   public void calculateLetterGrade(double average){
       
       if(average >= 90.0) letterGrade = "A";
       else if(average >= 80.0) letterGrade = "B";
       else if(average >= 70.0) letterGrade = "C";
       else if(average >= 60.0) letterGrade = "D";
       else if(average >= 50.0) letterGrade = "E";
       else letterGrade = "F";
   }
   public void displayInfo(){
        
        System.out.println("ID: " + studentID);
        System.out.println("Name:   " + name);
        System.out.printf("Average:    %.2f%n", average);
        System.out.println("Letter Grade:   " + letterGrade);
        
    }
   public void calculateAverage(){
      
       double sum=0;
       for(int i = 0; i<subject; i++){
           sum += grade[i];
       }
       average = sum/subject;
   }
   public void assignLetterGrade(){
       calculateLetterGrade(average);
   }
}