package in.sp.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.sp.bean.Student;

public class Main {

	public static void main(String[] args) {
		
		//String resource_file_path = "in/sp/resources/applicationcontext.xml";
		ApplicationContext context = new ClassPathXmlApplicationContext("in/sp/resources/applicationcontext.xml");
		
		Student std = context.getBean("student",Student.class);
		std.display();

	}

}
