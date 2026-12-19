enum Action{
    Running, Stopped, Waiting, Drinking;
}
public class Enum2 {
    public static void main(String[] args) {
        Action s = Action.Drinking;
        switch(s){
            case Running:
                System.out.println("Running");
                break;
            case Stopped:
                System.out.println("Stopped");
                break;
            case Waiting:
                System.out.println("Waiting");
                break;
            case Drinking:
                System.out.println("Drinking");
                break;        
        }
    }
}
