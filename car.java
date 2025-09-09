package BuPashaTugas;

public class car {
    int numDoors;
    boolean isElectric;
    
    public car() {
        numDoors = 4;
        isElectric = false;
    }

    public car(int numDoors, boolean isElectric) {
        
    }  

    public void print() {
        System.out.println("Number of doors: " + numDoors);
        System.out.println("Is electric: " + isElectric);
    }

}