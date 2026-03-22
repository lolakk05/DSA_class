package List2;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class Task1<E> implements Iterator<E> {
    private final Iterator<E> baseIterator;
    private final int k;
    private E nextElement;
    private boolean hasNext;

    public Task1(Iterator<E> baseIterator, int k) {
        if(k <= 0) {
            throw new IllegalArgumentException("k must be greater than 0");
        }
        this.baseIterator = baseIterator;
        this.k = k;
        advance();
    }

    private void advance() {
        hasNext = false;
        int count = 0;
        while(baseIterator.hasNext()) {
            E current = baseIterator.next();
            count++;

            if(count == k) {
                nextElement = current;
                hasNext = true;
                return;
            }
        }
    }

    @Override
    public boolean hasNext() {
        return hasNext;
    }

    @Override
    public E next() {
        if(!hasNext) {
            throw new NoSuchElementException("No more elements");
        }
        E result = nextElement;
        advance();
        return result;
    }
}