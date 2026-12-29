package il.ac.tau.cs.software1.riddles.third;

public class B3 extends A3{
    
	public String s;

    public B3(String s){
        super(s);
        this.s = s;
    } 

    @Override
    public String getMessage(){
        return s;
    }

    public void foo(String s) throws Exception{
		if (s.equals(this.s)){
			throw new B3(s);
		}
	}
}