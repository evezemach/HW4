package il.ac.tau.cs.software1.starfleet.model;

public abstract class myCrewMember implements CrewMember{
    private int age;
	private int yearsInService;
	private String name;
    public myCrewMember(int age, int yearsInService, String name){
        this.age = age;
        this.yearsInService = yearsInService;
        this.name = name;
    }

	public String getName() {
		return this.name;
	}

	public int getAge() {
		return this.age;
	}

	public int getYearsInService() {
		return this.yearsInService;
	}

    	@Override
	public boolean equals(Object crew){
        if (!(crew instanceof myCrewMember)) {
            return false;
        }
        myCrewMember other = (myCrewMember) crew;
		if ((this.getName()).equals(other.getName())){
			return true;
		}
		return false;
    }

	@Override
	public int hashCode(){
		return this.name.hashCode();
	}
}