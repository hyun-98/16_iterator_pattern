package collection;

import iterator.BreadthFirstIterator;
import iterator.DepthFirstIterator;
import iterator.FileSystemIterator;
import model.DirectoryNode;
import model.FileNode;
import model.FileSystemNode;

public class FileSystemTree {
    private DirectoryNode root;

    public FileSystemTree(String rootName) {
        this.root = new DirectoryNode(rootName, "/");
    }

    public FileSystemIterator createDepthFirstIterator() {
        return new DepthFirstIterator(root);
    }

    public FileSystemIterator createBreadthFirstIterator() {
        return new BreadthFirstIterator(root);
    }

    public DirectoryNode getRoot() {
        return root;
    }

    public DirectoryNode createDirectory(DirectoryNode parent, String name) {
        DirectoryNode directory = new DirectoryNode(name, parent.getPath() + "/" + name);
        parent.addChild(directory);
        return directory;
    }

    public FileNode createFile(DirectoryNode parent, String name, long size) {
        FileNode file = new FileNode(name, parent.getPath() + "/" + name, size);
        parent.addChild(file);
        return file;
    }

    public void printTree() {
        System.out.println("=== 파일 시스템 구조 ===");
        printTreeRecursive(root, 0);
    }

    private void printTreeRecursive(FileSystemNode node, int depth) {
        StringBuilder prefix = new StringBuilder();
        prefix.append("  ".repeat(Math.max(0, depth)));
        if (depth > 0) prefix.append("├─ ");

        System.out.println(prefix + node.toString());

        if (node.isDirectory()) {
            for (FileSystemNode child: node.getChildren()) {
                printTreeRecursive(child, depth + 1);
            }
        }
    }
}