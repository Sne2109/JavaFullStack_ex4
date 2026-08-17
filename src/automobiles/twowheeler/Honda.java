package automobiles.twowheeler;

import automobiles.Vehicle;

public class Honda extends Vehicle {

    @Override
    public String getModelName() {
        return "Honda Activa";
    }

    @Override
    public String getRegistrationNumber() {
        return "TN02CD1002";
    }

    @Override
    public String getOwnerName() {
        return "Uday";
    }

    public int getSpeed() {
        return 90;
    }

    public void cdplayer() {
        System.out.println("Honda: CD player is being controlled.");
    }
}
