package oops;

public class Encapsulationclass {
	private int age;
	private String name;
	
	public int getage() {
		return age;
		
	}
	public String getname() {
		return name;
	}
	public void setage(int inputage) {
		age=inputage;
	}
	public void setname(String inputname) {
		name=inputname;
	}
	public static void main(String[] args) {
		Encapsulationclass Enc=new Encapsulationclass() ;
		Enc.setage(22);
		Enc.setname("sanjay");
		System.out.println("my name is : "+ Enc.name);
		System.out.println("my age is :"+ Enc.age);
		
		
	}
}
