package com.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Test {
	
	
	
	public static void main(String[] args) {
		ApplicationContext ap = new AnnotationConfigApplicationContext(Calculatorcofig.class);
		Calculator calculator = ap.getBean("cal",Calculator.class);
		         calculator.Add(10, 20);
		         calculator.Sub(30, 20);
		         calculator.Mul(45, 20);
		         calculator.Div(50, 5);
		           
	}

}


// apan scanner class throught pn karu shaktoS

//Scanner sc = new Scanner(System.in);

//System.out.println("Enter first number");
//int num1 = sc.nextInt();
//System.out.println("Enter second number ");
//int num2 = sc.nextInt();
//calculator.Add(num1, num2);
//calculator.Sub(num1, num2);
//calculator.Mul(num1, num2);
//calculator.Div(num1, num2);