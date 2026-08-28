import java.util.Scanner; 

public class cwh_ps1 {
    public static void main(String[] args) {
        //problem 1
        // int a = 44;
        // int b = 33;
        // int c = 44;
        // int sum = a+b+c;
        // System.out.println(sum);

            //problem 2
        //    float subject1 = 85;
        //    float subject2 = 80;
        //    float subject3 = 84;
        //    float cgpa=(subject1+subject2+subject3)/30;
        //    System.out.println(cgpa);

        // System.out.println("What is your name:");
        // Scanner sc = new Scanner(System.in);
        // String name = sc.next();
        // System.out.println("Hello"+ "name"+ "hava a good day!");
        
      //  problem 4
    //   Scanner sc = new Scanner(System.in);
    //   System.out.println("Enter distance in kilometers:");
    //   double km = sc.nextDouble();
    //   double miles = km*62137;
    //   System.out.println("Distance in miles= +miles");
    //   sc.close();
         // problem 5
        //  System.out.println("Enter your number:");
        //  Scanner sc = new Scanner(System.in);
        //  System.out.println(sc.hasNextInt());

        //problem 6
        // System.out.println("what is your name:");
        // Scanner sc = new Scanner(System.in);
        // String name = sc.next();
        // System.out.println("Hello" +"name"+ "have a goog day!");
        // Quick Quiz 1
    
        // int b = 1;
        // int c = 4;
        // int k = b*c/2;
        // System.out.println(k);

        // //quiz 2
        // int b =1;
        // int c= 4;
        // int a = 5;
        // int k = b*b-(4*a*c)/(2*a);
        // System.out.println(k);


        //Quiz 1
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks of 5 subjects");
        float m1 = sc.nextFloat();
        float m2  = sc.nextFloat();
        float m3 = sc.nextFloat();
        float m4 = sc.nextFloat();
        float m5 = sc.nextFloat();
        float total = m1+m2+m3+m4+m5;
        float percentage = (total/500)*100;
        System.out.println("Percentage="+percentage+"%");


    }
}