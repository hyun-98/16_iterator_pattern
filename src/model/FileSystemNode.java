package model;

import java.util.List;

public abstract class FileSystemNode {
    protected String name;
    protected String path;
    protected long size;
    protected DirectoryNode parent;

    public FileSystemNode(String name, String path, long size) {
        this.name = name;
        this.path = path;
        this.size = size;
    }

    // 추상 메소드들
    public abstract boolean isDirectory();
    public abstract boolean isFile();
    public abstract List<FileSystemNode> getChildren();
    public abstract String getType();

    // 공통 메소드들
    public String getName() { return name; }
    public String getPath() { return path; }
    public long getSize() { return size; }
    public DirectoryNode getParent() { return parent; }
    public void setParent(DirectoryNode parent) { this.parent = parent; }

    public String getFullPath() {
        if (parent == null) return name;
        return parent.getFullPath() + "/" + name;
    }

    @Override
    public String toString() {
        return String.format("%s [%s] (%s)", name, getType(), formatFileSize(size));
    }

    private String formatFileSize(long bytes) {
        if (bytes < 1024) return bytes + " B";
        if (bytes < 1024 * 1024) return (bytes / 1024) + " KB";
        if (bytes < 1024 * 1024 * 1024) return (bytes / (1024 * 1024)) + " MB";
        return (bytes / (1024 * 1024 * 1024)) + " GB";
    }
}