package observable;

public class NewsChannel implements Observer {

    private String channelName;

    public NewsChannel(String name) {
        channelName = name;
    }

    @Override
    public void update(String news) {
        System.out.printf("%s fick följande nyheter: %s\n", channelName, news);
    }
}
