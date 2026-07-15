package Project1;

public class EmployeeManagement {
	public static void main(String [] args) {
		String [][] arr = {
				{"1001", "Ashish", "01/04/2009", "e", "R&D", "20000","8000", "3000"},
				{"1002", "Sushma", "23/08/2012", "c", "PM" ,"30000", "12000", "9000"},
				{"1003", "Rahul", "12/11/2008", "k", "Acct", "10000", "8000" ,"1000"},
				{"1004", "Chahat", "29/01/2013", "r", "FrontDesk" ,"12000" ,"6000" ,"2000"},
				{"1005", "Ranjan", "16/07/2005", "m","Engg", "50000", "20000", "20000"},
				{"1006", "Suman", "1/1/2000", "e", "Manufacturing", "23000", "9000", "4400"},
				{"1007", "Tanmay", "12/06/2006", "c", "PM", "29000", "12000", "10000"}
		};
		
		int id = Integer.parseInt(args[0]);
		boolean found = false;
		
		for(int i = 0; i<arr[i][0].length();i++) {
			if(Integer.parseInt(arr[i][0]) == id) {
				found = true;
				
				char code = arr[i][3].charAt(0);
				String designation = "";
				int da = 0 ;
				
				switch(code) {
				case 'e':
					designation = "Engineer";
					da = 20000;
					break;
				case 'c':
					designation = "Consultant";
					da = 32000;
					break;
				case 'k':
					designation = "Clerk";
					da = 12000;
					break;
				case 'r':
					designation = "Receptionist";
					da = 15000;
					break;
				case 'm':
					designation = "Manager";
					da = 40000;
					break;
				}
				
				int basic = Integer.parseInt(arr[i][5]);
				int hra = Integer.parseInt(arr[i][6]);
				int it = Integer.parseInt(arr[i][7]);
				
				int salary = basic + hra + da - it;
				
				System.out.println("EmpNo\tEmpName\tDepartment\tDesignation\tSalary");
				System.out.println(arr[i][0]+"\t"+arr[i][1]+"\t"+arr[i][4]+"\t"+designation+"\t"+salary);
				
				
			}
			
		}
		  
	}
}

