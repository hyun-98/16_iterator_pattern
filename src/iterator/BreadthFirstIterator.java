package iterator;

import model.FileSystemNode;

import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Queue;

public class BreadthFirstIterator implements FileSystemIterator {
    private Queue<QueueEntry> queue;
    private FileSystemNode root;
    private QueueEntry current;

    public BreadthFirstIterator(FileSystemNode root) {
        this.root = root;
        this.queue = new LinkedList<>();
        this.current = null;

        if (root != null) {
            queue.offer(new QueueEntry(root, 0));
        }
    }

    @Override
    public boolean hasNext() {
        return !queue.isEmpty();
    }

    @Override
    public FileSystemNode next() {
        if (!hasNext()) {
            throw new NoSuchElementException("더 이상 요소가 없습니다.");
        }

        current = queue.poll();
        FileSystemNode node = current.node;

        // 자식 노드들을 큐에 추가
        if (node.isDirectory()) {
            for (FileSystemNode child : node.getChildren()) {
                queue.offer(new QueueEntry(child, current.depth + 1));
            }
        }

        return node;
    }

    @Override
    public int getDepth() {
        return current != null ? current.depth : -1;
    }

    @Override
    public void reset() {
        queue.clear();
        current = null;
        if (root != null) {
            queue.offer(new QueueEntry(root, 0));
        }
    }

    @Override
    public String getTraversalType() {
        return "Breadth-First (BFS)";
    }

    // 큐 엔트리 - 노드와 깊이 정보를 함께 저장
    private record QueueEntry(FileSystemNode node, int depth) {
    }
}