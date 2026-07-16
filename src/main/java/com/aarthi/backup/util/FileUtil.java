package com.aarthi.backup.util;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;

public class FileUtil {

    public static void copyFolder(Path source, Path target) throws IOException {
        if (!Files.exists(source)) {
            throw new NoSuchFileException("Source folder does not exist.");
        }

        if (!Files.isDirectory(source)) {
            throw new IOException("Source path is not a folder.");
        }

        Files.createDirectories(target);

        Files.walkFileTree(source, new SimpleFileVisitor<Path>() {

            @Override
            public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException {
                Path relativePath = source.relativize(dir);
                Path destinationDir = target.resolve(relativePath);
                Files.createDirectories(destinationDir);
                return FileVisitResult.CONTINUE;
            }

            @Override
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                Path relativePath = source.relativize(file);
                Path destinationFile = target.resolve(relativePath);
                Files.copy(file, destinationFile, StandardCopyOption.REPLACE_EXISTING);
                System.out.println("Copying: " + file.getFileName());
                return FileVisitResult.CONTINUE;
            }
        });
    }
}