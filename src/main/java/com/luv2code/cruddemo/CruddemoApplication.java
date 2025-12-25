package com.luv2code.cruddemo;

import com.luv2code.cruddemo.dao.StudentDAO;
import com.luv2code.cruddemo.entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}
		@Bean
		public CommandLineRunner commandLineRunner (StudentDAO studentDAO){
			return runner -> {
				// createStudent(studentDAO);

				// createMultipleStudents(studentDAO);

				// readStudent(studentDAO);

				//queryForStudents(studentDAO);

				queryForStudentsByLastName(studentDAO);
			};
		}

	private void queryForStudentsByLastName(StudentDAO studentDAO) {


		// get a list of student
		List<Student> theStudent = studentDAO.findByLastName("Boe");


		// display list of students
			for (Student tempStudent : theStudent ){
				System.out.println(tempStudent);
			}


	}

	private void queryForStudents(StudentDAO studentDAO) {

		// get a list of students
		List<Student> theStudents = studentDAO.findAll();

		//display list of students
		for (Student tempStudent : theStudents){
			System.out.println(tempStudent);
		}


	}

	private void readStudent(StudentDAO studentDAO) {
		// create a student object
		System.out.println(" Creating new student ");
		Student tempStudent = new Student("Daffy" , "Duck" ,"daffy@gmail.com");

		// save the student
		System.out.println("Saving the student ");
		studentDAO.save(tempStudent);

		// display id of the saved student
		int theId = tempStudent.getId();
		System.out.println("Saved student : Generated id is "+ theId);

		// retrieve student based on the id: primary key
		System.out.println("Retreiving student with id "+theId);
		Student myStudent = studentDAO.findById(theId);

		// display student
		System.out.println("Found the student :" +myStudent);

	}

	private void createMultipleStudents(StudentDAO studentDAO) {
		// create multiple students

		System.out.println(" Create 3 new student object ");
		Student tempStudent1 = new Student("John","Boe","johndoe@gmail.com");
		Student tempStudent2 = new Student("Mary","Gerry","mary@gmail.com");
		Student tempStudent3 = new Student("Samuel","Aawson","sameul@gmail.com");


		// save the students objects

		System.out.println("Saving the students ..... ");
		studentDAO.save(tempStudent1);
		studentDAO.save(tempStudent2);
		studentDAO.save(tempStudent3);


	}

	private void createStudent(StudentDAO studentDAO) {

		// create the student object

		System.out.println(" Create the new student object ");
		Student tempStudent = new Student("Saul","Goodman","saulgoodman@gmail.com");


		// save the student object

		System.out.println(" Saving the Student ...... ");
		studentDAO.save(tempStudent);


		// display id of the save student

		System.out.println(" Save student. Generate Id " +tempStudent.getId());


	}
}


