package model;

import java.util.Collections;
import java.util.List;

public class FileNode extends FileSystemNode {
    private String extension;
    private String mimeType;

    public FileNode(String name, String path, long size) {
        super(name, path, size);
        this.extension = extractExtension(name);
        this.mimeType = determineMimeType(extension);
    }

    @Override
    public boolean isDirectory() {
        return false;
    }

    @Override
    public boolean isFile() {
        return true;
    }

    @Override
    public List<FileSystemNode> getChildren() {
        return Collections.emptyList(); // 파일은 자식이 없음
    }

    @Override
    public String getType() {
        return "File (" + extension + ")";
    }

    public String getExtension() { return extension; }
    public String getMimeType() { return mimeType; }

    private String extractExtension(String fileName) {
        int lastDot = fileName.lastIndexOf('.');
        return lastDot > 0 ? fileName.substring(lastDot + 1).toLowerCase() : "";
    }

    private String determineMimeType(String extension) {
        return switch (extension) {
            case "txt" -> "text/plain";
            case "java" -> "text/x-java-source";
            case "js" -> "application/javascript";
            case "html" -> "text/html";
            case "css" -> "text/css";
            case "jpg", "jpeg" -> "image/jpeg";
            case "png" -> "image/png";
            case "pdf" -> "application/pdf";
            case "zip" -> "application/zip";
            default -> "application/octet-stream";
        };
    }
}