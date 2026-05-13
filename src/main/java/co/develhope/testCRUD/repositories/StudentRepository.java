package co.develhope.testCRUD.repositories;

import co.develhope.testCRUD.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository <Student, Long> {
}
