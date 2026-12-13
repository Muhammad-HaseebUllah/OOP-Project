package com.mycompany.student_management_system;
import java.util.Scanner;
public class Student_Management_System {
public static void main(String[] args) {
    
    Scanner in = new Scanner (System.in);
    StudentManager sm = new StudentManager();

    int cas;
   
System.out.println("========== Student Grade Management ==========");  
System.out.println("""
                       1. Add new student
                       2. Enter grades for a student
                       3. Calculate averages for all students
                       4. Display all students
                       5. Search for a student by ID
                       0. Exit """);

do{
    System.out.print("Choose an option: ");
    cas = in.nextInt();
   
      switch(cas){
        
        case 1:{
            String studentID, name;
            int subjects;
            
            System.out.print("Enter Student ID: ");
            studentID = in.next();
            in.nextLine();
            System.out.print("Enter Student Name: "); 
            name = in.nextLine();
            System.out.print("Enter number of subjects: "); 
            subjects = in.nextInt();
        
            sm.addStudent(studentID, name, subjects);
           
            System.out.println("""
                               ------------------------------------------------
                               ========== Student Grade Management ==========""");
           break;
        } 
        
        case 2:{
            String studentID;
            
            System.out.print("Enter Student ID to add grades: ");
            studentID = in.next();
            
            Student found = sm.searchStudent(studentID);
            
            if(found==null)
            {System.out.println("Student Not Found.");
                System.out.println("""
                               ------------------------------------------------
                               ========== Student Grade Management ==========""");}
            else {
                found.setGrade(in);
                System.out.println("Grades saved successfully!");
                System.out.println("""
                               ------------------------------------------------
                               ========== Student Grade Management ==========""");
            }
        } break;
        
        case 3:{
            sm.calculateAverageForAll();
            sm.assignLetterGradeForAll();
            System.out.println("Averages calculated for all students!");
            System.out.println("""
                               ------------------------------------------------
                               ========== Student Grade Management ==========""");
            
        } break;
        
        case 4:{
            System.out.println("--- All Students ---");
            sm.displayAll();
            System.out.println("""
                               ------------------------------------------------
                               ========== Student Grade Management ==========""");
        } break;
        
        case 5:{
            String studentID;
            System.out.print("Enter Student ID to search: ");
            studentID = in.next();
            
            Student found = sm.searchStudent(studentID);
            if(found==null){
            System.out.println("Student Not Found.");
            System.out.println("""
                               ------------------------------------------------
                               ========== Student Grade Management ==========""");break;
            }
            else{
            System.out.println("Student Found:");    
            found.displayInfo();
            System.out.println("""
                               ------------------------------------------------
                               ========== Student Grade Management ==========""");
            }
        } break;
        
        case 0:System.out.println("Exiting program... Goodbye!"); break;
        default:{
            System.out.println("Invalid option. Please try again.");
            System.out.println("""
                               ------------------------------------------------
                               ========== Student Grade Management ==========""");
        }
    break;
    }
}while(cas!=0);
}
}