// calculate area of rectangle  = length * breadth
import java.util.*;

class Main {


    public static void main(String[] args) 
    {

        Scanner input = new Scanner(System.in);
        double area,length,breadth;

        System.out.println("enter length and breadth : ");
        length = input.nextDouble();
        breadth = input.nextDouble();

        area = length * breadth;

        System.out.println(" Area of rectangle is " + area);
        
    }
    
}

