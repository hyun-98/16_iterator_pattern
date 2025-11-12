import collection.FileSystemTree;
import iterator.FileSystemIterator;
import model.DirectoryNode;
import model.FileSystemNode;

public class Main {
    public static void main(String[] args) {
        FileSystemTree fileSystem = createSampleFileSystem();

        demonstrateBasicTraversal(fileSystem);
    }

    private static FileSystemTree createSampleFileSystem() {
        System.out.println("=== 샘플 파일 시스템 생성 ===");

        FileSystemTree fs = new FileSystemTree("MyProject");
        DirectoryNode root = fs.getRoot();

        // src 디렉토리
        DirectoryNode src = fs.createDirectory(root, "src");
        DirectoryNode main = fs.createDirectory(src, "main");
        DirectoryNode java = fs.createDirectory(main, "java");
        DirectoryNode com = fs.createDirectory(java, "com");
        DirectoryNode example = fs.createDirectory(com, "example");

        // Java 소스 파일들
        fs.createFile(example, "Main.java", 2048);
        fs.createFile(example, "Utils.java", 1536);
        fs.createFile(example, "Constants.java", 512);

        // resources 디렉토리
        DirectoryNode resources = fs.createDirectory(main, "resources");
        fs.createFile(resources, "application.properties", 256);
        fs.createFile(resources, "logback.xml", 1024);

        // test 디렉토리
        DirectoryNode test = fs.createDirectory(src, "test");
        DirectoryNode testJava = fs.createDirectory(test, "java");
        DirectoryNode testExample = fs.createDirectory(testJava, "com");
        fs.createFile(testExample, "MainTest.java", 1800);
        fs.createFile(testExample, "UtilsTest.java", 1200);

        // 문서 디렉토리
        DirectoryNode docs = fs.createDirectory(root, "docs");
        fs.createFile(docs, "README.md", 3072);
        fs.createFile(docs, "INSTALLATION.md", 1024);
        fs.createFile(docs, "API.html", 8192);

        // 설정 파일들
        fs.createFile(root, "pom.xml", 4096);
        fs.createFile(root, ".gitignore", 128);
        fs.createFile(root, "Dockerfile", 512);

        fs.printTree();
        System.out.println();

        return fs;
    }

    private static void demonstrateBasicTraversal(FileSystemTree fs) {
        System.out.println("=== 1. 기본 순회 방법들 ===");

        System.out.println("📂 깊이 우선 순회:");
        FileSystemIterator dfsIter = fs.createDepthFirstIterator();
        while (dfsIter.hasNext()) {
            FileSystemNode node = dfsIter.next();
            System.out.printf("  %s%s%n", "  ".repeat(dfsIter.getDepth()), node);
        }
        if (dfsIter.hasNext()) System.out.println("  ... (더 많은 항목들)");

        System.out.println();

        System.out.println("📂 너비 우선 순회:");
        FileSystemIterator bfsIter = fs.createBreadthFirstIterator();
        while (bfsIter.hasNext()) {
            FileSystemNode node = bfsIter.next();
            System.out.printf("  [깊이 %d] %s%n", bfsIter.getDepth(), node);
        }
        if (bfsIter.hasNext()) System.out.println("  ... (더 많은 항목들)");

        System.out.println();
        System.out.println("=".repeat(60) + "\n");
    }
}