//Brittany Romero, CIS406, Lab Submission: Vacation Diary Part 2
package vacationDiaryPart2;

import java.util.ArrayList;
import java.util.Scanner;

public class VacationDiaryPart2 {
	
	static class Vacation {
		String date;
		String city;
		String country;
		int days;
		String mode;
		
		Vacation(String date, String city, String country, int days, String mode) {
			this.date = date;
			this.city = city;
			this.country = country;
			this.days = days;
			this.mode = mode;
		}
	}

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		ArrayList<Vacation> diary = new ArrayList<>();
		
		while (true) {
			System.out.print("Enter Date Vacation Started (mmddyyyy) or End to quit: ");
			String dateInput = scanner.nextLine().trim();
			
			if (dateInput.equalsIgnoreCase("end")) {
				break;
			}
			
			System.out.print("Enter City Visited: ");
			String city = scanner.nextLine().trim();
			
			System.out.print("Enter Country Visited: ");
			String country = scanner.nextLine().trim();
			
			System.out.print("Enter number of days: ");
			int days = Integer.parseInt(scanner.nextLine().trim());
			
			System.out.print("Enter Mode of Travel (car, airplane, ship, train, bus): ");
			String mode = scanner.nextLine().trim();
			
			diary.add(new Vacation(dateInput, city, country, days, mode));
		}
		
		System.out.println("\n============================== Vacation Diary ==============================");
		System.out.printf("%-16s %-16s %-16s %-8s %-12s%n", "Date", "City", "Country", "Days", "Mode");
		System.out.println("==============================================================================");
		
		for (Vacation v : diary) {
			String formattedDate = v.date;
			if (v.date.length() == 8) {
				formattedDate = v.date.substring(0, 2) + "/" +
								v.date.substring(2, 4) + "/" +
								v.date.substring(4);
			}
			
			System.out.printf("%-16s %-16s %-16s %-8d %-12s%n", formattedDate, v.city, v.country, v.days, v.mode);
						
		}
		
		System.out.println("==============================================================================");
		System.out.println("\nBye!!!");
		
		scanner.close();

	}

}
