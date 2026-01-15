package in.sp.poonam;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.sp.bean.Student;

public class Main{
	public static void main(String[] args) {
		String config_loc= "/in/sp/sources/application.xml";
	
ApplicationContext context = new ClassPathXmlApplicationContext();
Student std = (Student) context.getBean("stdId");
std.display();
}

}