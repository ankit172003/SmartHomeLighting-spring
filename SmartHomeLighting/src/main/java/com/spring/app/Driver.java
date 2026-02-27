package com.spring.app;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	@Autowired
    private LEDLighting led;
    
    @Autowired
    private IncandescentLighting In;
	
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfig.class);
        
        Driver d = new Driver();
        
        Scanner scanner = new Scanner(System.in);
        LightingSystem ab = new LEDLighting();
        SmartHome smartHome = new SmartHome("Home", ab );
        System.out.println("Select option\n 1.LED Lighting \n 2.Incandescent Lighting");
        int choice = scanner.nextInt();
        
        if (choice == 1) {
            // Fill the code here
        	led.getEfficiencyRating();
        } else if (choice == 2) {

        	In.getEfficiencyRating();
        } else {
            System.out.println("Wrong choice");
            scanner.close();
            return;
        }
        smartHome.getReport();
        scanner.close();
    }
}
