package il.ac.tau.cs.software1.starfleet.model;
import java.util.Comparator;
public class myShipComparator implements Comparator<Spaceship>{
    @Override
    public int compare(Spaceship ship1 , Spaceship ship2){
        if (ship1.getFirePower() != ship2.getFirePower()){
            return Integer.compare(ship2.getFirePower() , ship1.getFirePower());
        }
        if (ship1.getCommissionYear() != ship2.getCommissionYear()){
            return Integer.compare(ship2.getCommissionYear() , ship1.getCommissionYear());
        }
        return ship1.getName().compareTo(ship2.getName());

    }
}
