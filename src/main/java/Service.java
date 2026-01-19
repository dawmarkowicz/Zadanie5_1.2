import java.io.*;

public class Service {
  public void zapiszStudenta(Student student) {
    try {
      FileWriter writer = new FileWriter("db.txt", true);
      writer.write(student.getImie() + " " + student.getWiek() + " " + student.getDataUrodzenia() + "\n");
      writer.close();

    } catch (Exception exeption) {
      System.out.println(exeption.getMessage());
    }
  }

  public void findStudentByName(String name) {
    BufferedReader reader = null;
    boolean found = false;
    try {
      reader = new BufferedReader(new FileReader("db.txt"));
      String line;
      while ((line = reader.readLine()) != null) {
        String[] data = line.split(" ");
        String imie = data[0];
        String wiek = data[1];
        String dataUrodzenia = data[2];
        if (imie.equals(name)) {
          System.out.println("Znaleziono studenta: " + imie + " " + wiek + " " + dataUrodzenia);
          found = true;
        }
      }
    } catch (Exception exeption) {
      System.out.println("blad odczytu pliku");
    } finally {
      try {
        if (reader != null) {
          reader.close();
        }
      } catch (Exception exeption) {
        System.out.println("blad zamykania pliku");
      }
    }
    if (!found) {
      System.out.println("Nie znaleziono studenta o podanym imieniu");
    }
  }

  public void wypiszStudentow() {
    try {
      BufferedReader br = new BufferedReader(new FileReader("db.txt"));
      String linia;
      while ((linia = br.readLine()) != null) {
        System.out.println(linia);
      }
      br.close();

    } catch (Exception exeption) {
      System.out.println(exeption.getMessage());
    }
  }
}