package List2;

import java.util.Iterator;
import java.util.NoSuchElementException;
//zadanie śmierć
public class Task6<T> implements Iterator<T> {
    private T array[];
    private int pos = 0;
    private int size;

    public Task6(T[] array) {
        this.array = array;
        this.size  = array.length;
    }

    @Override
    public boolean hasNext() {
        return pos < size;
    }

    @Override
    public T next() {
        if(!hasNext()) {
            throw new NoSuchElementException("No more elements");
        }
        return array[pos++];
    }

    @Override
    public void remove() {
        for(int i = pos; i < size; i++) {
            array[i - 1] = array[i];
        }
        array[size - 1] = null;
        size--;
        pos--;
    }
}
