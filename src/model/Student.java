/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author DzGha
 */
public class Student {
    private String name;
    private String nik;
    private int trainingSessions;
    private boolean examClearance;

    public Student(String nama, String nik){
        this.name = nama;
        this.nik = nik;
        this.trainingSessions = 0;
        this.examClearance = false;
    }

    public String getName(){
        return name;
    }

    public String getNik(){
        return nik;
    }

    public int getTrainingSessions(){
        return trainingSessions;
    }

    public void addTrainingSession(){
        trainingSessions++;
    }

    public boolean isExamClearance(){
        return examClearance;
    }

    public void setExamClearance(boolean status){
        this.examClearance = status;
    }

    public boolean checkEligibility(){
        return trainingSessions >= 3 || examClearance;
    }
    
    public Student(String nama, String nik, int trainingSessions, boolean examClearance){
        this.name = nama;
        this.nik = nik;
        this.trainingSessions = trainingSessions;
        this.examClearance = examClearance;
    }   
}
