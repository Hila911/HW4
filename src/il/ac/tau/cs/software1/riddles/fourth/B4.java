package il.ac.tau.cs.software1.riddles.fourth;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class B4<String> implements Iterator<String> {
	
    public List<String> lst;
    public int index = 0;
    public int maxlen = 0;

    public B4(String[] strings, int k){
        maxlen = k*strings.length;
        lst = new ArrayList<>();
        for(int i = 0; i < k; i++){
            for (int j = 0; j < strings.length; j++){
                lst.add(strings[j]);
            }
        }
    }

    public boolean hasNext(){
        return index < maxlen;
    }

    public String next(){
        index++;
        if ((index-1) < maxlen){
            return lst.get(index-1);
        }
        return null;
    }
}
