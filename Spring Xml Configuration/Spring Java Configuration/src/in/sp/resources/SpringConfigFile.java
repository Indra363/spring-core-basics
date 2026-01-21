package in.sp.resources;

import java.beans.BeanProperty;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.beans.Student;

@Configuration
public class SpringConfigFile {
	
	@Bean
	public Student std1() {//default bean
		Student std = new Student();
		
		//set properties using set method
		std.setName("Indra");
		std.setRollno(102);
		std.setEmail("indra@gmail.com");
		
		
		return std;
		
	}

}
