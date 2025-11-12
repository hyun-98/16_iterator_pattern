package iterator;

import model.FileSystemNode;

public interface FileSystemIterator {
    boolean hasNext();
    FileSystemNode next();

    default void reset() {
        throw new UnsupportedOperationException("Reset not supported");
    }

    default int getDepth() {
        return -1;
    }

    default String getTraversalType() {
        return this.getClass().getSimpleName();
    }
}