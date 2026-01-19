public class Student {
  private String imie;
  private int wiek;
  private String dataUrodzenia;

  public Student(String imie, int wiek, String dataUrodzenia) {
    this.imie = imie;
    this.wiek = wiek;
    this.dataUrodzenia = dataUrodzenia;
  }

  public String getImie() {
    return imie;
  }

  public int getWiek() {
    return wiek;
  }

  public String getDataUrodzenia() {
    return dataUrodzenia;
  }

  public String toString() {
    return "Student: " + imie + " " + wiek + " " + dataUrodzenia;
  }
}