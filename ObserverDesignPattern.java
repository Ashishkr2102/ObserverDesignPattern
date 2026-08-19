import java.util.*;
interface ISubscriber{
    void update();
}
interface IChannel{
    void subscribe(ISubscriber subscriber);
    void unsubscribe(ISubscriber subscriber);
    void notifysubscriber();

}
class Channel implements IChannel{
    List<ISubscriber> subscribers;
    private String name;
    private String LatestVideo; 
       public Channel(String n){
        this.name=n;
        subscribers=new ArrayList<>();
       }
       @Override
       public void subscribe(ISubscriber subscriber){
       if (!subscribers.contains(subscriber)) {
            subscribers.add(subscriber);
        }

       }
       @Override 
       public void unsubscribe(ISubscriber subscriber){
           subscribers.remove(subscriber);
       }
       @Override 
       public void notifysubscriber() {
                for(ISubscriber sub:subscribers){
                    sub.update();
                }
       }
       public void uploadVideo(String title){
        LatestVideo=title;
             System.out.println("\n[" + name + " uploaded \"" + title + "\"]");
             notifysubscriber();
       }
       public String getLatestVideo(){
        return LatestVideo;
       }

}
class Subscriber implements ISubscriber{
    private String name;
    private Channel channel;
    public Subscriber(String n,Channel c){
        this.name=n;
        this.channel=c;

    }
    public void update(){
        System.out.println("HEY"+name+channel.getLatestVideo());
    }
}
public class ObserverDesignPattern{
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
