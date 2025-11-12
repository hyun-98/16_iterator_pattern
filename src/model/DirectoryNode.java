package model;

import java.util.ArrayList;
import java.util.List;

public class DirectoryNode extends FileSystemNode {
    private List<FileSystemNode> children;

    public DirectoryNode(String name, String path) {
        super(name, path, 0); // 디렉토리는 초기 크기 0
        this.children = new ArrayList<>();
    }

    @Override
    public boolean isDirectory() {
        return true;
    }

    @Override
    public boolean isFile() {
        return false;
    }

    @Override
    public List<FileSystemNode> getChildren() {
        return new ArrayList<>(children); // 방어적 복사
    }

    @Override
    public String getType() {
        return "Directory (" + children.size() + " items)";
    }

    public void addChild(FileSystemNode child) {
        children.add(child);
        child.setParent(this);
        updateSize(); // 크기 업데이트
    }

    public void removeChild(FileSystemNode child) {
        if (children.remove(child)) {
            child.setParent(null);
            updateSize();
        }
    }

    private void updateSize() {
        this.size = children.stream()
                .mapToLong(FileSystemNode::getSize)
                .sum();
    }

    public int getChildCount() {
        return children.size();
    }

    public int getFileCount() {
        return (int) children.stream()
                .filter(FileSystemNode::isFile)
                .count();
    }

    public int getDirectoryCount() {
        return (int) children.stream()
                .filter(FileSystemNode::isDirectory)
                .count();
    }
}