import java.util.Arrays;

public class Zoo {
    String name;
    String city;
    int nbrCages = 25;
    int nanimals = 0;
    Animal[] animals;

    public Zoo(String name, String city, int nbrCages) {
        this.name = name;
        this.city = city;
        this.nbrCages = 25;
        this.animals = new Animal[25];
        nanimals++;
    }

    public String displayZOO() {
        System.out.println("Zoo name: " + this.name);
        System.out.println("Zoo city: " + this.city);
        System.out.println("Zoo nbr cages: " + this.nbrCages);
        System.out.println("Zoo animals:" + Arrays.toString(animals));
        return "";
    }

    boolean addAnimal(Animal animal) {
        if (nanimals < animals.length) {
            animals[nanimals] = animal;
            nanimals++;
            return true;
        } else {
            return false;
        }
    }

    public Boolean removeAnimal(Animal animal) {
        for (int i = 0; i < nanimals; i++) {
            if (animals[i] == animal) {
                for (int k = i; k < nanimals - 1; k++) {
                    animals[k] = animals[k + 1];

                }
            }
            animals[nanimals - 1] = null;
            nanimals--;
            return true;
        }
        return false;
    }

    public boolean isFull() {
        return nanimals == animals.length;

    }

}
