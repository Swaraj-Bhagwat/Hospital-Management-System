package hospitalcrud;
import java.util.Scanner;

public class HospitalDriver {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean flag = true;
		
		while(flag){
			System.out.println("\n1.Insert \n2.Update \n3.Delete \n4.Read \n5.Exit");
			System.out.println("Enter your choice: ");
			int choice = sc.nextInt();
			
			switch(choice){
			
			case 1:
			{
				HospitalRepo.insertHospital();
				System.out.println("==============Data Inserted==================");
			}
				break;
			
			case 2:
			{
				HospitalRepo.updateHospital();
				System.out.println("=============Data Updated================");
			}
				break;
				
			case 3:
			{
				HospitalRepo.deleteHospital();
				System.out.println("=============Data Deleted================");
			}
				break;
			case 4:
			{
				HospitalRepo.readHospital();
				System.out.println("==========Data Read===================");
			}
				break;
			case 5:
			{
				System.out.println("Do you want to Exit? \n1.yes \n2.no");
				int a = sc.nextInt();
				if(a==1) {
					flag = false;
					System.out.println("Thankyou.....!");
				}else
					continue;
				
			}
				break;
				
			default:
				System.out.println("Invalid Choice");
				break;
				
			}
			
		}
	}

}
