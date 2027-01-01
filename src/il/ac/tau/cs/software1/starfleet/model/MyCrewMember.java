package il.ac.tau.cs.software1.starfleet.model;

public class MyCrewMember implements CrewMember {
    public String name;
    public int age;
    public int yearsInService;

    public MyCrewMember(int age, int yearsInService, String name){
		this.age = age;
        this.yearsInService = yearsInService;
        this.name = name;
	}

    @Override
	public String getName() {
		return name;
	}

	@Override
	public int getAge() {
		return age;
	}

	@Override
	public int getYearsInService() {
		return yearsInService;
	}

    @Override
    public boolean equals(Object obj) {
        // TODO Auto-generated method stub
        MyCrewMember crew = (MyCrewMember)obj;
        return (this.getName()).equals(crew.getName());
    }

    @Override
    public int hashCode() {
        // TODO Auto-generated method stub
        // return super.hashCode();
        return this.name.hashCode();
    }
}
