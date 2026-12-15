import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class Main {

    // Nyckelfilen får aldrig checkas in, se .gitignore
    private static final String KEY_FILE = "demo1-e6f23-firebase-adminsdk-fbsvc-78c62d6182.json";
    private static final String DATABASE_URL = "https://demo1-e6f23-default-rtdb.europe-west1.firebasedatabase.app";

    public static void main(String[] args) throws Exception {
        // 1. ANSLUT
        FirebaseOptions options = FirebaseOptions.builder()
                .setCredentials(loadCredentials())
                .setDatabaseUrl(DATABASE_URL)
                .build();
        FirebaseApp.initializeApp(options);

        DatabaseReference users = FirebaseDatabase.getInstance().getReference("users");

        // 2. REALTID: lyssnaren anropas varje gång något ändras under "users",
        //    oavsett om ändringen görs av det här programmet eller någon annan.
        ChildEventListener liveListener = users.addChildEventListener(new ChildEventListener() {
            @Override
            public void onChildAdded(DataSnapshot snapshot, String previousChildName) {
                System.out.println("  [live] added:   " + snapshot.getKey() + " " + snapshot.getValue());
            }

            @Override
            public void onChildChanged(DataSnapshot snapshot, String previousChildName) {
                System.out.println("  [live] changed: " + snapshot.getKey() + " " + snapshot.getValue());
            }

            @Override
            public void onChildRemoved(DataSnapshot snapshot) {
                System.out.println("  [live] removed: " + snapshot.getKey());
            }

            @Override
            public void onChildMoved(DataSnapshot snapshot, String previousChildName) {
            }

            @Override
            public void onCancelled(DatabaseError error) {
                System.err.println("  [live] error: " + error.getMessage());
            }
        });

        // 3. CREATE: push() skapar en unik nyckel, setValueAsync() skriver datan.
        //    Alla skrivningar är asynkrona och returnerar en ApiFuture.
        //    get() blockerar tills servern har svarat och kastar ett undantag om det gick fel.
        DatabaseReference newUser = users.push();
        newUser.setValueAsync(new User("Martin", 26)).get();
        System.out.println("CREATE ok, nyckel: " + newUser.getKey());

        // 4. READ: läsning sker via en lyssnare. En CompletableFuture gör om
        //    callbacken till något vi kan vänta på.
        User user = readOnce(newUser).getValue(User.class);
        System.out.println("READ ok: " + user);

        // 5. UPDATE: uppdaterar bara de fält som anges.
        newUser.updateChildrenAsync(Map.of("age", 29)).get();
        System.out.println("UPDATE ok");

        // 6. DELETE
        newUser.removeValueAsync().get();
        System.out.println("DELETE ok");

        // Ge realtidslyssnaren en chans att skriva ut de sista händelserna
        Thread.sleep(1000);

        // 7. STÄDA UPP: Firebase har egna trådar som annars håller programmet vid liv
        users.removeEventListener(liveListener);
        FirebaseApp.getInstance().delete();
        System.out.println("Demo complete!");
    }

    /**
     * Använder miljövariabeln GOOGLE_APPLICATION_CREDENTIALS om den är satt,
     * annars nyckelfilen i projektkatalogen.
     */
    private static GoogleCredentials loadCredentials() throws IOException {
        if (System.getenv("GOOGLE_APPLICATION_CREDENTIALS") != null) {
            return GoogleCredentials.getApplicationDefault();
        }
        try (FileInputStream serviceAccount = new FileInputStream(KEY_FILE)) {
            return GoogleCredentials.fromStream(serviceAccount);
        }
    }

    private static DataSnapshot readOnce(DatabaseReference ref) throws Exception {
        CompletableFuture<DataSnapshot> result = new CompletableFuture<>();
        ref.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                result.complete(snapshot);
            }

            @Override
            public void onCancelled(DatabaseError error) {
                result.completeExceptionally(error.toException());
            }
        });
        return result.get();
    }
}
