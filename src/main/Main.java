/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;
import model.Student;
import model.Instructor;

import exam.Exam;
import exam.CarExam;
import exam.MotorcycleExam;
import exam.BusExam;

/**
 *
 * @author DzGha
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Student s1 = new Student("Andi", "111");

        s1.addTrainingSession();
        s1.addTrainingSession();
        s1.addTrainingSession();

        Exam carExam = new CarExam();
        carExam.startExam(s1);
        
        Student s2 = new Student("Budi", "222");

        s2.addTrainingSession();

        Exam motorExam = new MotorcycleExam();
        motorExam.startExam(s2);
        
        Student s3 = new Student("Citra", "333");

        Instructor instructor = new Instructor();
        instructor.giveExamClearance(s3);

        Exam busExam = new BusExam();
        busExam.startExam(s3);
    }
    
}
