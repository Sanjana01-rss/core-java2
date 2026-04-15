class Table
{
	Team teams[]=new Team[10];
	public void getTableDetails()
	{ 
		if(teams != null) 
		{
			for(Team team : teams)
			{
				if(team != null) 
				{
					System.out.println("The Points of each team:");
					System.out.println(team.name + " " + team.numberOfMatchesPlayed + " " +team.won + " " +team.lost + " " + team.nrr + " " +team.points);	
					
					if(team.last5 != null) 
					{
						for(String last5: team.last5)
						{
							System.out.print(last5 + " ");
						}
						System.out.println();
					}
				}
			}
		}
	}
}