package oops;

public class Encapsulation {
	private int rollnumber;
	private String name;
	public int getRollnumber() {
		return rollnumber;
	}
	public void setRollnumber(int rollnumber) {
		this.rollnumber = rollnumber;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	boolean isAttended;
	

		// encapsulation is a mechanism of wrapping the data and code acting on the data(methods) togrther as a single unit.
		public Encapsulation(int rollnumber) {
			this.rollnumber=rollnumber;
		}
		public void setStudentAttendence(boolean flag) {
			isAttended=flag;
			System.out.println("teacher assigned");
			
		}
		public boolean getStudentAttendence() {
			System.out.println("Teacher accessed");
			return isAttended;
		}



}
