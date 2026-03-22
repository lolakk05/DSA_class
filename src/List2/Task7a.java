package List2;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class Task7a<T> implements Iterator<T> {
    private T[][] array;
    int row = 0;
    int col = 0;
    int maxRow;
    int maxCol;

    public Task7a(T[][] array) {
        this.array = array;
        this.maxRow = array.length;
        this.maxCol = array[0].length;
    }

    @Override
    public boolean hasNext() {
        return row <= maxRow;
    }

    @Override
    public T next() {
        if(!hasNext()) {
            throw new NoSuchElementException("No more elements");
        }
        T result = array[row][col];
        col++;
        while(col == maxCol) {
            col = 0;
            row++;
            if(row != maxRow) {
                maxCol = array[row].length;
            }
        }
        return result;
    }
}
