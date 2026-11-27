package com.prototype;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("stere")
//@Scope("prototype")
public class Stere {
	@Value("Aditya")
	private String studentName;	
	@Value("prayag")
	private String city;
public String getStudentName() {
	return studentName;
}

public void setStudentName(String studentName) {
	this.studentName = studentName;
}

public String getCity() {
	return city;
}

public void setCity(String city) {
	this.city = city;
}


@Override
public String toString() {
	return "stereo [studentName=" + studentName + ", city=" + city + "]";
}

}
