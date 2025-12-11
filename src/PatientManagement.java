import java.util.ArrayList;
import java.util.Scanner;

public class PatientManagement {
	Scanner sc = new Scanner(System.in);
	ArrayList<Patient> patient = new ArrayList<Patient>();
	
	public static void main(String[] args) {
		PatientManagement management = new PatientManagement();
		management.menu();
		
	}
	void menu() {
		while(true) {
		System.out.println("Hospital management system");
		System.out.println("1.Add patient");
		System.out.println("2.View patient");
		System.out.println("3.Update patient");
		System.out.println("4.Search patient");
		System.out.println("5.Delete patient");
		System.out.println("6.Exit");
		System.out.println("Enter your choice :");
		int choice = sc.nextInt();
		
		switch(choice) {
		case 1:
			addPatient();
			break;
		case 2:
			viewPatient();
			break;
		case 3: 
			updatePatient();
			break;
		case 4:
			searchPatient();
			break;
		case 5:
			deletePatient();
			break;
		case 6:
			System.out.println("Thanks for using hospital management");
		}
		
		}
	}
	void addPatient() {
		System.out.println("Enter id:");
		int id = sc.nextInt();
		System.out.println("Enter name:");
		String name=sc.next();
		System.out.println("Enter disease:");
		String disease = sc.next();
		System.out.println("Enter bill:");
		double bill = sc.nextDouble();
		
		patient.add(new Patient(id, name, disease, bill));
		System.out.println("Added successfuly...");
	}
	void viewPatient() {
		for(Patient p : patient) {
			System.out.println(p);
		}
	}
	void updatePatient() {
		System.out.println("update id:");
		int upid = sc.nextInt();
		System.out.println("update name :");
		String upname = sc.next();
		System.out.println("Update disease:");
		String updiseas = sc.next();
		System.out.println("enter new bill:");
		double upbill = sc.nextDouble();
		for(Patient p : patient) {
			if(p.getId()==upid) {
				p.setId(upid);
				p.setName(upname);
				p.setDisease(updiseas);
				p.setBill(upbill);
			}else{
				System.out.println("id not found");
				break;
			}
			System.out.println("updated successfuly...");
		}
		
	}
	void searchPatient() {
		System.out.println("Enter searching id:");
		int sid = sc.nextInt();
		for(Patient p : patient) {
			if(p.getId()==sid) {
				System.out.println(patient);
			}else {
				System.out.println("id not found");
			}
		}
		
	}
	void deletePatient() {
		System.out.println("Enter id:");
		int did=sc.nextInt();
		for(int i=0; i<patient.size(); i++) {
			if(patient.get(i).getId()==did) {
				patient.remove(i);
				System.out.println("patient deleted..");
			}
		}
	}

}
