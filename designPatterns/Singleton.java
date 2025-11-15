package designPatterns;
import java.time.LocalDateTime;

public final class Singleton{

    private static volatile Singleton instance=null;
    private String name;
    private Singleton(){
        this.name="instance-"+LocalDateTime.now();

    }
    public static Singleton getInstance(){
        if(instance==null){
            synchronized(Singleton.class) { 
                if(instance==null) instance=new Singleton();
            }
        }
        return instance;
    }
    public void displayName(){
        System.out.println(this.name);
    }
}