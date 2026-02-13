package application;

import java.util.Scanner;
import entities.Triangle;

public class Progam {

	
	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		Triangle x,y;
		x = new Triangle();
		y = new Triangle();
		
		System.out.println("Digite as areas de X:\n");
	    x.a = sc.nextDouble();
		x.b = sc.nextDouble();
		x.c = sc.nextDouble();
		
		System.out.println("Digite as areas de Y:\n");
		y.a = sc.nextDouble();
		y.b = sc.nextDouble();
		y.c = sc.nextDouble();
		
		
		
		double xArea = x.area();
		double yArea = y.area();
		
		
		System.out.printf("Triangle x area : %.4f",xArea);
		System.out.printf("Triangle y area: %.4f",yArea);
	}
}
