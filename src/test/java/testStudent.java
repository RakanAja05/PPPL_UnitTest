import org.example.Course;
import org.example.Student;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.*;

import java.util.ArrayList;

public class testStudent{

    static Course PPPL;   //
    Student Afif;
    Student Hanan;
    Student Rakan;
    ArrayList<Student> students = new ArrayList<>();

    @BeforeAll
    public static void InitClass(){
        PPPL = new Course("01","PPPL");
    }
    @AfterAll
    public static void cleanClass(){

    }
    @BeforeEach
    public void initMethod(){
        Afif = new Student("01", "Afif");
        Hanan = new Student("02","Hanan");
        Rakan = new Student("03","Rakan");
        students.add(Afif);
        students.add(Hanan);
        students.add(Rakan);
    }
    @AfterEach
    public void cleanMethod(){
        int Jumlah = PPPL.getStudentCount();
        System.out.println("Jumlah siswa = " + Jumlah);
        PPPL.clearAllStudents();
        students.clear();
        System.out.println();
    }
    @Test
    public void testStudentEnroll(){
        for(Student x :students){
            PPPL.enrollStudent(x);
        }
        int JumlahStudent = PPPL.getStudentCount();
        assertEquals(3, JumlahStudent, "Jumlah murid tidak sesuai");
        PPPL.printAllStudents();
    }

    @Test
    public void testStudentUnEnroll(){
        for(Student x :students){
            PPPL.enrollStudent(x);
        }
        PPPL.unenrollStudent(Afif);
        int JumlahStudent = PPPL.getStudentCount();
        assertEquals(2, JumlahStudent, "Jumlah murid tidak sesuai");
        PPPL.printAllStudents();
    }

}
