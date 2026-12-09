package lk.ousl.lab.studentapi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;
import lk.ousl.lab.studentapi.controller.StudentController;
import lk.ousl.lab.studentapi.model.Student;
import lk.ousl.lab.studentapi.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

@ExtendWith(MockitoExtension.class)
class StudentControllerTest {

    @Mock
    private StudentRepository repository;

    @InjectMocks
    private StudentController controller;

    private Student sample(Long id) {
        Student s = new Student();
        s.setId(id);
        s.setFirstName("Nimal");
        s.setLastName("Perera");
        s.setEmail("nimal@example.com");
        s.setCourse("Software Engineering");
        return s;
    }

    @Test
    void listReturnsAllStudents() {
        when(repository.findAll()).thenReturn(List.of(sample(1L), sample(2L)));
        assertEquals(2, controller.list().size());
    }

    @Test
    void getByIdReturnsStudentWhenFound() {
        Student s = sample(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(s));
        ResponseEntity<Student> res = controller.getById(1L);
        assertEquals(200, res.getStatusCode().value());
        assertSame(s, res.getBody());
    }

    @Test
    void getByIdReturns404WhenMissing() {
        when(repository.findById(9L)).thenReturn(Optional.empty());
        assertEquals(404, controller.getById(9L).getStatusCode().value());
    }

    @Test
    void createClearsIdAndReturns201() {
        when(repository.save(any(Student.class))).thenAnswer(inv -> inv.getArgument(0));
        ResponseEntity<Student> res = controller.create(sample(99L));
        assertEquals(201, res.getStatusCode().value());
        assertNull(res.getBody().getId());
    }

    @Test
    void updateChangesFieldsWhenFound() {
        Student existing = sample(1L);
        Student changes = sample(null);
        changes.setFirstName("Kamal");
        changes.setCourse("Cloud Computing");
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);

        ResponseEntity<Student> res = controller.update(1L, changes);

        assertEquals(200, res.getStatusCode().value());
        assertEquals("Kamal", res.getBody().getFirstName());
        assertEquals("Cloud Computing", res.getBody().getCourse());
    }

    @Test
    void updateReturns404WhenMissing() {
        when(repository.findById(9L)).thenReturn(Optional.empty());
        assertEquals(404, controller.update(9L, sample(null)).getStatusCode().value());
        verify(repository, never()).save(any(Student.class));
    }

    @Test
    void deleteReturns204WhenFound() {
        when(repository.existsById(1L)).thenReturn(true);
        assertEquals(204, controller.delete(1L).getStatusCode().value());
        verify(repository).deleteById(1L);
    }

    @Test
    void deleteReturns404WhenMissing() {
        when(repository.existsById(9L)).thenReturn(false);
        assertEquals(404, controller.delete(9L).getStatusCode().value());
        verify(repository, never()).deleteById(any());
    }
}
