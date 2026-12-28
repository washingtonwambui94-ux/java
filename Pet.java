import java.util.Scanner;
import java.util.ArrayList;

public class Pet {
    private String petName, petType, petOwner;
    private int petAge;

    public String getPetName() {
        return petName;
    }

    public String getPetType() {
        return petType;
    }

    public String getPetOwner() {
        return petOwner;
    }

    public int getPetAge() {
        return petAge;
    }

    public void setPetName(String petName) {
        this.petName = petName;
    }

    public void setPetType(String petType) {
        this.petType = petType;
    }

    public void setPetOwner(String petOwner) {
        this.petOwner = petOwner;
    }

    public void setPetAge(int petAge) {
        this.petAge = petAge;
    }

    public String toString() {
        return petName + " " + petType + " " + petOwner;
    }

    public static void main(String[] args) {
        String petName, petType, petOwner;
        int petAge;
        boolean done = false;
        Scanner in = new Scanner(System.in);
        ArrayList<Pet> newPet = new ArrayList<Pet>();
        while (!done) {
            System.out.println("Enter pet name, pet type, pet owner and pet age");
            petName = in.nextLine();
            petType = in.nextLine();
            petOwner = in.nextLine();
            petAge = in.nextInt();
            Pet p = new Pet();
            p.setPetName(petName);
            p.setPetOwner(petOwner);
            p.setPetType(petType);
            p.setPetAge(petAge);
        }
        in.close();
    }
}
