package HMS.Util;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Collection;

import HMS.Model.Student;

public class FileUtil {

    public static void saveStudents(Collection<Student> students){

        try{

            FileWriter writer = new FileWriter("students.csv");

            writer.write("ID,Name,Dept,Room,Dues\n");

            for(Student s : students){

                writer.write(
                        s.getStudentId()+","+
                        s.getName()+","+      // ✅ FIXED HERE
                        s.getDepartment()+","+
                        s.getRoomId()+","+
                        s.getDues()+"\n"
                );

            }

            writer.close();

            System.out.println("Student data saved to CSV");

        }catch(IOException e){

            System.out.println("File error: "+e.getMessage());

        }
    }
}