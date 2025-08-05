package oops;
class animal{
	void Eat() {
		System.out.println("animal is eating");
	}
}
	class Dog extends animal{
		void bark() {
			System.out.println("dog is braking");
		}
		
	}

public class inheritance {
	public static void main(String[] args) {
		Dog obj=new Dog();
		obj.Eat();
		obj.bark();
	}

}
