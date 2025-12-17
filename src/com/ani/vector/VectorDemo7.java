package com.ani.vector;

import java.util.Iterator;
import java.util.List;
import java.util.Vector;

record player(Integer id, String name, Double basicPrice)
{
	
}

class IPLTeam
{
	private String teamName;
	private List<player> listOfPlayers;
	
	public IPLTeam(String teamName)
	{
		this.teamName = teamName;
		listOfPlayers = new Vector<player>();	// Composition	
	}
	
	
	public void addPlayer(player player)
	{
		listOfPlayers.add(player);
	}
	
	public void displayListOfPlayers()
	{
		System.out.println("List of players in "+teamName+" team :");
		listOfPlayers.forEach(System.out::println);
	}
	
	
	
	 
	public void removePlayerBasedOnThePrice()
	{
		
		/*
		 * 
		 * This logic is OK for deleting only one object

		for(player player : listOfPlayers)
		{
			if(player.basicPrice()>5000)
			{
				listOfPlayers.remove(player);
				break;
			}
		}
		*/
		
		Iterator<player> iterator = listOfPlayers.iterator();
		
		while(iterator.hasNext())
		{
			player player = iterator.next();
			
			if(player.basicPrice()>5000)
			{
				iterator.remove();
			}
		}
	}
}


public class VectorDemo7 
{
	public static void main(String[] args) {
		IPLTeam team = new IPLTeam("SRH");
		
		team.addPlayer(new player(23, "pet commis", 6700D));
		team.addPlayer(new player(25, "Abhishek", 5000D));
		team.addPlayer(new player(29, "Head", 6000D));
		team.addPlayer(new player(21, "Nitesh", 4500D));
		
		team.displayListOfPlayers();
		team.removePlayerBasedOnThePrice();
		System.out.println("After removing the players based on the price");
		team.displayListOfPlayers();
		
		
	}
}
 