package com.boy.crudapp.repository;

import com.boy.crudapp.entity.Person;
import jakarta.transaction.Transactional;

import java.util.List;

public interface PersonDAO {
    void save(Person person);
    void delete(Integer id);
    Person get(Integer id);
    List<Person> getALL();
    void  update(Person person);
}
