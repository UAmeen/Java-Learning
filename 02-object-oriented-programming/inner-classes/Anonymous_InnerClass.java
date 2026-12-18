class outerClass {
    private int outerVariable = 10;

    public void display() {
        System.out.println("In display method of outer class");
    }

    public int setouterVariable(int value) {
        outerVariable = value;
        return outerVariable;
    }

    public int getouterVariable() {
        return outerVariable;
    }
}

public class Anonymous_InnerClass {
    public static void main(String[] args) {

        outerClass obj = new outerClass() {
            @Override
            public void display() {
                System.out.println("In display method of anonymous inner class");
            }
        };

        obj.display();
        obj.setouterVariable(20);
        System.out.println(obj.getouterVariable());
    }
}
