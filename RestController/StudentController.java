package in.ashokit.RestController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.ashokit.Entity.Student;
import in.ashokit.Service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
	 @Autowired
	    private StudentService service;

	    @PostMapping
	    public Student add(@RequestBody Student s) {
	        return service.add(s);
	    }

	    @GetMapping
	    public List<Student> all() {
	        return service.getAll();
	    }

	    @PutMapping
	    public Student update(@RequestBody Student s) {
	        return service.update(s);
	    }

	    @DeleteMapping("/{id}")
	    public String delete(@PathVariable Long id) {
	    	service.delete(id);
	        return "Deleted Successfully";
	    }
	    }


