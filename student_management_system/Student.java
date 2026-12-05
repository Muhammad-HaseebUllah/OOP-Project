package com.mycompany.student_management_system;
import java.util.Scanner;
public class Student {
  
    Scanner input = new Scanner(System.in);
    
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
   public void setGrade(){
       double score;
       for(int i = 0; i<subject; i++){
         System.out.print("Enter grade for subject " + (i+1) + ": ");
         score = input.nextDouble();
         if(score>=0 && score<=100)
         grade[i]=score;
         else
               System.out.println("Invalid Score.");
       }
   }
   public void setAverage(double average){this.average=average;}
   
   public void calculateLetterGrade(double average){
       
       if(average >= 96.0) letterGrade = "A+";
       else if(average >= 94.0) letterGrade = "A";
       else if(average >= 90.0) letterGrade = "A-";
       else if(average >= 86.0) letterGrade = "B+";
       else if(average >= 82.0) letterGrade = "B";
       else if(average >= 72.0) letterGrade =  "B-";
       else if(average >= 68.0) letterGrade =  "C+";
       else if(average >= 64.0) letterGrade = "C";
       else if(average >= 60.0) letterGrade = "C-";
       else if(average >= 56.0) letterGrade = "D+";
       else if(average >= 52.0) letterGrade = "D";
       else if(average >= 48.0) letterGrade = "D-";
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