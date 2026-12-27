package il.ac.tau.cs.software1.starfleet.model;
import java.util.Set;
import java.util.List;

public abstract class myFireShip extends mySpaceShip{
    private List<Weapon> weapons;
    public myFireShip(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons){
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapons = weapons;
    }
    @Override
	public int getFirePower() {
		int sum = super.getFirePower();
        for (Weapon w: weapons){
            sum+=w.getFirePower();
        }
        return sum;
	}

    public List<Weapon> getWeapon(){
        return weapons;
    }
    @Override
    public String toString() {
        return super.toString() + "\n\tWeaponArray=" + getWeapon();
}
}
