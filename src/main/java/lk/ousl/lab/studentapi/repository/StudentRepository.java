package lk.ousl.lab.studentapi.repository;

import lk.ousl.lab.studentapi.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
