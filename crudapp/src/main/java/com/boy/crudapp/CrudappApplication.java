package com.boy.crudapp;

import com.boy.crudapp.entity.Person;
import com.boy.crudapp.repository.PersonDAO;
import org.aspectj.weaver.BoundedReferenceType;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CrudappApplication {

	public static void main(String[] args) {
		SpringApplication.run(CrudappApplication.class, args);
	}
	@Bean
	public  CommandLineRunner commandLineRunner(PersonDAO dao){
		return runner->{
			updateData(dao);
		};
	}
 	public void  saveData(PersonDAO dao) {
		Person obj1 =new Person("ดาร์ลีน","MOMO");
		dao.save(obj1);
		System.out.println("Complete");
	}

	public void  deleteData(PersonDAO dao) {
		int id=1;
		dao.delete(id);
		System.out.println("delete complete");
	}
	public void getdata(PersonDAO dao){
		int id = 2;
		Person person = dao.get(id);
		System.out.println(person);
	}
	public void getALLData(PersonDAO dao) {
		List<Person> data = dao.getALL();
		for (Person person : data){
			System.out.println(person);
		}
	}
	public void  updateData(PersonDAO dao) {
		int id = 4;
		Person myPerson =dao.get(id);
		myPerson.setFname("Darlean");
		myPerson.setLname("CRY");
		dao.update(myPerson);
		System.out.println("Update Comlete");


	}
}
