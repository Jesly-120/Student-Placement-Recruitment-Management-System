package com.placement.service;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import com.placement.exception.InvalidInputException;
import com.placement.exception.StudentNotFoundException;
import com.placement.model.Student;
import com.placement.util.FileHandler;
import com.placement.util.IdGenerator;
import com.placement.util.ValidationUtil;
public class StudentService {
private Map<String, Student> store;
private final FileHandler fileHandler;

public StudentService(FileHandler fileHandler) {
	this.fileHandler=fileHandler;
	this.store=fileHandler.loadStudents();
	}

public void register(Student student) {
	if(!ValidationUtil.isValidEmail(student.getEmail())){
		throw new InvalidInputException("email");
	}
	
	boolean emailExists = store.values().stream().anyMatch(s->s.getEmail().equalsIgnoreCase(student.getEmail()));
	if(emailExists) {
		throw new InvalidInputException("email - already registerd...");
	}
	
	if(!ValidationUtil.isValidCgpa(student.getCgpa())) {
		throw new InvalidInputException("CGPA - must be 0 to 10");
	}
	student.setStudentId(IdGenerator.generateStudentId());
	store.put(student.getStudentId(), student);
	fileHandler.saveStudents(store);
}

public Student login(String email, String password) {
	for(Student s : store.values()) {
		if(s.getEmail().equalsIgnoreCase(email) && s.getPassword().equals(password)) {
			return s;
		}
	}
	throw new StudentNotFoundException("Invalid Email or Password.");
}


public void update(Student updated) {
	if(!store.containsKey(updated.getStudentId())) {
		throw new StudentNotFoundException(updated.getStudentId());
	}
	store.put( updated.getStudentId(), updated);
	fileHandler.saveStudents(store);
}

public Student findById(String id) {
	Student s = store.get(id);
	if(s==null) {
		throw new StudentNotFoundException(id);
	}
	return s;
}

public List<Student> sortByCgpa(){
	List<Student> list= new ArrayList<>(store.values());
	list.sort((Student a, Student b) -> Double.compare(b.getCgpa(), a.getCgpa()));
	return list;
}

public List<Student> searchByDept(String dept){
	List<Student> result = new ArrayList<>();
	for(Student s : store.values()) {
		if(s.getDepartment().equalsIgnoreCase(dept)) {
			result.add(s);
		}
	}
	return result;
}

public Collection<Student> getAll(){
	return store.values();
}
}
