package observable;

public class ObservableDemo {

    public void demo() {

        NewsAgency tt = new  NewsAgency();      // Observable
        NewsChannel sydsvenskan = new NewsChannel("Sydsvenska Dagbladet");
        NewsChannel hd = new NewsChannel("Helsingborgs Dagblad");

        // Start to subscribe to the events:
        tt.addObserver(sydsvenskan);
        tt.addObserver(hd);

        // Send a message to the subscribes (publish/dispatch event)
        tt.notifyObservers("Braking! Sweden has gotten a new government!");
        tt.notifyObservers("Sports! Maglasäte IF beats Malmö FF in local Derby!");

    }

}
