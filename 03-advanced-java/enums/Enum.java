enum Status{
    Pending("Pending"), Approved("Approved"), Rejected("Rejected");
    private String status;
    Status(String status) {
        this.status = status;
    }
}
public class Enum {
    public static void main(String[] args) {
    Status[] sts = Status.values();
    for (Status s : sts) {
        System.out.println(s);
    
    }
}}
