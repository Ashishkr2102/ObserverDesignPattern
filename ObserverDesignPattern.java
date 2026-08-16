import java.util.*;
interface ISubscriber {
    void update();
}
interface Ichannel{
    void subscribe(ISubscriber s);
    void unsubscribe(ISubscriber s);
    void notifySubscriber();
}
class Channel implements Ichannel{
    private List<ISubscriber> subscribers;
    private String name;
    private String latestVideo;
    public Channel(String name){
        this.name=name;
        this.subscribers=new ArrayList<>();
    }
    @Override
    public void subscribe(ISubscriber s){
        if(!subscribers.contains(s)){
            subscribers.add(s);
        }
    }
         @Override
           public void unsubscribe(ISubscriber subscriber) {
             subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscriber() {
        for (ISubscriber sub : subscribers) {
            sub.update();
        }
    }
    
    public void uploadVideo(String title) {
        latestVideo = title;
        System.out.println("\n[" + name + " uploaded \"" + title + "\"]");
        notifySubscriber();
    }

    public String getVideoData() {
        return "\nCheckout our new Video : " + latestVideo + "\n";
    }
}
class Subscriber implements ISubscriber {
    private String name;
    private Channel channel;

    public Subscriber(String name, Channel channel) {
        this.name = name;
        this.channel = channel;
    }

    @Override
    public void update() {
        System.out.println("Hey " + name + "," + channel.getVideoData());
    }
}
public  class ObserverDesignPattern{
public static void main(String args[]){
    System.out.println("Hello world");
      Channel channel = new Channel("CoderArmy");

        Subscriber subs1 = new Subscriber("Varun", channel);
        Subscriber subs2 = new Subscriber("Tarun", channel);

        // Varun and Tarun subscribe to CoderArmy
        channel.subscribe(subs1);
        channel.subscribe(subs2);

        // Upload a video: both Varun and Tarun are notified
        channel.uploadVideo("Observer Pattern Tutorial");

        // Varun unsubscribes; Tarun remains subscribed
        channel.unsubscribe(subs1);

        // Upload another video: only Tarun is notified
        channel.uploadVideo("Decorator Pattern Tutorial");
}
}