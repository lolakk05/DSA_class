package List2;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class Task2 implements Iterator<Integer> {
    private int currentValue;
    private int counterLimit;

    public Task2(int initialValue, int counter) {
        currentValue = initialValue;
        counterLimit = counter;
    }

    @Override()
    public boolean hasNext() {
        return currentValue != counterLimit;
    }

    @Override()
    public Integer next() {
        if(hasNext()) {
            return currentValue++;
        } else {
            throw new NoSuchElementException("No more elements");
        }
    }
}
