import java.util.Scanner;

public class MOBILE {
    int price;
    String brand;

    MOBILE() {
    }

    MOBILE(String brand) {
       this(brand,100000);  //cons chaining

    }

    MOBILE(String brand, int p) {
        this.brand = brand;
        this.price = p;

    }

    void display() {
        System.out.println("brandname is " + brand);
        System.out.println("price is " + price);
        System.out.println("\n");


    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("mobile details default values");
        MOBILE m1=new MOBILE();
        m1.display();

        System.out.println("enter mobile brand");
        String brand= sc.nextLine();

        MOBILE m2=new MOBILE(brand);
        m2.display();

        System.out.println("enter mobile brand");
         brand= sc.nextLine();
        System.out.println("enter mobile price");
        int p= sc.nextInt();


        MOBILE m3=new MOBILE(brand,p);
        m3.display();

    }
}