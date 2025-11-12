package iterator;

import model.FileSystemNode;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Stack;

public class DepthFirstIterator implements FileSystemIterator {
    private Stack<StackEntry> stack;
    private FileSystemNode root;
    private FileSystemNode current;

    public DepthFirstIterator(FileSystemNode root) {
        this.root = root;
        this.stack = new Stack<>();
        this.current = null;

        if (root != null) {
            stack.push(new StackEntry(root, 0));
        }
    }

    @Override
    public boolean hasNext() {
        return !stack.isEmpty();
    }

    @Override
    public FileSystemNode next() {
        if (!hasNext()) {
            throw new NoSuchElementException("더 이상 요소가 없습니다.");
        }

        StackEntry entry = stack.pop();
        current = entry.node;

        if (current.isDirectory()) {
            List<FileSystemNode> children = current.getChildren();
            for (int i = children.size() - 1; i >= 0; i--) {
                stack.push(new StackEntry(children.get(i), entry.depth + 1));
            }
        }

        return current;
    }

    @Override
    public int getDepth() {
        return current != null ? getCurrentDepth() : -1;
    }

    private int getCurrentDepth() {
        int depth = 0;
        FileSystemNode node = current;
        while (node != null && node != root) {
            node = node.getParent();
            depth++;
        }
        return depth;
    }

    @Override
    public void reset() {
        stack.clear();
        current = null;
        if(root != null) {
            stack.push(new StackEntry(root, 0));
        }
    }

    @Override
    public String getTraversalType() {
        return "Depth-First (DFS)";
    }

    private static class StackEntry {
        final FileSystemNode node;
        final int depth;

        StackEntry(FileSystemNode node, int depth) {
            this.node = node;
            this.depth = depth;
        }
    }
}