package List2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class Task5 implements Iterator<Integer> {
    private ArrayList<Integer> list;
    private int pos = 0;

    public Task5(int n) {
        list = new ArrayList<>();
        for(int i = 2; i < n ; i++) {
            if(isPrime(i)) {
                list.add(i);
            }
        }
    }

    private boolean isPrime(int n) {
        for(int i = 2; i < Math.sqrt(n); i++) {
            if(n % i == 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean hasNext() {
        return pos < list.size();
    }

    @Override
    public Integer next() {
        if(hasNext()) {
            return list.get(pos++);
        } else {
            throw new NoSuchElementException("No more elements");
        }
    }
}
