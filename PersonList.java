//Name: Jon Kill
//Date: 10/13/2025
//Assignment: Human Resources
//Purpose: Get data from command line and save in classes.  Implement an interface.
//FileNames: "Main.java, Person.java, PersonList.java"
//Sources: 

import java.util.ArrayList;

// PersonList interface
interface PersonList {
  public void add(Person p); 
  public Person get(int index); 
}

class PersonSet implements PersonList {
	
	//Instance variables
	protected ArrayList<Person> personSet = new ArrayList<>();
	
	//Add a person to the ArrayList
	@Override
	public void add(Person p) {
		if (personSet.contains(p)) return;
		personSet.add(p);
		return;
	}//End method add
	
	//Get and return the Person at index "index"
	@Override
	public Person get(int index) {
		return personSet.get(index);
	}//End method get
	
	//Returns the contents of the personSet, one person per line.
	public String toString() {
		String output = "";
		for (int i = 0; i < personSet.size(); i++) {
			output = output.concat(personSet.get(i).toString());
		}//Endfor
		return output;
	}//End toString*/
	
}//End classPersonSet