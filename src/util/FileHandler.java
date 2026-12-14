
package util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

import data.FarmBackup;

public class FileHandler {

    private static final String FILE_NAME = "haquecattle.dat";

    // SAVE DATA
    public static boolean saveData() {

        FarmBackup backup = new FarmBackup();

        try (
            FileOutputStream fileOut =
                new FileOutputStream(FILE_NAME);

            ObjectOutputStream objectOut =
                new ObjectOutputStream(fileOut)
        ) {

            objectOut.writeObject(backup);
            objectOut.flush();

            System.out.println("Farm data saved successfully!");

            return true;

        } catch (IOException e) {

            System.out.println("Save Error: " + e.getMessage());

            return false;
        }
    }

    // LOAD DATA
    public static boolean loadData() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {

            System.out.println("No previous data found. Starting new farm.");

            return false;
        }

        try (
            FileInputStream fileIn =
                new FileInputStream(file);

            ObjectInputStream objectIn =
                new ObjectInputStream(fileIn)
        ) {

            Object object = objectIn.readObject();

            if (!(object instanceof FarmBackup)) {
                System.out.println("Invalid backup file.");
                return false;
            }

            FarmBackup backup = (FarmBackup) object;

            backup.restoreData();

            System.out.println("Farm data loaded successfully!");

            return true;

        } catch (IOException | ClassNotFoundException e) {

            System.out.println("Load Error: " + e.getMessage());

            return false;
        }
    }

    // CHECK FILE
    public static boolean isBackupAvailable() {

        return new File(FILE_NAME).exists();
    }
}
