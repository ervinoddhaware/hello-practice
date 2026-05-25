
class Calculator{
    public int add(int x, int y){
        System.out.println("the addition of a + b = "+(x+y));
        return 21;
    }

}

public class PracticeCalculator {
    public static void main (String[] args){

        int a = 20, b = 30;

        Calculator cal = new Calculator();
       int result = cal.add(a, b);
       System.out.println(result);


    }
}
