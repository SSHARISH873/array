package Connection;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StudentDAO {

		static Connection conn = null;
		static Statement stm = null;
		static {
			try {
				try {
					conn = Myconn.getConnection();
					stm = conn.createStatement();
				} catch (ClassNotFoundException e) {
					e.printStackTrace();
				}
			} catch (SQLException e) {
				System.out.println(e.getMessage());
				e.printStackTrace();
			}
		}

		public static void createTable(BufferedReader br) throws SQLException, IOException {
			stm.execute("Create table Student1"+ "(" + "S_regNo number Primary key" + "," + "S_name varchar(25)" + ","
					+ "s_per number(10,2)" + "," + "S_address varchar(20)" + ")");
			System.out.println("Table Created Successfully...");
		}

		public static void insertRecords(BufferedReader br) throws NumberFormatException, IOException, SQLException {
			do {
				System.out.println("Enter Student regno: ");
				int regno = Integer.parseInt(br.readLine());
				System.out.println("Enter Student name: ");
				String name = br.readLine();
				System.out.println("Enter the Student percentage: ");
				float per = Float.parseFloat(br.readLine());
				System.out.println("Enter the Student Address: ");
				String add = br.readLine();
				stm.executeUpdate("Insert into Student1(S_regNo,S_name,S_per,S_address)values(" + regno + ",'" + name + "',"
						+ per + ",'" + add + "')");
				System.out.println("Employee inserted Successfully...");

				System.out.println("One more Student[Yes/No]?:");
			} while (br.readLine().equalsIgnoreCase("Yes"));
			Student.main(null);
		}

		public static void printRecords(BufferedReader br) throws SQLException, NumberFormatException, IOException {

			do {
				System.out.println("Do you want to print which Column Records");
				System.out.println("1. S_regNo");
				System.out.println("2. S_name");
				System.out.println("3. S_per");
				System.out.println("4. S_address");
				System.out.println("5. All Student Records");
				System.out.println("Enter your choice: ");
				int choice = Integer.parseInt(br.readLine());
				switch (choice) {
				case 1:
					ResultSet rs1 = stm.executeQuery("select S_regNo from Student1");
					while (rs1.next()) {
						System.out.println(rs1.getString(1));
					}
					break;

				case 2:
					ResultSet rs2 = stm.executeQuery("select S_name from Student1");
					while (rs2.next()) {
						System.out.println(rs2.getString(1));
					}
					break;

				case 3:
					ResultSet rs3 = stm.executeQuery("select S_per from Student1");
					while (rs3.next()) {
						System.out.println(rs3.getString(1));
					}
					break;

				case 4:
					ResultSet rs4 = stm.executeQuery("select S_address from Student1");
					while (rs4.next()) {
						System.out.println(rs4.getString(1));
					}
					break;
					
				case 5:
					ResultSet rs = stm.executeQuery("select * from Student1");

					while (rs.next()) {
						System.out.println(
								rs.getString(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getString(4));
					}
					break;

				default:
					System.out.println("Invalid choice");
				}
				System.out.println("Do you want to continue[Yes/No]");

			} while (br.readLine().equalsIgnoreCase("yes"));
			Student.main(null);
		}
		
		public static void printPercentage(BufferedReader br) throws NumberFormatException, IOException, SQLException {
			do {
			System.out.println("1. Print student records greater than given percentage");
			System.out.println("2. Print student records less than given percentage");
			System.out.println("3. Print student records equal to given percentage");
			System.out.println("Enter the choice: ");
			int choice=Integer.parseInt(br.readLine());
			switch(choice) {
			case 1:
				System.out.println("Enter the Percentage");
				float perc=Float.parseFloat(br.readLine());
				ResultSet rs =stm.executeQuery("select * from student1 where S_per >"+perc);
				while(rs.next())
				{
					System.out.println(rs.getString(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getString(4));
				}
				break;
				
			case 2:
				System.out.println("Enter the Percentage");
				float perc1=Float.parseFloat(br.readLine());
				ResultSet rs1 =stm.executeQuery("select * from student1 where S_per <"+perc1);
				while(rs1.next())
				{
					System.out.println(rs1.getString(1) + " " + rs1.getString(2) + " " + rs1.getString(3) + " " + rs1.getString(4));
				}
				break;
				
			case 3:
				System.out.println("Enter the Percentage");
				float perc2=Float.parseFloat(br.readLine());
				ResultSet rs2 =stm.executeQuery("select * from student1 where S_per ="+perc2);
				if(rs2.next()) {
				while(rs2.next())
				{
					System.out.println(rs2.getString(1) + " " + rs2.getString(2) + " " + rs2.getString(3) + " " + rs2.getString(4));
				}
				}else
					System.out.println("No such percentage is equal to this percentage: "+perc2);
				break;
				
				default:
					System.out.println("Invalid choice");
			}System.out.println("Do you want to continue[yes/no]");
			}while(br.readLine().equalsIgnoreCase("yes"));
			Student.main(null);
		}

		public static void updateRecords(BufferedReader br) throws IOException, SQLException {
			do {
				System.out.println("----Which record do you want to update----");
				System.out.println("1. S_name");
				System.out.println("2. S_per");
				System.out.println("3. S_address");
				System.out.println("Enter your choice: ");
				int choice = Integer.parseInt(br.readLine());
				switch (choice) {
				case 1:
					System.out.println("Enter the Name: ");
					String name = br.readLine();
					System.out.println("Enter the RegNo to update Name: ");
					Integer regno1 = Integer.parseInt(br.readLine());

					int rowsAffected1 = stm
							.executeUpdate("Update Student1 Set S_name ='" + name + "'Where S_regNo =" + regno1 + "");
					System.out.println("Rows Affected " + rowsAffected1);
					if (rowsAffected1 == 1)
						System.out.println("Updated successfully...");
					else
						System.out.println("Invalid RegNo");
					break;

				case 2:
					System.out.println("Enter the Percentage: ");
					float per = Float.parseFloat(br.readLine());
					System.out.println("Enter the RegNo to update Percentage: ");
					Integer regno2 = Integer.parseInt(br.readLine());

					int rowsAffected2 = stm
							.executeUpdate("Update Student1 Set S_per =" + per + "Where S_regNo =" + regno2 + "");
					System.out.println("Rows Affected " + rowsAffected2);
					if (rowsAffected2 == 1)
						System.out.println("Updated successfully...");
					else
						System.out.println("Invalid RegNo");
					break;

				case 3:
					System.out.println("Enter the Address: ");
					String add = br.readLine();
					System.out.println("Enter the RegNo to update Percentage: ");
					Integer regno3 = Integer.parseInt(br.readLine());

					int rowsAffected3 = stm
							.executeUpdate("Update Student1 Set S_address ='" + add + "'Where S_regNo =" + regno3 + "");
					System.out.println("Rows Affected " + rowsAffected3);
					if (rowsAffected3 == 1)
						System.out.println("Updated successfully...");
					else
						System.out.println("Invalid RegNo");
					break;
				default:
					System.out.println("Invalid choice");
				}
				System.out.println("Do you want to continue[Yes/No]");
			} while (br.readLine().equalsIgnoreCase("yes"));
			Student.main(null);
		}

		public static void deleteRecords(BufferedReader br) throws SQLException, NumberFormatException, IOException {
			do {
				System.out.println("Do you Want to delete which Student Details");
				ResultSet rs1 = stm.executeQuery("select S_regNo from Student1");
				while (rs1.next()) {
					System.out.println(rs1.getString(1));
				}
				System.out.println("Enter the regNo you want to delete");
				int regNo = Integer.parseInt(br.readLine());
				int rowAffected = stm.executeUpdate("Delete from Student1 where S_regNo =" + regNo);
				System.out.println("Row Affected: " + rowAffected);
				if (rowAffected == 1) {
					System.out.println("Deleted Successfully...");
				} else {
					System.out.println("Invalid regNo");
				}
				System.out.println("Do you want to delete  more[Yes/No]");
			} while (br.readLine().equalsIgnoreCase("yes"));
			Student.main(null);
			System.out.println("ThankYou!");
		}

		public static void dropTable(BufferedReader br) throws SQLException {

			stm.execute("drop table Student1");
			System.out.println("Table dropped Successfully");
			conn.close();
			stm.close();
		}
	}

