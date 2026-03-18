package HMS.Model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Student extends Person {

    private String studentId;
    private String department;
    private int year;
    private String roomId;
    public LocalDate admissionDate;
    private double dues;

    public Student(String studentId,String name,int age,String gender,String department,int year) {

        super(name,age,gender);

        this.studentId = studentId;
        this.department = department;
        this.year = year;
        this.roomId = "NOT ALLOTTED";
        this.admissionDate = LocalDate.now();
        this.dues = 0;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getDepartment() {
        return department;
    }

    public int getYear() {
        return year;
    }

    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public double getDues() {
        return dues;
    }

    public void addDues(double amount) {
        dues += amount;
    }

    public String getName() {
        return name;
    }

    public long stayDays() {
        return ChronoUnit.DAYS.between(admissionDate, LocalDate.now()) + 1;
    }

    @Override
    public String toString() {

        return "\n-----------------------------" +
               "\nStudent ID : " + studentId +
               "\nName       : " + name +
               "\nDepartment : " + department +
               "\nYear       : " + year +
               "\nRoom       : " + roomId +
               "\nDues       : " + dues +
               "\n-----------------------------";
    }
}