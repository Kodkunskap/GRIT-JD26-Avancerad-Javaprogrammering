import java.io.IOException;
import java.net.URI;

public class Main {

    public static void main() {

        try {

            // 1. Raw -- vi får body / sträng
            String chuck = DemoHttpClient.get(DemoHttpClient.RANDOM_JOKE);
            System.out.printf("Get request against Chuck Norris API: \n%s\n", chuck);

            // 2. POJO
            ChuckNorris cn = DemoHttpClient.fetchAsPojo(DemoHttpClient.RANDOM_JOKE);
            System.out.printf("Chuck Norris: %s\n", cn.getValue());

            // 3. POST - skicka ett objekt med hjälp av POST
            String created = DemoHttpClient.postJson(
                    DemoHttpClient.POSTS,
                    new NewPost("Hej", "Skapad från min Java-klient", 1)
            );
            System.out.printf("POST: %s\n", created);

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
