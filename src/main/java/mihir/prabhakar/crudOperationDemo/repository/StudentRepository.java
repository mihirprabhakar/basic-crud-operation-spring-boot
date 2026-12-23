package mihir.prabhakar.crudOperationDemo.repository;


import mihir.prabhakar.crudOperationDemo.entity.Student;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {

    public Student saveStudent(Student studentReq){
        System.out.println("inside the student repository");
        System.out.println("outside the student repository");
        Student s1=new Student();

        s1.setName("Abc");
        s1.setAge(20);
        s1.setEmail("abcd@gmail.com");
        s1.setRollNo(101);
        s1.setSubject("Spring Framework");

        return s1;

    }
}

//not connected the jpa repo i am just returning basic student object
