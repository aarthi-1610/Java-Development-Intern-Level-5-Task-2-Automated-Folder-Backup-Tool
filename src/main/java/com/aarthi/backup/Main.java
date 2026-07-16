package com.aarthi.backup;

import com.aarthi.backup.exception.BackupException;
import com.aarthi.backup.service.BackupService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BackupService service = new BackupService();

        System.out.print("Enter source folder path: ");
        String sourceFolder = scanner.nextLine().trim();

        System.out.print("Enter backup folder path: ");
        String backupFolder = scanner.nextLine().trim();

        if (sourceFolder.isEmpty() || backupFolder.isEmpty()) {
            System.out.println("Folder paths cannot be empty.");
            scanner.close();
            return;
        }

        try {
            service.performBackup(sourceFolder, backupFolder);
        } catch (BackupException e) {
            System.out.println(e.getMessage());
        }

        scanner.close();
    }
}