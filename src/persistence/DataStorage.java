
package persistence;

import java.io.*;

import data.FarmData;

import model.Cattle;
import model.Goat;
import model.Duck;
import model.Purchase;
import model.Sale;
import model.Expense;

import java.util.ArrayList;

public class DataStorage {

    private static final String FILE_NAME = "haquecattle.dat";

    // Save all application data
    public static void saveData() {

        try (ObjectOutputStream output =
                new ObjectOutputStream(
                    new FileOutputStream(FILE_NAME))) {

            output.writeObject(FarmData.cattleList);
            output.writeObject(FarmData.goatList);
            output.writeObject(FarmData.duckList);

            output.writeObject(FarmData.purchaseList);
            output.writeObject(FarmData.saleList);
            output.writeObject(FarmData.expenseList);

            System.out.println("All data saved successfully!");

        } catch (IOException e) {

            System.out.println("Data saving failed!");
            e.printStackTrace();
        }
    }

    // Load all application data
    @SuppressWarnings("unchecked")
    public static void loadData() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("No previous data found. Starting fresh.");
            return;
        }

        try (ObjectInputStream input =
                new ObjectInputStream(
                    new FileInputStream(FILE_NAME))) {

            FarmData.cattleList =
                (ArrayList<Cattle>) input.readObject();

            FarmData.goatList =
                (ArrayList<Goat>) input.readObject();

            FarmData.duckList =
                (ArrayList<Duck>) input.readObject();

            FarmData.purchaseList =
                (ArrayList<Purchase>) input.readObject();

            FarmData.saleList =
                (ArrayList<Sale>) input.readObject();

            FarmData.expenseList =
                (ArrayList<Expense>) input.readObject();

            System.out.println("All previous data loaded successfully!");

        } catch (IOException | ClassNotFoundException e) {

            System.out.println("Data loading failed!");
            e.printStackTrace();
        }
    }
}
