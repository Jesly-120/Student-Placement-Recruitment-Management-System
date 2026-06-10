package com.placement.service;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import com.placement.exception.InvalidInputException;
import com.placement.exception.PlacementException;
import com.placement.model.Company;
import com.placement.model.Student;
import com.placement.util.FileHandler;
import com.placement.util.IdGenerator;
import com.placement.util.ValidationUtil;
public class CompanyService {
private Map<String,Company> store;
private final FileHandler fileHandler;
private final StudentService studentService;

public CompanyService(FileHandler fh, StudentService ss) {
	this.fileHandler=fh;
	this.studentService=ss;
	this.store=fh.loadCompanies();
	}

public void addCompany(Company company) {
	if(!ValidationUtil.isNonEmpty(company.getCompanyName())) {
		throw new InvalidInputException("CompanyName");
	}
	company.setCompanyId(IdGenerator.generateCompanyId());
	  store.put(company.getCompanyId(), company);

	fileHandler.saveCompanies(store);
}
public void delete(String companyId) {
    if (!store.containsKey(companyId)) {
        throw new PlacementException("Company not found: " + companyId);
    }
    store.remove(companyId);
    fileHandler.saveCompanies(store);
}

public void update(Company updated) {
	if(!store.containsKey(updated.getCompanyId())) {
		throw new PlacementException("Company Not Found");
	}
	store.put(updated.getCompanyId(), updated);
	fileHandler.saveCompanies(store);
}

public List<Student> getEligibleStudent(String companyId){
	Company company=findById(companyId);
	List<Student> eligible = new ArrayList<>();
	for (Student s : studentService.getAll()) {
		if(!company.isEligible(s)) {
			eligible.add(s);
		}
	}
	return eligible;
}


public List<Company> sortByPackage(){
	List<Company> list = new ArrayList<>(store.values());
	list.sort((Company a, Company b) -> Double.compare(b.getSalaryPackage(), a.getSalaryPackage()));
	return list;
}

public Company findById(String id) {
	Company c = store.get(id);
	if(c==null) {
		throw new PlacementException("Company Not Found" +id);
			}
	return c;

}

public Collection<Company> getAll(){
	return store.values();
}
}
