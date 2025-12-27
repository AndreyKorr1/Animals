import java.time.LocalDate;
import java.time.Period;

    class Animals {
    private String name;
    private String species;
    private LocalDate birthDate;
    private boolean vaccinated;
    private boolean neutered;
    private String healthStatus;

    public Animals(String name, String species, LocalDate birthDate, boolean vaccinated, boolean neutered, String healthStatus) {
        this.name = name;
        this.species = species;
        this.birthDate = birthDate;
        this.vaccinated = vaccinated;
        this.neutered = neutered;
        this.healthStatus = healthStatus;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSpecies() { return species; }
    public void setSpecies(String species) { this.species = species; }
    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
    public boolean isVaccinated() { return vaccinated; }
    public void setVaccinated(boolean vaccinated) { this.vaccinated = vaccinated; }
    public boolean isNeutered() { return neutered; }
    public void setNeutered(boolean neutered) { this.neutered = neutered; }
    public String getHealthStatus() { return healthStatus; }
    public void setHealthStatus(String healthStatus) { this.healthStatus = healthStatus; }

    public int getAge() {
        return Period.between(birthDate, LocalDate.now()).getYears();
    }

    public boolean isReadyForAdoption() {
        return vaccinated && neutered && healthStatus.equalsIgnoreCase("здоров");
    }

    public void vaccinate() {
        if (!vaccinated) {
            vaccinated = true;
            System.out.printf("%s вакцинирован(а).\n", name);
        } else {
            System.out.printf("%s уже вакцинирован(а).\n", name);
        }
    }

    public void neuter() {
        if (!neutered){
            neutered = true;
            System.out.printf("Стерилизован(а) \n");
        }
        else{
            System.out.printf("Животное уже стерилизовано \n");
        }
    }


    public static void main(String args[]) {
        Animals animal = new Animals("Барсик", "кошка",
                LocalDate.of(2022, 5, 10),
                false, true, "болен");


        animal.vaccinate();
        animal.neuter();
        System.out.println("Готов к усыновлению? " + animal.isReadyForAdoption());

    }
}
