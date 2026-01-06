public class VariablesDemo {
   
    int instanceVar = 10;
    static int staticVar = 20;

    void show(){

        int localVar = 30;
        System.out.println("Local Variable : " + localVar);
    }

    public static void main(String[] args) {
        
        VariablesDemo obj = new VariablesDemo();
        System.out.println("Instance Variable : " + obj.instanceVar);
        System.out.println("Static Variable : " + staticVar);

        obj.show();
    }
}
