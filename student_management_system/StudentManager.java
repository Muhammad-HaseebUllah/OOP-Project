package com.mycompany.student_management_system;
public class StudentManager {
    
    private final int total = 100;
    private Student[] students = new Student[total];
    private int counter;
    
    public int getCounter(){return counter;}
    
    public void addStudent(String studentID , String name , int subject){
        if (searchStudent(studentID) != null) {
        System.out.println("Error: Student ID already exists.");
        return;
        }
        
        if(counter >= total) System.out.println("100 STUDENTS | FULL");
       else {
        students[counter] = new Student(studentID, name, subject);
        counter++;
        System.out.println("Student added successfully!");
       }
    }
    public Student searchStudent(String studentID){
        
        for(int i = 0; i<counter; i++){
            if(students[i].getStudentID().equals(studentID))
                return students[i]; 
        }
        return null;
    }
    public void calculateAverageForAll(){
        for(int i = 0; i<counter; i++)
            students[i].calculateAverage();
    }
    public void displayAll(){
        if(counter ==0){
        System.out.println("No students available.");
        System.out.println("-------------------------");
        return;
    }
        for(int i = 0; i<counter; i++){
            students[i].displayInfo();
            System.out.println("-------------------------");
        }
    }
    public void assignLetterGradeForAll(){
        for(int i = 0; i<counter; i++)
            students[i].assignLetterGrade();
    }

}