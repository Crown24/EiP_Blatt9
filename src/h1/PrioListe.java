package h1;

import java.util.ArrayList;

public class PrioListe {

	public ArrayList<Patient> myList = new ArrayList<>();
	
	public void addPatient(Patient p)
	{
		if(myList.isEmpty())
		{
			myList.add(p);
			return;
		}
		
		for(int i = 0; i < myList.size(); i++)
		{
			if(p.prio < myList.get(i).prio)
			{
				myList.add(i, p);
			}
			
		}
		myList.add(p);
	}
	
	public Patient getNextPatient()
	{
		
		Patient erster = this.myList.get(0);		 //oder myList.getFirst();
		
		this.myList.remove(0);
		
		return erster;
	}
	
	public int getPosition(Patient p)
	{
		
		for(int i = 0; i < myList.size(); i++)
		{
			if(p == this.myList.get(i))
			{
				return i;
			}
		}
		return -1;		
	}
	
}
