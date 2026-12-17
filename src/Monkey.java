// Monkey inherits shared animal information from RescueAnimal.
public class Monkey extends RescueAnimal {

	// Attributes specific to monkeys.
	private String tailLength;
	private String height;
	private String bodyLength;
	private String species;

	// Default constructor sets the animal type.
	public Monkey() {
		setAnimalType("monkey");
	}

	// Detailed constructor initializes inherited and monkey-specific attributes.
	public Monkey(String name, String species, String gender, String age, String weight,
				  String acquisitionDate, String acquisitionCountry, String trainingStatus,
				  boolean reserved, String inServiceCountry, String tailLength,
				  String height, String bodyLength) {
		setName(name);
		setSpecies(species);
		setGender(gender);
		setAge(age);
		setWeight(weight);
		setAcquisitionDate(acquisitionDate);
		setAcquisitionLocation(acquisitionCountry);
		setTrainingStatus(trainingStatus);
		setReserved(reserved);
		setInServiceCountry(inServiceCountry);
		setTailLength(tailLength);
		setHeight(height);
		setBodyLength(bodyLength);
		setAnimalType("monkey");
	}

	// Accessors return the monkey-specific attribute values.
	public String getTailLength() {
		return tailLength;
	}

	public String getHeight() {
		return height;
	}

	public String getBodyLength() {
		return bodyLength;
	}

	public String getSpecies() {
		return species;
	}

	// Mutators update the monkey-specific attribute values.
	public void setTailLength(String tailLength) {
		this.tailLength = tailLength;
	}

	public void setHeight(String height) {
		this.height = height;
	}

	public void setBodyLength(String bodyLength) {
		this.bodyLength = bodyLength;
	}

	public void setSpecies(String species) {
		this.species = species;
	}
}
