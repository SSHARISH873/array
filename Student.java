package Connection;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.SQLException;

public class Student {
	public static void main(String[] args) throws NumberFormatException, IOException, SQLException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		do {
			System.out.println("------------Welcome to Student Management System-----------");
			System.out.println("1. Create Student table");
			System.out.println("2. Insert records to Student table");
			System.out.println("3. Print the Student records");
			System.out.println("4. Print percentage");
			System.out.println("5. Update the Student Records");
			System.out.println("6. Delete the Student Records");
			System.out.println("7. Drop the Table");
			System.out.println("8. Exit");
			System.out.println("Enter your choice");
			int choice = Integer.parseInt(br.readLine());
			switch (choice) {
			case 1:
				StudentDAO.createTable(br);
				break;

			case 2:
				StudentDAO.insertRecords(br);
				break;
				
			case 3:
				StudentDAO.printRecords(br);
				break;
				
			case 4:
				StudentDAO.printPercentage(br);
				break;
			
				
			case 5:
				StudentDAO.updateRecords(br);
				break;
				
			case 6:
				StudentDAO.deleteRecords(br);
				break;
				
			case 7:
				StudentDAO.dropTable(br);
				break;
			
			case 8:
				System.out.println("Thank You!");
				return;
				default:
					System.out.println("Invalid choice");
					main(args);
			}
		} while (br.readLine().equalsIgnoreCase("Yes"));
	}

}

