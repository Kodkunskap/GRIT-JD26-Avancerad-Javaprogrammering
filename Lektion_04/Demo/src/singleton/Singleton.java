package singleton;

import java.util.Random;

public class Singleton {

    private int randomNumber;
    private static Singleton instance;

    private Singleton() {
        this.randomNumber = new Random().nextInt(100);
    }

    public static Singleton getInstance() {
        if(instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

    public int getRandomNumber() {
        return randomNumber;
    }
}
