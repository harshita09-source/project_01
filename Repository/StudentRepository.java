package in.ashokit.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ashokit.Entity.Student;

public interface StudentRepository extends JpaRepository<Student,Long> {

}
