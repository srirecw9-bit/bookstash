package com.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookStashController {
@GetMapping("/")
	public String home()
	{ 
	return "Welcome to ALL II-YEAR BRIGHT STUDENTS    2027 BY 2027 PASSED OUT STUDENTS";	
		
	}

@GetMapping("/books")
public String book()
{ 
return "C++,java,python";	
	
}
@GetMapping("/user")
public String user()
{ 
return "251005545, raghu,cse,klh";	
	
}


}
