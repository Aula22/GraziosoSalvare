import java.util.ArrayList;
import java.util.Scanner;

public class Driver {
    private static ArrayList<Dog> dogList = new ArrayList<Dog>();
    private static ArrayList<Monkey> monkeyList = new ArrayList<Monkey>();

    public static void main(String[] args) {
        initializeDogList();
        initializeMonkeyList();

        Scanner scanner = new Scanner(System.in);
        String choice = "";

        // Keep displaying the menu until the user chooses to quit.
        while (!choice.equalsIgnoreCase("q")) {
            displayMenu();
            choice = scanner.nextLine().trim();

            // Run the method associated with the user's menu selection.
            switch (choice.toLowerCase()) {
                case "1":
                    intakeNewDog(scanner);
                    break;
                case "2":
                    intakeNewMonkey(scanner);
                    break;
                case "3":
                    reserveAnimal(scanner);
                    break;
                case "4":
                    printAnimals("dog");
                    break;
                case "5":
                    printAnimals("monkey");
                    break;
                case "6":
                    printAnimals("available");
                    break;
                case "q":
                    System.out.println("Exiting application.");
                    break;
                default:
                    System.out.println("Invalid selection. Please enter 1, 2, 3, 4, 5, 6, or q.");
            }
        }
        scanner.close();
    }

    // Display the application menu.
    public static void displayMenu() {
        System.out.println("\n\n");
        System.out.println("\t\t\t\tRescue Animal System Menu");
        System.out.println("[1] Intake a new dog");
        System.out.println("[2] Intake a new monkey");
        System.out.println("[3] Reserve an animal");
        System.out.println("[4] Print a list of all dogs");
        System.out.println("[5] Print a list of all monkeys");
        System.out.println("[6] Print a list of all animals that are not reserved");
        System.out.println("[q] Quit application");
        System.out.println();
        System.out.println("Enter a menu selection");
    }

    // Add sample dogs to the list for testing.
    public static void initializeDogList() {
        Dog dog1 = new Dog("Spot", "German Shepherd", "male", "1", "25.6",
                "05-12-2019", "United States", "intake", false, "United States");
        Dog dog2 = new Dog("Rex", "Great Dane", "male", "3", "35.2",
                "02-03-2020", "United States", "Phase I", false, "United States");
        Dog dog3 = new Dog("Bella", "Chihuahua", "female", "4", "25.6",
                "12-12-2019", "Canada", "in service", true, "Canada");

        dogList.add(dog1);
        dogList.add(dog2);
        dogList.add(dog3);
    }

    // Optional sample-monkey initializer; users can add monkeys through the menu.
    public static void initializeMonkeyList() {
        // No sample monkeys are required.
    }

    // Collect a dog's information, prevent duplicate names, and add it to dogList.
    public static void intakeNewDog(Scanner scanner) {
        System.out.println("What is the dog's name?");
        String name = scanner.nextLine().trim();

        for (Dog dog : dogList) {
            if (dog.getName().equalsIgnoreCase(name)) {
                System.out.println("This dog is already in our system.");
                return;
            }
        }

        if (name.isEmpty()) {
            System.out.println("A dog name cannot be blank. Intake cancelled.");
            return;
        }

        System.out.println("What is the dog's breed?");
        String breed = scanner.nextLine().trim();
        System.out.println("What is the dog's gender?");
        String gender = scanner.nextLine().trim();
        System.out.println("What is the dog's age?");
        String age = scanner.nextLine().trim();
        System.out.println("What is the dog's weight?");
        String weight = scanner.nextLine().trim();
        System.out.println("What is the acquisition date (mm/dd/yyyy)?");
        String acquisitionDate = scanner.nextLine().trim();
        System.out.println("What is the acquisition country?");
        String acquisitionCountry = scanner.nextLine().trim();
        System.out.println("What is the training status?");
        String trainingStatus = scanner.nextLine().trim();
        System.out.println("What is the in-service country?");
        String inServiceCountry = scanner.nextLine().trim();

        // New dogs begin unreserved; the constructor assigns all supplied values.
        Dog newDog = new Dog(name, breed, gender, age, weight, acquisitionDate,
                acquisitionCountry, trainingStatus, false, inServiceCountry);
        dogList.add(newDog);
        System.out.println("Dog added successfully.");
    }

    // Collect monkey information, validate its name and approved species, and register it.
    public static void intakeNewMonkey(Scanner scanner) {
        System.out.println("What is the monkey's name?");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("A monkey name cannot be blank. Intake cancelled.");
            return;
        }

        for (Monkey monkey : monkeyList) {
            if (monkey.getName().equalsIgnoreCase(name)) {
                System.out.println("This monkey is already in our system.");
                return;
            }
        }

        System.out.println("What is the monkey's species?");
        String species = scanner.nextLine().trim();
        String[] approvedSpecies = {
                "Capuchin", "Guenon", "Macaque", "Marmoset", "Squirrel monkey", "Tamarin"
        };

        boolean validSpecies = false;
        for (String approved : approvedSpecies) {
            if (approved.equalsIgnoreCase(species)) {
                species = approved;
                validSpecies = true;
                break;
            }
        }

        if (!validSpecies) {
            System.out.println("Invalid species. Approved species are: Capuchin, Guenon, "
                    + "Macaque, Marmoset, Squirrel monkey, and Tamarin.");
            return;
        }

        System.out.println("What is the monkey's gender?");
        String gender = scanner.nextLine().trim();
        System.out.println("What is the monkey's age?");
        String age = scanner.nextLine().trim();
        System.out.println("What is the monkey's weight?");
        String weight = scanner.nextLine().trim();
        System.out.println("What is the acquisition date (mm/dd/yyyy)?");
        String acquisitionDate = scanner.nextLine().trim();
        System.out.println("What is the acquisition country?");
        String acquisitionCountry = scanner.nextLine().trim();
        System.out.println("What is the training status?");
        String trainingStatus = scanner.nextLine().trim();
        System.out.println("What is the in-service country?");
        String inServiceCountry = scanner.nextLine().trim();
        System.out.println("What is the tail length?");
        String tailLength = scanner.nextLine().trim();
        System.out.println("What is the height?");
        String height = scanner.nextLine().trim();
        System.out.println("What is the body length?");
        String bodyLength = scanner.nextLine().trim();

        // New monkeys begin unreserved and are stored in the monkey list.
        Monkey newMonkey = new Monkey(name, species, gender, age, weight, acquisitionDate,
                acquisitionCountry, trainingStatus, false, inServiceCountry,
                tailLength, height, bodyLength);
        monkeyList.add(newMonkey);
        System.out.println("Monkey added successfully.");
    }

    // Reserve the first unreserved animal matching the requested type and service country.
    public static void reserveAnimal(Scanner scanner) {
        System.out.println("Enter the animal type (dog or monkey):");
        String animalType = scanner.nextLine().trim();

        System.out.println("Enter the in-service country:");
        String country = scanner.nextLine().trim();

        if (animalType.equalsIgnoreCase("dog")) {
            for (Dog dog : dogList) {
                if (dog.getInServiceCountry().equalsIgnoreCase(country)
                        && !dog.getReserved()
                        && dog.getTrainingStatus().equalsIgnoreCase("in service")) {
                    dog.setReserved(true);
                    System.out.println(dog.getName() + " has been reserved.");
                    return;
                }
            }
        } else if (animalType.equalsIgnoreCase("monkey")) {
            for (Monkey monkey : monkeyList) {
                if (monkey.getInServiceCountry().equalsIgnoreCase(country)
                        && !monkey.getReserved()
                        && monkey.getTrainingStatus().equalsIgnoreCase("in service")) {
                    monkey.setReserved(true);
                    System.out.println(monkey.getName() + " has been reserved.");
                    return;
                }
            }
        } else {
            System.out.println("Invalid animal type. Please enter dog or monkey.");
            return;
        }

        System.out.println("No unreserved " + animalType + " is available in " + country + ".");
    }

    // Print dogs, monkeys, or the combined list of trained animals that are not reserved.
    public static void printAnimals(String listType) {
        if (listType.equalsIgnoreCase("dog")) {
            System.out.println("\nDogs:");
            for (Dog dog : dogList) {
                printAnimalDetails(dog);
            }
        } else if (listType.equalsIgnoreCase("monkey")) {
            System.out.println("\nMonkeys:");
            for (Monkey monkey : monkeyList) {
                printAnimalDetails(monkey);
            }
        } else if (listType.equalsIgnoreCase("available")) {
            System.out.println("\nAnimals in service and available:");
            boolean foundAvailable = false;

            for (Dog dog : dogList) {
                if (dog.getTrainingStatus().equalsIgnoreCase("in service") && !dog.getReserved()) {
                    printAnimalDetails(dog);
                    foundAvailable = true;
                }
            }

            for (Monkey monkey : monkeyList) {
                if (monkey.getTrainingStatus().equalsIgnoreCase("in service")
                        && !monkey.getReserved()) {
                    printAnimalDetails(monkey);
                    foundAvailable = true;
                }
            }

            if (!foundAvailable) {
                System.out.println("No animals are currently in service and available.");
            }
        } else {
            System.out.println("Unknown list option.");
        }
    }

    // Display the common details required for each animal.
    private static void printAnimalDetails(RescueAnimal animal) {
        System.out.println("Name: " + animal.getName()
                + " | Type: " + animal.getAnimalType()
                + " | Training status: " + animal.getTrainingStatus()
                + " | Acquisition country: " + animal.getAcquisitionLocation()
                + " | Reserved: " + animal.getReserved());
    }
}


