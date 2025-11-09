/*
This code is provided to give you a
starting place. It should be modified.
No further imports are needed.
To earn full credit, you must also
answer the following questions:

Q1: Car and Engine are related
by which, Inheritance or Composition? Composition

Q2: Color and Red are related
by which, Inheritance or Composition? Inheritance

Q3: Shirt and Clothing are related
by which, Inheritance or Composition? Inheritance

Q4: Furniture and Desk are related
by which, Inheritance or Composition? Inheritance

Q5: CellPhone and Battery are related
by which, Inheritance or Composition? Composition

*/

//Name: Jon Kill
//Date: 10/13/2025
//Assignment: Human Resources
//Purpose: Get data from command line and save in classes.  Implement an interface.
//FileNames: "Main.java, Person.java, PersonList.java"
//Sources: 

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.io.FileNotFoundException;

public class Main 
{
	public static void main(String[] args) 
	{
		//Create a PersonList as a test
		PersonList personnel = new PersonSet();
		String filename = "";
		 //Check to see if we have an argument provided on the command line.  If not, quit the program.
		 if (args.length > 0) {
            filename = args[0];
			
		 } else {
            System.out.println("Qutting... Provide an input filename on the command line.");
			System.exit(0);
		 }
		//Can we create a Person object?  Yes.
		Person p1 = new Person("Jon", 90, 91);
		
		//Try to read in the input
		try {
			//Open the file 
            File file = new File(filename);
			Scanner scan = new Scanner(file);
			//Pass over the first line
            String line = scan.nextLine();
			//Loop through the input and save each line of data as a Person in a PersonSet
			System.out.println("Printing raw data from file...\n\n");
			while (scan.hasNext()) {
				String name = scan.next();
				double height = scan.nextDouble();
				double weight = scan.nextDouble();
				Person tempPerson = new Person(name, height, weight);
				//Print each line so we know it's been read in.
				System.out.println(tempPerson.toString());
				personnel.add(tempPerson);
			}//End while
		} catch (FileNotFoundException e) {
            System.out.println("Did not find input file: " + e.getMessage());
		}//End Read in input try/catch block
		
		//For part II...
		//System.out.println(personnel.toString());
		
		
		/*try
		{	
			FileWriter fileWriterOrder = new FileWriter("outputfile.txt");
			fileWriterOrder.write("testing");
			fileWriterOrder.close();
		}
		catch(IOException e)
		{
			e.printStackTrace();
			System.out.println(e);
			System.exit(1);
		}*/
	}
}
