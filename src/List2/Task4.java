package List2;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class Task4<E> implements Iterator<E> {
    private final Iterator<E> iteratorA;
    private final Iterator<E> iteratorB;
    private boolean nextA = true;

    public Task4(Iterator<E> iteratorA, Iterator<E> iteratorB) {
        this.iteratorA = iteratorA;
        this.iteratorB = iteratorB;
        this.nextA = true;
    }

    @Override
    public boolean hasNext() {
        return iteratorA.hasNext() || iteratorB.hasNext();
    }

    @Override
    public E next() {
        if(!hasNext()) {
            throw new NoSuchElementException("No more elements");
        }
        if((nextA && iteratorA.hasNext()) || !iteratorB.hasNext()) {
            nextA = false;
            return iteratorA.next();
        } else {
            nextA = true;
            return iteratorB.next();
        }
    }
}
