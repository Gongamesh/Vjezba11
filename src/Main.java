import java.io.*;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Unesite putanju datoteke. npr. C:/temp/original.pdf");
            String path = input.nextLine();

            FileInputStream inputFile = new FileInputStream(path);

            System.out.println("Unesite naziv kopije.");
            String copyPath = input.nextLine();


            File userFile = new File(copyPath);

            if(userFile.exists()) {
                if(userFile.delete()) {
                    System.out.println("Kopija obrisana.");
                }
            }

            FileOutputStream copy = new FileOutputStream(copyPath);

            int c;

            while ((c = inputFile.read()) != -1) {
                copy.write(c);
            }

            inputFile.close();
            copy.close();

        } catch (NullPointerException | FileNotFoundException e) {
            System.out.println("Nepostojeca datoteka");
        } catch (SecurityException e) {
            System.out.println("Neovlašteni pristup.");
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            System.out.println("Kopija kreirana.");
        }
    }
}
