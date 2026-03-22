package List2;

import java.util.Iterator;

public class Task3 implements Iterator<Integer> {
    private int previousValue;
    private int previousValue2;
    private int limit;
    private int counter;

    public Task3(int value) {
       this.previousValue = 1;
       this.previousValue2 = 1;
       this.limit = value;
       this.counter = 0;
    }

    @Override
    public boolean hasNext() {
        return counter != limit;
    }

    @Override
    public Integer next() {
        if(hasNext()) {
            int result = previousValue;
            previousValue = previousValue2;
            previousValue2 = result + previousValue;
            counter++;
            return result;
        }
        return null;
    }
}
