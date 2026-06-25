package tracker;

import java.util.Scanner;

public class CoffeeTracker {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Welcome to Coffee Tracker!");
		System.out.println("What is your name? ");
		String name = sc.next();
		System.out.println("Hello, " + name + "! Now let`s find out how much coffee you can afford.");
		
		System.out.print("How many days should coffee expenses be counted for? ");
		int days = sc.nextInt();
		
		int sum = 0;
		for (int i = 1; i <= days; i++) {
			System.out.print("Day " + i + ": how much did you spend on coffee? ");
			int cost = sc.nextInt();
			sum = sum + cost;
		}
		
		double average = sum / (double) days;
		System.out.println("For " + days + " days you spent " + sum + " dollars.");
		System.out.println("Average daily expense: " + average + " dollars.");
		
		while (true) {
			System.out.print("Enter dollars spent per day (or \"stop\" to exit): ");
			String input = sc.next();
			
			if (input.equals("stop")) {
				System.out.println("See you later, " + name + "!");
				break;
			}
			
			int cost = Integer.parseInt(input);
			
			if (cost <= 0) {
				System.out.println("Hmm... Coffee with a negative price? Skipping this day!");
				continue;
			}
			
			sum = sum + cost;
			days = days + 1;
		}
		
		if (days > 0) {
			average = sum / (double) days;
			System.out.println("Total: " + sum + " dollars for " + days + " days.");
			System.out.println("Average expense: " + average + " dollars!");
		}
		
		sc.close();
	}

}