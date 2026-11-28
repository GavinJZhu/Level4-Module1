package _03_Switch_Statement_Practice;

import javax.swing.JOptionPane;

public class CustomButtonOptionPanes {
	public static void main(String[] args) {
		String[] options = { "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday" };

		int input = JOptionPane.showOptionDialog(null, "Choose a day of the week", "Custom Buttons", 0, -1, null,
				options, 0);

		String choice = options[input];
		
		//use a switch statement to do something cool for each option
		switch (choice) {
			case "Sunday":
				System.out.println("like a 7/10 day");
				break;
			case "Monday":
				System.out.println("like a 4/10 day");
				break;
			case "Tuesday":
				System.out.println("like a 3/10 day");
				break;
			case "Wednesday":
				System.out.println("like a 5/10 day");
				break;
			case "Thursday":
				System.out.println("like a 6/10 day");
				break;
			case "Friday":
				System.out.println("like a 7.1/10 day");
				break;
			case "Saturday":
				System.out.println("like a 8/10 day");
				break;
		}
	}
}
