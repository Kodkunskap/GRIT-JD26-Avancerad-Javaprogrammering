import java.io.IOException;
import java.net.URI;

public class Main {

    public static void main() {

        try {

            String chuck = DemoHttpClient.get(DemoHttpClient.RANDOM_JOKE);
            System.out.printf("Get request against Chuck Norris API: \n%s\n", chuck);

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
