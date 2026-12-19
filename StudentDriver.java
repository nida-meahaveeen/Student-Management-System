package StudentProject;

public class StudentDriver {
	public static void main(String[] args) {
		while(true) {
			System.out.println("1. Register \n2. Login \n3. Exit");
			int ch=StudentController.sc.nextInt();
			switch(ch) {
			case 1 -> StudentController.doRegister();
			case 2 -> {
				if(StudentController.isLoginSuccess()) {
					boolean check = true;
					while(check) {
						System.out.println("1. Add Student \n2. View Student \n3. Update Student \n4. Delete Student \n5. Sort Student by Name \n6. Sort Student by Percentage \n7. Display Topper \n8. Display Student by Course \n9. Logout");
						ch = StudentController.sc.nextInt();
						switch(ch) {
						case 1 -> StudentController.add();
						case 2 -> StudentController.viewStudent();
						case 3 -> StudentController.updateStudent();
						case 4 -> StudentController.deleteStudent();
						case 5 -> StudentController.sortOnName();
						case 6 -> StudentController.sortOnPercentage();
						case 7 -> StudentController.topper();
						case 8 -> StudentController.displayByCourse();
						case 9 -> {
							System.out.println("Logout Successful...!");
							check = false;
						}
						}
					}
				}else
					System.out.println("Invalid Credentials...!");
			}
			case 3 -> {
				System.out.println("🙏🙏🙏 Thank You 🙏🙏🙏");
			    return;
		    }
			}
		}
	}
}
