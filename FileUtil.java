import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class FileUtil {

    private static final String FILE_NAME = "inventory.dat";

    public static void saveToFile(Map<Integer, Product> inventory) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(inventory);
        } catch (IOException e) {
            System.out.println("Error saving data.");
        }
    }

    @SuppressWarnings("unchecked")
    public static Map<Integer, Product> loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return new HashMap<>();
        }

        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (Map<Integer, Product>) ois.readObject();
        } catch (Exception e) {
            System.out.println("Error loading data.");
            return new HashMap<>();
        }
    }
}
