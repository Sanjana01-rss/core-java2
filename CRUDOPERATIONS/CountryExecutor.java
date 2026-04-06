class CountryExecutor 
{
    public static void main(String[] args) {

        Country c = new Country();
        boolean added;

        added = c.addState("Karnataka"); 
		System.out.println(added);
        added = c.addState("Tamil Nadu"); 
		System.out.println(added);
        added = c.addState("Kerala"); 
		System.out.println(added);
        added = c.addState("Andhra Pradesh"); 
		System.out.println(added);
        added = c.addState("Telangana"); 
		System.out.println(added);
        added = c.addState("Maharashtra");
		System.out.println(added);
        added = c.addState("Gujarat"); 
		System.out.println(added);
        added = c.addState("Rajasthan");
		System.out.println(added);
        added = c.addState("Punjab"); 
		System.out.println(added);
        added = c.addState("Haryana"); 
		System.out.println(added);
        added = c.addState("Bihar"); 
		System.out.println(added);
        added = c.addState("Jharkhand");
		System.out.println(added);
        added = c.addState("West Bengal"); 
		System.out.println(added);
        added = c.addState("Odisha"); 
		System.out.println(added);
        added = c.addState("Assam"); 
		System.out.println(added);
        added = c.addState("Goa"); 
		System.out.println(added);
        added = c.addState("Sikkim"); 
		System.out.println(added);
        added = c.addState("Manipur");
		System.out.println(added);
        added = c.addState("Meghalaya");
		System.out.println(added);
        added = c.addState("Tripura"); 
		System.out.println(added);
        added = c.addState("Uttar Pradesh");
		System.out.println(added);
        added = c.addState("Madhya Pradesh"); 
		System.out.println(added);
        added = c.addState("Chhattisgarh"); 
		System.out.println(added);
        added = c.addState("Uttarakhand"); 
		System.out.println(added);
        added = c.addState("Himachal Pradesh");
		System.out.println(added);
        added = c.addState("Nagaland"); 
		System.out.println(added);

        c.getStates();

        String state = c.getStateByName("Kerala");
        System.out.println(state + " is available");

        boolean updated = c.updateState("Goa", "New Goa");
        System.out.println(updated);

        c.getStates();

        boolean deleted = c.deleteState("Bihar");
        System.out.println(deleted + " is deleted");

        c.getStates();
    }
}