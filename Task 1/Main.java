/*
 * Test class for Scientist and Doctor
 */
public class Main {

  public static void main(String[] args) {

    // Scientists
    Scientist s1 = new Scientist(170, "Brown", true, "Green");
    Scientist s2 = new Scientist(180, "Black", true, "Purple");

    s1.printDetails();
    s2.printDetails();

    // Doctors
    Doctor d1 = new Doctor(175, "Blonde", true, 5);
    Doctor d2 = new Doctor(165, "Red", true, 15);

    d1.printDetails();
    d2.printDetails();
  }
}
