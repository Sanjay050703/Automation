package oops;

public class Employee {
int Emplid;
String Ename;
String Ejob;
int Esal;

Employee(int Emplid,String Ename ,String Ejob,int Esal){
	this.Emplid=Emplid;
	this.Ename=Ename;
    this.Ejob=Ejob;
    this.Esal=Esal;
    
    } {
	
}
void Display() {
System.out.println(Emplid);
System.out.println(Ename);
System.out.println(Ejob);
System.out.println(Esal);

}void Show(){
	System.out.println("new Employee");
	
}
public static void main(String[] args) {

	Employee Emp= new Employee(123,"sanjay","tester",30000);
	Emp.Display();
	Emp.Show();
}


}
	