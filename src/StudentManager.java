import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    private static final String FILE_NAME = "students.ser";

    public void saveStudents(List<Student> students) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(students);
            System.out.println("✅ Students saved successfully!");
        } catch (IOException e) {
            System.out.println("❌ Error saving students: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public List<Student> loadStudents() {
        List<Student> students = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("ℹ️ No existing student file found. Starting fresh.");
            return students;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            students = (List<Student>) ois.readObject();
            System.out.println("✅ Students loaded successfully!");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ Class mismatch: " + e.getMessage());
        } catch (InvalidClassException e) {
            System.out.println("❌ Class version mismatch. File may be outdated.");
        } catch (StreamCorruptedException e) {
            System.out.println("❌ File corrupted. Starting with an empty list.");
        } catch (IOException e) {
            System.out.println("❌ Error reading file: " + e.getMessage());
        }
        return students;
    }
}

