package il.ac.tau.cs.software1.riddles.second;

public class B2 extends A2 {
	public int num = 1;

    public A2 getA(int num){
        this.num = num;
        return this;
    }

    public String foo(String input){
        if (num == 0){
            return input;
        }
        int word_len = input.length() / (num + 1);
        return input.substring(0, word_len);
    }

}
