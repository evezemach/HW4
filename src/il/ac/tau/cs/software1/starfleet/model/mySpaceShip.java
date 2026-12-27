package il.ac.tau.cs.software1.starfleet.model;
import java.util.Set;

public abstract class mySpaceShip implements Spaceship{
    private static final int BASIC_FIRE_POWER = 10;
    private String name;
    private int commissionYear;
    private float maximalSpeed;
    private Set<? extends CrewMember> crewMembers;
    public mySpaceShip(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers){
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
    }
	@Override
    public String getName() {
		return this.name;
	}
	@Override
	public int getCommissionYear() {
		return this.commissionYear;
	}
	@Override
	public float getMaximalSpeed() {
		return this.maximalSpeed;
	}
	@Override
	public Set<? extends CrewMember> getCrewMembers() {
		return crewMembers;
	}
	@Override
	public int getFirePower() {
    return BASIC_FIRE_POWER;
}
@Override
public boolean equals(Object ship){
	if(!(ship instanceof mySpaceShip ) || (!this.name.equals(((mySpaceShip) ship).name))){
		return false;
	}
	return true;
}
@Override
public int hashCode(){
	return this.name.hashCode();
}
@Override
public String toString() {
    String str = getClass().getSimpleName();
    str += "\n\tName=" + getName();
    str += "\n\tCommissionYear=" + getCommissionYear();
    str += "\n\tMaximalSpeed=" + getMaximalSpeed();
    str += "\n\tFirePower=" + getFirePower();
    str += "\n\tCrewMembers=" + getCrewMembers().size();
    str += "\n\tAnnualMaintenanceCost=" + getAnnualMaintenanceCost();
    return str;
}
}

