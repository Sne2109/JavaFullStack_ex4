package automobiles.twowheeler;

import automobiles.Vehicle;

	public class Hero extends Vehicle {

	    @Override
	    public String getModelName() {
	        return "Hero Splendor";
	    }

	    @Override
	    public String getRegistrationNumber() {
	        return "TN01AB1134";
	    }

	    @Override
	    public String getOwnerName() {
	        return "Pavarna";
	    }

	    public int getSpeed() {
	        return 80;
	    }

	    public void radio() {
	        System.out.println("Hero: Radio device is being controlled.");
	    }

}
