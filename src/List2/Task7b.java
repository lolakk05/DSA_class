package List2;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class Task7b<T> implements Iterator<T> {
    private T[][] array;
    private int row;
    private int col;

    public Task7b(T[][] array) {
        this.array = array;
        this.row = array.length - 1;
        this.col = array[this.row].length - 1;
    }

    @Override
    public boolean hasNext() {
        return row >= 0;
    }

    @Override
    public T next() {
        if(!hasNext()) {
            throw new NoSuchElementException("No more elements");
        }
        T result = array[row][col];
        col--;
        while(col < 0) {
            row--;
            if(row < 0) {
                break;
            }
            col = array[row].length - 1;
        }
        return result;
    }
}
