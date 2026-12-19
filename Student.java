package StudentProject;

public class Student {
	private int sid;
	private String name;
	private int age;
	private String course;
	private double percentage;
	private String yop;
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public double getPercentage() {
		return percentage;
	}
	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}
	public String getYop() {
		return yop;
	}
	public void setYop(String yop) {
		this.yop = yop;
	}
	@Override
	public String toString() {
		return "Student :" + sid + "\nName :" + name + "\nAge :" + age + "\nCourse :" + course + "\npercentage :"
				+ percentage + "\nYop :" + yop ;
	}	
}
