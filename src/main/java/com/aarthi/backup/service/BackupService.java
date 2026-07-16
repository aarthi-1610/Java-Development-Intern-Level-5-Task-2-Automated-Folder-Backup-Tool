package com.aarthi.backup.service;

import com.aarthi.backup.exception.BackupException;
import com.aarthi.backup.util.FileUtil;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class BackupService {

    public void performBackup(String sourceFolder, String backupFolder) throws BackupException {
        try {
            Path source = Paths.get(sourceFolder);
            Path target = Paths.get(backupFolder);
            FileUtil.copyFolder(source, target);
            System.out.println("Backup Completed");
        } catch (IOException e) {
            throw new BackupException("Backup failed: " + e.getMessage());
        }
    }
}