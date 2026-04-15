class Ipl
{
	Season seasons[]=new Season[5]; 
	
	public void getIplDetails()
	{	
		for(Season season : seasons)
		{
			if(season != null) 
			{
				System.out.println("----------------------");
				season.getSeasonDetails();
				System.out.println("----------------------");
			}
		}
	}
}