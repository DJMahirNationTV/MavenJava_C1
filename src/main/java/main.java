import org.w3c.dom.ls.LSOutput;

class Message {
    protected String message = "I am alive and I am working";
}
public class main {
    public static void main(String[] args) {
        Message msg = new Message();
        System.out.println(msg.message);
    }
}
