public class App {

    String normalstring = "something was happened";

    static String otherstring = "no baby is formed";

public void mymethod(){
    int localnumber = 10;
    System.out.println("number is " + localnumber);
    System.out.println("normal string is " + normalstring);
    System.out.println("otherstring is " + otherstring);
}

public static void main (String[] args){
    App object = new App();
    object.mymethod();
}
}