package h2;

import java.util.ArrayList;

public class Bus {

	public ArrayList<Passenger> passengers = new ArrayList<>();
	
	public Bus()
	{
		this.passengers = new ArrayList<>();
	}
	
	public void enterBus(Passenger p)
	{
			this.passengers.add(p);
	}
	
	private void exitBus()
	{
		for(int i = passengers.size() -1; i >= 0; i--)	//rückwerts, da beim löschen die..
		{												//Elemente verschobene werden
			Passenger p = this.passengers.get(i);
			
			if(p.visited == p.planned)					
			{
				this.passengers.remove(i);
			}
		}
		
	}
	
	public void nextStop(Passenger[] boarding)
	{
		for(int i = 0; i < passengers.size(); i++)
		{
			Passenger p = this.passengers.get(i);
			
			p.visited += 1;
		}
		
		exitBus();
		
		for(int i = 0; i < boarding.length; i++)
		{
			this.passengers.add(boarding[i]);
		}
	}
	
	public void nextStop()
	{
		for(int i = 0; i < passengers.size(); i++)
		{
			Passenger p = this.passengers.get(i);
			
			p.visited += 1;
		}
		
		exitBus();
		
		//oder einfach nextStop(Passenger[] boarding) aufrufen mit leerem Array...
	}
	
	public ArrayList<Passenger> findPassengersWithoutTickets()
	{
		ArrayList<Passenger> removed = new ArrayList<>();
		
		for(int i = 0; i < this.passengers.size(); i++)
		{
			Passenger p = this.passengers.get(i);
						
			
			if(p.ticket == false)
			{
				removed.add(p);
				
				this.passengers.remove(i);
				i--;
				
			}
		}
		
		return removed;
	}
	
	public void transferPassengers(Bus otherBus, String[] passengerNames)
	{
		for(int i = 0; i < this.passengers.size(); i++)
		{
			Passenger p = this.passengers.get(i);
						
			
			for(int j = 0; j < passengerNames.length; j++)
			{
				 if (p.name.equals(passengerNames[j])) 
				 {
					 otherBus.enterBus(p);
					 
					 this.passengers.remove(i);
					 i--;
					 break;
				 }
			 }
				
			}
			
			
		}
		
	
	
}
