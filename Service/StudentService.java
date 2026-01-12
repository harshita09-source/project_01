package in.ashokit.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokit.Entity.Student;
import in.ashokit.Repository.StudentRepository;

@Service
public class StudentService {
	 @Autowired
	    private StudentRepository repo;

	    public List<Student> getAll() {
	        return repo.findAll();
	    }

	    public Student add(Student s) {
	        return repo.save(s);
	    }

	    public void delete(Long id) {
	        repo.deleteById(id);
	    }

	    public Student update(Student s) {
	        return repo.save(s);
	    }
	
	

}
