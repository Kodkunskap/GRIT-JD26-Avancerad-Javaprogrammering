package singleton;

public class SingletonDemo {

    public void demo() {

        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();
        Singleton s3 = Singleton.getInstance();

        System.out.println("s1 = " + s1.getRandomNumber());
        System.out.println("s2 = " + s2.getRandomNumber());
        System.out.println("s3 = " + s3.getRandomNumber());

    }

}
