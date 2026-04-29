/*
 * Scientist class extends Person
 */
public class Scientist extends Person {

  // attributes
  String labCoatColour;
  String type;

  // constructor
  public Scientist(int height, String hairColour, boolean isAdult, String labCoatColour) {
    super(height, hairColour, isAdult);
    this.labCoatColour = labCoatColour;
  }

  // method to determine scientist type
  public void determineType() {
    if (labCoatColour.equalsIgnoreCase("Green")) {
      type = "Biologist";
    } else if (labCoatColour.equalsIgnoreCase("Purple")) {
      type = "Physicist";
    } else if (labCoatColour.equalsIgnoreCase("White")) {
      type = "Pharmacist";
    } else if (labCoatColour.equalsIgnoreCase("Blue")) {
      type = "Climatologist";
    } else if (labCoatColour.equalsIgnoreCase("Yellow")) {
      type = "Geneticist";
    } else if (labCoatColour.equalsIgnoreCase("Red")) {
      type = "Zoologist";
    } else {
      type = "Unknown";
    }
  }

  // method to print description
  public void printDetails() {
    determineType();

    System.out.println("Scientist Details:");
    System.out.println("Height: " + height);
    System.out.println("Hair Colour: " + hairColour);
    System.out.println("Adult: " + isAdult);
    System.out.println("Lab Coat Colour: " + labCoatColour);
    System.out.println("Type: " + type);
    System.out.println();
  }
}
