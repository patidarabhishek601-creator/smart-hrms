package com.example.smart_harms.service;

import com.example.smart_harms.entity.EmployeeEntity;
import com.example.smart_harms.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class EmployeeService {
    private final EmployeeRepository repository;
    public EmployeeEntity addEmployee(EmployeeEntity emp){
        if(repository.existsByEmail(emp.getEmail())){
            throw new RuntimeException("ye email phele se hai"+emp.getEmail());
        }
        return repository.save(emp);
    }
    public List<EmployeeEntity>getAll(){
        return repository.findAll();
    }
    public EmployeeEntity getById(int id){
        return repository.findById(id)
                .orElseThrow(()->new RuntimeException("Emplyee nahi mila id:"+id));
    }
    public void deleteById(int id){
        getById(id);
        repository.deleteById(id);
    }
}

