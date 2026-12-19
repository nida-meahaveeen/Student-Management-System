package StudentProject;
import java.util.*;
public class StudentController {
	public static Scanner sc= new Scanner(System.in);
	public static List<Student> students= new ArrayList();
	public static List<Student> copyStudents= new ArrayList();
	public static List<Counselor> counselors= new ArrayList();
	
	public static void doRegister() {
		Counselor counselor = new Counselor();
		System.out.println("Enter User ID : ");
		counselor.setUserId(sc.next());
		System.out.println("Enter Password : ");
		counselor.setPwd(sc.next());
		counselors.add(counselor);
		System.out.println("Registeration Successfull...!");
		
	}
	
	public static boolean isLoginSuccess() {
		System.out.print("Login ID : ");
		String id=sc.next();
		System.out.print("Login Password : ");
		String pwd=sc.next();
		for(Counselor c : counselors) {
			if(c.getUserId().equals(id) && c.getPwd().equals(pwd))
				return true;
		}
		return false;
	}
	
	public static void add() {
		Student s=new Student();
		System.out.print("Student ID : ");
		s.setSid(sc.nextInt());
		System.out.print("Student Name : ");
		s.setName(sc.next());
		System.out.print("Student Age : ");
		s.setAge(sc.nextInt());
		System.out.print("Student Course : \n1. Java Fullstack \n2. Software Testing");
		int ch=sc.nextInt();
		switch(ch) {
		case 1 -> s.setCourse("Java Fullstack");
		case 2 -> s.setCourse("Software Testing");
		}
		System.out.print("Student Percentage : ");
		s.setPercentage(sc.nextDouble());
		System.out.print("Student YOP : ");
		s.setYop(sc.next());
		students.add(s);
		System.out.print("Student Registration Successfull...!");
	}
	
	public static void viewStudent() {
		System.out.print("Student ID : ");
		int sid = sc.nextInt();
		for(Student s : students) {
			if(s.getSid() == sid) {
				System.out.println(s);
				return;
			}
		}
		System.out.println("Student not found...!");
	}
	
	public static void updateStudent() {
		System.out.print("Student ID : ");
		int sid = sc.nextInt();
		for(Student s : students) {
			if(s.getSid() == sid) {
				System.out.print("1. Name \n2. Age \n3. Course \n4. Percentage \n5. YOP");
				int ch=sc.nextInt();
				switch(ch) {
				case 1 -> {
					System.out.print("Student Name : ");
					s.setName(sc.next());
				}
				case 2 -> {
					System.out.print("Student Age : ");
					s.setAge(sc.nextInt());
				}
                case 3 -> {
                	System.out.print("Student Course : \n1. Java Fullstack \n2. Software Testing");
            		ch=sc.nextInt();
            		switch(ch) {
            		case 1 -> s.setCourse("Java Fullstack");
            		case 2 -> s.setCourse("Software Testing");
            		}
				}
                case 4 -> {
                	System.out.print("Student Percentage : ");
            		s.setPercentage(sc.nextDouble());
                }
                case 5 -> {
                	System.out.print("Student YOP : ");
            		s.setYop(sc.next());
                }
				}
				System.out.println("Student details Updated Successfull...!");
				return;
			}
		}
		System.out.println("Student not found...!");
	}
	public static void deleteStudent() {
		System.out.print("Student ID : ");
		int sid = sc.nextInt();
		Iterator<Student> itr = students.iterator();
		while(itr.hasNext()) {
			Student s=itr.next();
			if(s.getSid() == sid) {
				itr.remove();
				System.out.println("Student removed successfull...!");
			}
		}
	}
	
	public static void sortOnName() {
		copyStudents.addAll(students);
		Comparator com = (s1, s2) -> ((Student) s1).getName().compareTo(((Student) s2).getName());
		Collections.sort(copyStudents, com);
		System.out.println(copyStudents);
		copyStudents.clear();
	}
	public static void sortOnPercentage() {
		copyStudents.addAll(students);
		Comparator com = (s1, s2) -> (int)(((Student) s2).getPercentage()- ((Student) s1).getPercentage());
		Collections.sort(copyStudents, com);
		System.out.println(copyStudents);
		copyStudents.clear();
	}
	public static void topper() {
		copyStudents.addAll(students);
		Comparator com = (s1, s2) -> (int)(((Student) s2).getPercentage()- ((Student) s1).getPercentage());
		Collections.sort(copyStudents, com);
		System.out.println("Topper : "+copyStudents.get(0).getName());
	}
	
	public static void displayByCourse() {
		List<Student> jfs= new ArrayList();
		List<Student> st= new ArrayList();
		for(Student s : students) {
			if(s.getCourse().equals("Java Fullstack"))
				jfs.add(s);
			else
				st.add(s);
		}
		System.out.println("1. Java Fullstack \n2. Software Testing");
		int ch=sc.nextInt();
		switch(ch) {
		case 1 ->{
			for(Student s : jfs) {
				System.out.println(s.getName() + " : " + s.getCourse());
			}
		}
        case 2 ->{
        	for(Student s : st) {
				System.out.println(s.getName() + " : " + s.getCourse());
			}
		}	
        
		}
	}
	
}