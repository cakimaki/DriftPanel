package org.example;

import org.example.readers.AcPhysicsReader;


public class Main {
	
	public static void main(String[] args) throws InterruptedException {
		AcPhysicsReader acPhysicsReader = new AcPhysicsReader();
		
		System.out.println("Drift Panel is running...");
		while(true) {
			Thread.sleep(100);
			System.out.printf("\r" + acPhysicsReader.readData().toString());
		}
	}
	
}