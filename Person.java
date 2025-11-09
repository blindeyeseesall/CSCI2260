//Name: Jon Kill
//Date: 10/13/2025
//Assignment: Human Resources
//Purpose: Get data from command line and save in classes.  Implement an interface.
//FileNames: "Main.java, Person.java, PersonList.java"
//Sources: 

public class Person {

	//Instance variables
	private String name;
	private double height, weight;
	
	//default contstructor
	Person (String nm, double h, double w) {
		this.name = nm;
		this.height = h;
		this.weight = w;
	}
	
	//Public getters
	public String getName() {
		return this.name;
	}
	public double getHeight() {
		return this.height;
	}
	public double getWeight () {
		return this.weight;
	}
	
	//Prints out the header and line data
	@Override
	public String toString() {
		return this.name + " " + this.height + " " + this.weight + "\n";
	}//End toString
	
	@Override
	public boolean equals(Object o)	{
		//if Object o is null then return false
		if (o == null) return false;

		//if Object o == this then return true
		if (o == this) return false;

		//if Object o is not an instance of Person then return false
		if (!(o instanceof Person)) return false;

		//Declare a new variable of type Person (perhaps named p) 
		//	and assign it to Object o cast as type Person
		Person p = (Person) o;

		//if Person p has the same name, height, and weight as 
		//	this then return true
		//else return false
		if ( p.getName().equals(name) &&
			 p.getHeight() == height &&
			 p.getWeight() == weight )
			return true;
		else
			return false;
			 
	}


}