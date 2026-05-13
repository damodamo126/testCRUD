package co.develhope.testCRUD;

import co.develhope.testCRUD.entities.Student;
import co.develhope.testCRUD.repositories.StudentRepository;
import co.develhope.testCRUD.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

    @SpringBootTest
    @ActiveProfiles(value = "test")
    public class StudentServiceTest {

        @Autowired
        private StudentService studentService;

        @Autowired
        private StudentRepository studentRepository;

        @Test
        void checkStudentWorking() throws Exception {
            Student student = new Student();
            student.setWorking(true);
            student.setName("Lorenzo");
            student.setSurname("De Francesco");

            Student studentFromDB = studentRepository.save(student);
            assertThat(studentFromDB).isNotNull();
            assertThat(studentFromDB.getId()).isNotNull();

            Student studentFromService = studentService.updateWorkingStatus(student.getId(), true);
            assertThat(studentFromService).isNotNull();
            assertThat(studentFromService.getId()).isNotNull();
            assertThat(studentFromService.isWorking()).isTrue();

            Student studentFromFind = studentRepository.findById(studentFromDB.getId()).get();
            assertThat(studentFromFind).isNotNull();
            assertThat(studentFromFind.getId()).isNotNull();
            assertThat(studentFromFind.getId()).isEqualTo(studentFromDB.getId());
            assertThat(studentFromFind.isWorking()).isTrue();
        }
    }
