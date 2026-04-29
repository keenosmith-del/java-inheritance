/*
 * Doctor class extends Person
 */
public class Doctor extends Person {

  // Attributes
  String ranking;
  int yearsExperience;

  // Constructor
  public Doctor(int height, String hairColour, boolean isAdult, int yearsExperience) {
    super(height, hairColour, isAdult);
    this.yearsExperience = yearsExperience;
  }

  // Method to determine ranking
  public void determineRanking() {
    if (yearsExperience <= 6) {
      ranking = "Medical student";
    } else if (yearsExperience <= 8) {
      ranking = "Intern";
    } else if (yearsExperience <= 16) {
      ranking = "Resident";
    } else if (yearsExperience <= 20) {
      ranking = "Fellow";
    } else {
      ranking = "Attending";
    }
  }

  // Method to print description
  public void printDetails() {
    determineRanking();

    System.out.println("Doctor Details:");
    System.out.println("Height: " + height);
    System.out.println("Hair Colour: " + hairColour);
    System.out.println("Adult: " + isAdult);
    System.out.println("Years Experience: " + yearsExperience);
    System.out.println("Ranking: " + ranking);
    System.out.println();
  }
}
