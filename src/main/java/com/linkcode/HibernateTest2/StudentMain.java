package com.linkcode.HibernateTest2;

import java.util.List;
import java.util.Scanner;



import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class StudentMain {
	

	 private static EntityManagerFactory factory;
	private static EntityManager manager;
	 private static EntityTransaction transaction;
	 
	
	 public static void OpenConnection() {
		 factory=Persistence.createEntityManagerFactory("hibernate2");
		 manager=factory.createEntityManager();
		 transaction=manager.getTransaction();
	 }
	 public static void CloseConnection() {
		 if(factory!=null) {
			 factory.close();
		 }
		 if(manager!=null) {
			 manager.close();
		 }
		 if(transaction.isActive()) {
			 transaction.rollback();
		 }
		 
	 }
	 
	 public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		 boolean flag=true;
		 
		 OpenConnection();
		 while(flag) {
			 System.out.println("\n----- MENU -----");
	            System.out.println("1. Insert Student");
	            System.out.println("2. Update Student Marks");
	            System.out.println("3. Search Student");
	            System.out.println("4. Delete Student");
	            System.out.println("5. Display All Student");
	            System.out.println("6. Exit");
	            System.out.print("Enter choice: ");
	            
	            int choice = sc.nextInt();
	            
	            
	            switch(choice) {
	            case 1:
	            
	            //insert Operation
	           
		 transaction.begin();
		 StudentDTO student=new StudentDTO();
		
		 System.out.println("Enter Student id");
		 int id=sc.nextInt();
		 System.out.println("Enter Student Marks");
		 double marks=sc.nextDouble();
		 System.out.println("Enter Student Name");
		 String name=sc.next();
		 System.out.println("Enter Phone no");
		 long phoneno=sc.nextLong();
		
		 student.setMarks(marks);
		 student.setRollno(id);
		 student.setSname(name);
		 student.setPhoneno(phoneno);
		
		 manager.persist(student);
		 
		 transaction.commit();
		
		 break;
		 
	            case 2:
	                // Update Operation

	                transaction.begin();

	                System.out.println("Enter Student id");
	                int id1 = sc.nextInt();

	                StudentDTO student1 = manager.find(StudentDTO.class, id1);

	                if (student1 == null) {
	                    System.out.println("No student found");
	                    transaction.rollback();
	                    break;
	                }

	                boolean updateflag = true;
	                boolean isUpdate = false;

	                while (updateflag) {

	                    System.out.println("--------MENU------------");
	                    System.out.println("1. Want to update marks");
	                    System.out.println("2. Want to update name");
	                    System.out.println("3. Want to update phone no");
	                    System.out.println("4. Exit");
	                    System.out.print("Enter Choice: ");

	                    int update = sc.nextInt();

	                    switch (update) {
	                        case 1:
	                            System.out.println("Enter Marks");
	                            student1.setMarks(sc.nextDouble());
	                            isUpdate = true;
	                            break;

	                        case 2:
	                            System.out.println("Enter Name");
	                            student1.setSname(sc.next());
	                            isUpdate = true;
	                            break;

	                        case 3:
	                            System.out.println("Enter Phone no");
	                            student1.setPhoneno(sc.nextLong());
	                            isUpdate = true;
	                            break;

	                        case 4:
	                            updateflag = false;
	                            break;

	                        default:
	                            System.out.println("Wrong choice, try again");
	                    }
	                }

	                
	                if (isUpdate) {
	                    transaction.commit();
	                    System.out.println("Student updated successfully");
	                } else {
	                    transaction.rollback();
	                    System.out.println("No changes made");
	                }

	                break;

	            
		 
	 
		
			 
			 case 3:
				 //Search Operation
				 
				// transaction.begin();
				 System.out.println("Enter Student id");
				 int id3=sc.nextInt();
				 StudentDTO student2=manager.find(StudentDTO.class, id3);
				 if(student2!=null) {
					System.out.println(student2);
					 System.out.println("Student Found");
					 
				 }else {
					 System.out.println("Student Not Found");
				 }
				 
				
				 
				 
				 break;
			 case 4:
				 //Delete Operation
				 transaction.begin();
				 System.out.println("Enter Student id for Delete");
				 int id4=sc.nextInt();
				 StudentDTO student3= manager.find(StudentDTO.class,id4);
				 
				if(student3!=null) {
					manager.remove(student3);
					System.out.println("Deleted the Details of Enter id");
				}else {
					System.out.println("Student not found of enter id");
				}
				transaction.commit();
				break;
			 case 5:
				    // Display All Students using SQL (Native Query)

				    transaction.begin();

				    List<StudentDTO> students = manager
				            .createNativeQuery("SELECT * FROM studentdto", StudentDTO.class)
				            .getResultList();

				    if (students.isEmpty()) {
				        System.out.println("No students found");
				    } else {
				        for (StudentDTO s : students) {
				            System.out.println(s);
				        }
				    }

				    transaction.commit();
				    break;

			 
			 case 6: 
				 System.out.println("Exit ");
			 
				 break;
	            default:
	             System.out.println("you have enter wrong number plz enter from  the given number");
	             System.out.println("Have a nice day");
	            
	            }
		
		 
	            }
		 CloseConnection();
		 
		 }
			 
		 }
	 

