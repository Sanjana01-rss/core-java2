class IplExecutor
{
	public static void main(String[] ie)
	{
		String rr[]={"won","won","won","won","no"};
		String pbks[]={"won","won","draw","won","not played"};
		String rcb[]={"won","won","loss","won","not played"};
		String srh[]={"loss","won","loss","loss","won"};
		String dc[]={"won","won","loss","loss","not played"};
		String gt[]={"loss","loss","won","won","not played"};
		String lsg[]={"loss","won","won","loss","not played"};
		String mi[]={"won","loss","loss","loss","not played"};
		String csk[]={"loss","loss","loss","won","not played"};
		String kkr[]={"loss","loss","draw","loss","not played"};
			
		
		Team teamOne=new Team();
		teamOne.name="RR";
		teamOne.numberOfMatchesPlayed=5;
		teamOne.won=4;
		teamOne.lost=1;
		teamOne.nrr=0.889;
		teamOne.points=8;
		teamOne.last5=rr;
		
		Team teamTwo=new Team();
		teamTwo.name="PBKS";
		teamTwo.numberOfMatchesPlayed=4;
		teamTwo.won=3;
		teamTwo.lost=0;
		teamTwo.nrr=0.720;
		teamTwo.points=7;
		teamTwo.last5=pbks;
		
		Team teamThree=new Team();
		teamThree.name="RCB";
		teamThree.numberOfMatchesPlayed=4;
		teamThree.won=3;
		teamThree.lost=1;
		teamThree.nrr=1.148;
		teamThree.points=6;
		teamThree.last5=rcb;
		
		Team teamFour=new Team();
		teamFour.name="SRH";
		teamFour.numberOfMatchesPlayed=5;
		teamFour.won=2;
		teamFour.lost=3;
		teamFour.nrr=0.576;
		teamFour.points=4;
		teamFour.last5=srh;
		
		Team teamFive=new Team();
		teamFive.name="DC";
		teamFive.numberOfMatchesPlayed=4;
		teamFive.won=2;
		teamFive.lost=2;
		teamFive.nrr=0.322;
		teamFive.points=4;
		teamFive.last5=dc;
		
		Team teamSix=new Team();
		teamSix.name="GT";
		teamSix.numberOfMatchesPlayed=4;
		teamSix.won=2;
		teamSix.lost=2;
		teamSix.nrr=0.029;
		teamSix.points=4;
		teamSix.last5=gt;
		
		Team teamSeven=new Team();
		teamSeven.name="LSG";
		teamSeven.numberOfMatchesPlayed=4;
		teamSeven.won=2;
		teamSeven.lost=2;
		teamSeven.nrr=0.427;
		teamSeven.points=4;
		teamSeven.last5=lsg;
		
		Team teamEight=new Team();
		teamEight.name="MI";
		teamEight.numberOfMatchesPlayed=4;
		teamEight.won=1;
		teamEight.lost=3;
		teamEight.nrr=0.772;
		teamEight.points=2;
		teamEight.last5=mi;
		
		Team teamNine=new Team();
		teamNine.name="CSK";
		teamNine.numberOfMatchesPlayed=4;
		teamNine.won=1;
		teamNine.lost=3;
		teamNine.nrr=1.532;
		teamNine.points=2;
		teamNine.last5=csk;
		
		Team teamTen=new Team();
		teamTen.name="KKR";
		teamTen.numberOfMatchesPlayed=4;
		teamTen.won=0;
		teamTen.lost=3;
		teamTen.nrr=1.315;
		teamTen.points=1;
		teamTen.last5=kkr;
		
		
		Team teamOne1=new Team();
		teamOne1.name="PBKS";
		teamOne1.numberOfMatchesPlayed=14;
		teamOne1.won=9;
		teamOne1.lost=4;
		teamOne1.nrr=0.372;
		teamOne1.points=19;
		teamOne1.last5=pbks;
		
		Team teamTwo1=new Team();
		teamTwo1.name="RCB";
		teamTwo1.numberOfMatchesPlayed=14;
		teamTwo1.won=9;
		teamTwo1.lost=4;
		teamTwo1.nrr=0.301;
		teamTwo1.points=19;
		teamTwo1.last5=rcb;
		
		Team teamThree1=new Team();
		teamThree1.name="GT";
		teamThree1.numberOfMatchesPlayed=14;
		teamThree1.won=9;
		teamThree1.lost=5;
		teamThree1.nrr=0.254;
		teamThree1.points=18;
		teamThree1.last5=gt;
		
		Team teamFour1=new Team();
		teamFour1.name="MI";
		teamFour1.numberOfMatchesPlayed=14;
		teamFour1.won=8;
		teamFour1.lost=6;
		teamFour1.nrr=1.142;
		teamFour1.points=16;
		teamFour1.last5=mi;
		
		Team teamFive1=new Team();
		teamFive1.name="DC";
		teamFive1.numberOfMatchesPlayed=14;
		teamFive1.won=7;
		teamFive1.lost=6;
		teamFive1.nrr=0.011;
		teamFive1.points=15;
		teamFive1.last5=dc;
		
		Team teamSix1=new Team();
		teamSix1.name="SRH";
		teamSix1.numberOfMatchesPlayed=14;
		teamSix1.won=6;
		teamSix1.lost=7;
		teamSix1.nrr=0.241;
		teamSix1.points=13;
		teamSix1.last5=srh;
		
		Team teamSeven1=new Team();
		teamSeven1.name="LSG";
		teamSeven1.numberOfMatchesPlayed=14;
		teamSeven1.won=6;
		teamSeven1.lost=8;
		teamSeven1.nrr=0.376;
		teamSeven1.points=12;
		teamSeven1.last5=lsg;
		
		Team teamEight1=new Team();
		teamEight1.name="KKR";
		teamEight1.numberOfMatchesPlayed=14;
		teamEight1.won=5;
		teamEight1.lost=7;
		teamEight1.nrr=0.305;
		teamEight1.points=12;
		teamEight1.last5=kkr;
		
		Team teamNine1=new Team();
		teamNine1.name="RR";
		teamNine1.numberOfMatchesPlayed=14;
		teamNine1.won=4;
		teamNine1.lost=10;
		teamNine1.nrr=0.549;
		teamNine1.points=8;
		teamNine1.last5=rr;
		
		Team teamTen1=new Team();
		teamTen1.name="KKR";
		teamTen1.numberOfMatchesPlayed=14;
		teamTen1.won=9;
		teamTen1.lost=3;
		teamTen1.nrr=1.428;
		teamTen1.points=20;
		teamTen1.last5=kkr;
		
		Team teamOne2=new Team();
		teamOne2.name="SRH";
		teamOne2.numberOfMatchesPlayed=14;
		teamOne2.won=8;
		teamOne2.lost=5;
		teamOne2.nrr=0.273;
		teamOne2.points=17;
		teamOne2.last5=srh;
		
		Team teamTwo2=new Team();
		teamTwo2.name="RR";
		teamTwo2.numberOfMatchesPlayed=14;
		teamTwo2.won=8;
		teamTwo2.lost=5;
		teamTwo2.nrr=0.273;
		teamTwo2.points=17;
		teamTwo2.last5=rr;
		
		Team teamThree2=new Team();
		teamThree2.name="RCB";
		teamThree2.numberOfMatchesPlayed=4;
		teamThree2.won=3;
		teamThree2.lost=1;
		teamThree2.nrr=1.148;
		teamThree2.points=6;
		teamThree2.last5=rcb;
		
		Team teamFour2=new Team();
		teamFour2.name="RCB";
		teamFour2.numberOfMatchesPlayed=14;
		teamFour2.won=7;
		teamFour2.lost=7;
		teamFour2.nrr=0.459;
		teamFour2.points=14;
		teamFour2.last5=rcb;
		
		Team teamFive2=new Team();
		teamFive2.name="CSK";
		teamFive2.numberOfMatchesPlayed=14;
		teamFive2.won=7;
		teamFive2.lost=7;
		teamFive2.nrr=0.392;
		teamFive2.points=14;
		teamFive2.last5=csk;
		
		Team teamSix2=new Team();
		teamSix2.name="DC";
		teamSix2.numberOfMatchesPlayed=14;
		teamSix2.won=7;
		teamSix2.lost=7;
		teamSix2.nrr=0.377;
		teamSix2.points=14;
		teamSix2.last5=dc;
		
		Team teamSeven2=new Team();
		teamSeven2.name="LSG";
		teamSeven2.numberOfMatchesPlayed=14;
		teamSeven2.won=7;
		teamSeven2.lost=7;
		teamSeven2.nrr=0.667;
		teamSeven2.points=14;
		teamSeven2.last5=lsg;
		
		Team teamEight2=new Team();
		teamEight2.name="GT";
		teamEight2.numberOfMatchesPlayed=14;
		teamEight2.won=5;
		teamEight2.lost=7;
		teamEight2.nrr=1.063;
		teamEight2.points=12;
		teamEight2.last5=gt;
		
		Team teamNine2=new Team();
		teamNine2.name="PBKS";
		teamNine2.numberOfMatchesPlayed=14;
		teamNine2.won=5;
		teamNine2.lost=9;
		teamNine2.nrr=0.353;
		teamNine2.points=10;
		teamNine2.last5=pbks;
		
		Team teamTen2=new Team();
		teamTen2.name="MI";
		teamTen2.numberOfMatchesPlayed=14;
		teamTen2.won=4;
		teamTen2.lost=10;
		teamTen2.nrr=0.318;
		teamTen2.points=8;
		teamTen2.last5=mi;
		
		Team teamOne3=new Team();
		teamOne3.name="GT";
		teamOne3.numberOfMatchesPlayed=14;
		teamOne3.won=10;
		teamOne3.lost=4;
		teamOne3.nrr=0.809;
		teamOne3.points=20;
		teamOne3.last5=gt;
		
		Team teamTwo3=new Team();
		teamTwo3.name="CSK";
		teamTwo3.numberOfMatchesPlayed=14;
		teamTwo3.won=8;
		teamTwo3.lost=5;
		teamTwo3.nrr=0.652;
		teamTwo3.points=17;
		teamTwo3.last5=csk;
		
		Team teamThree3=new Team();
		teamThree3.name="LSG";
		teamThree3.numberOfMatchesPlayed=17;
		teamThree3.won=8;
		teamThree3.lost=5;
		teamThree3.nrr=0.284;
		teamThree3.points=17;
		teamThree3.last5=lsg;
		
		Team teamFour3=new Team();
		teamFour3.name="MI";
		teamFour3.numberOfMatchesPlayed=16;
		teamFour3.won=8;
		teamFour3.lost=6;
		teamFour3.nrr=0.044;
		teamFour3.points=16;
		teamFour3.last5=mi;
		
		Team teamFive3=new Team();
		teamFive3.name="RR";
		teamFive3.numberOfMatchesPlayed=14;
		teamFive3.won=7;
		teamFive3.lost=7;
		teamFive3.nrr=0.148;
		teamFive3.points=14;
		teamFive3.last5=rr;
		
		Team teamSix3=new Team();
		teamSix3.name="RCB";
		teamSix3.numberOfMatchesPlayed=14;
		teamSix3.won=7;
		teamSix3.lost=7;
		teamSix3.nrr=0.135;
		teamSix3.points=14;
		teamSix3.last5=rcb;
		
		Team teamSeven3=new Team();
		teamSeven3.name="KKR";
		teamSeven3.numberOfMatchesPlayed=14;
		teamSeven3.won=6;
		teamSeven3.lost=8;
		teamSeven3.nrr=0.239;
		teamSeven3.points=12;
		teamSeven3.last5=kkr;
		
		Team teamEight3=new Team();
		teamEight3.name="PBKS";
		teamEight3.numberOfMatchesPlayed=14;
		teamEight3.won=6;
		teamEight3.lost=8;
		teamEight3.nrr=0.304;
		teamEight3.points=12;
		teamEight.last5=pbks;
		
		Team teamNine3=new Team();
		teamNine3.name="DC";
		teamNine3.numberOfMatchesPlayed=14;
		teamNine3.won=5;
		teamNine3.lost=9;
		teamNine3.nrr=0.808;
		teamNine3.points=10;
		teamNine3.last5=dc;
		
		Team teamTen3=new Team();
		teamTen3.name="SRH";
		teamTen3.numberOfMatchesPlayed=14;
		teamTen3.won=4;
		teamTen3.lost=10;
		teamTen3.nrr=0.590;
		teamTen3.points=8;
		teamTen3.last5=srh;
		
		Team teamOne4=new Team();
		teamOne4.name="GT";
		teamOne4.numberOfMatchesPlayed=14;
		teamOne4.won=10;
		teamOne4.lost=4;
		teamOne4.nrr=0.316;
		teamOne4.points=20;
		teamOne4.last5=gt;
		
		Team teamTwo4=new Team();
		teamTwo4.name="RR";
		teamTwo4.numberOfMatchesPlayed=14;
		teamTwo4.won=9;
		teamTwo4.lost=5;
		teamTwo4.nrr=0.298;
		teamTwo4.points=18;
		teamTwo4.last5=rr;
		
		Team teamThree4=new Team();
		teamThree4.name="LSG";
		teamThree4.numberOfMatchesPlayed=14;
		teamThree4.won=9;
		teamThree4.lost=5;
		teamThree4.nrr=0.251;
		teamThree4.points=18;
		teamThree4.last5=lsg;
		
		Team teamFour4=new Team();
		teamFour4.name="RCB";
		teamFour4.numberOfMatchesPlayed=14;
		teamFour4.won=8;
		teamFour4.lost=6;
		teamFour4.nrr=0.253;
		teamFour4.points=16;
		teamFour4.last5=rcb;
		
		Team teamFive4=new Team();
		teamFive4.name="DC";
		teamFive4.numberOfMatchesPlayed=14;
		teamFive4.won=7;
		teamFive4.lost=7;
		teamFive4.nrr=0.204;
		teamFive4.points=14;
		teamFive4.last5=dc;
		
		Team teamSix4=new Team();
		teamSix4.name="PBKS";
		teamSix4.numberOfMatchesPlayed=14;
		teamSix4.won=7;
		teamSix4.lost=7;
		teamSix4.nrr=0.126;
		teamSix4.points=14;
		teamSix4.last5=pbks;
		
		Team teamSeven4=new Team();
		teamSeven4.name="KKR";
		teamSeven4.numberOfMatchesPlayed=14;
		teamSeven4.won=6;
		teamSeven4.lost=8;
		teamSeven4.nrr=0.146;
		teamSeven4.points=12;
		teamSeven4.last5=kkr;
		
		Team teamEight4=new Team();
		teamEight4.name="SRH";
		teamEight4.numberOfMatchesPlayed=14;
		teamEight4.won=6;
		teamEight4.lost=8;
		teamEight4.nrr=0.379;
		teamEight4.points=12;
		teamEight4.last5=srh;
		
		Team teamNine4=new Team();
		teamNine4.name="CSK";
		teamNine4.numberOfMatchesPlayed=14;
		teamNine4.won=4;
		teamNine4.lost=10;
		teamNine4.nrr=0.203;
		teamNine4.points=8;
		teamNine4.last5=csk;
		
		Team teamTen4=new Team();
		teamTen4.name="MI";
		teamTen4.numberOfMatchesPlayed=14;
		teamTen4.won=4;
		teamTen4.lost=10;
		teamTen4.nrr=0.506;
		teamTen4.points=8;
		teamTen4.last5=mi;
		
		Team teams1[]=new Team[10]; 
		Team teams2[]=new Team[10]; 
		Team teams3[]=new Team[10];
		Team teams4[]=new Team[10];
		Team teams5[]=new Team[10];
		teams1[0]=teamOne;
		teams1[1]=teamTwo;
		teams1[2]=teamThree;
		teams1[3]=teamFour;
		teams1[4]=teamFive;
		teams1[5]=teamSix;
		teams1[6]=teamSeven;
		teams1[7]=teamEight;
		teams1[8]=teamNine;
		teams2[0]=teamOne1;
		teams2[1]=teamTwo1;
		teams2[2]=teamThree1;
		teams2[3]=teamFour1;
		teams2[4]=teamFive1;
		teams2[5]=teamSix1;
		teams2[6]=teamSeven1;
		teams2[7]=teamEight1;
		teams2[8]=teamNine1;
		teams2[9]=teamTen1;
		teams3[0]=teamOne2;
		teams3[1]=teamTwo2;
		teams3[2]=teamThree2;
		teams3[3]=teamFour2;
		teams3[4]=teamFive2;
		teams3[5]=teamSix2;
		teams3[6]=teamSeven2;
		teams3[7]=teamEight2;
		teams3[8]=teamNine2;
		teams3[9]=teamTen2;
		teams4[0]=teamOne3;
		teams4[1]=teamTwo3;
		teams4[2]=teamThree3;
		teams4[3]=teamFour3;
		teams4[4]=teamFive3;
		teams4[5]=teamSix3;
		teams4[6]=teamSeven3;
		teams4[7]=teamEight3;
		teams4[8]=teamNine3;
		teams4[9]=teamTen3;
		teams5[0]=teamOne4;
		teams5[1]=teamTwo4;
		teams5[2]=teamThree4;
		teams5[3]=teamFour4;
		teams5[4]=teamFive4;
		teams5[5]=teamSix4;
		teams5[6]=teamSeven4;
		teams5[7]=teamEight4;
		teams5[8]=teamNine4;
		teams5[9]=teamTen4;
		
		Table table = new Table();
        table.teams = teams1;

		Table table2 = new Table();
		table2.teams = teams2; 
		
		Table table3 = new Table();
		table3.teams = teams3;
		
		Table table4 = new Table();
		table4.teams = teams4;
		
		Table table5 = new Table();
		table5.teams = teams5;
		
		Season season = new Season();
		season.table = table;

		Season season2 = new Season();
		season2.table = table2;
		
		Season season3 = new Season();
		season3.table = table3;
		
		Season season4 = new Season();
		season4.table = table4;
		
		Season season5 = new Season();
		season5.table = table5;
		
		Ipl ipl = new Ipl();

		ipl.seasons[0] = season;
		ipl.seasons[1] = season2;
		ipl.seasons[2]= season3;
		ipl.seasons[3]=season4;
		ipl.seasons[4]=season5;
	
		
		ipl.getIplDetails();		
		
	}
}
			
			
			
			
			
		
		
		