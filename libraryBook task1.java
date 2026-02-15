import java.util.Scanner;

public class libraryBook {
    String title;
    double price;

    libraryBook(){
        this.title="unkown";
        this.price=0.0;

    }

    libraryBook(String title){
        this.title=title;
        this.price=500;


    }

    libraryBook(String title,double price){
        this.title=title;
        this.price=price;

    }

    void display(){
        System.out.println("book title is "+title);
        System.out.println("book price is "+price);

    }

    public static void main(String []args){
        Scanner sc=new Scanner(System.in);

        System.out.println("book with no data");
        libraryBook l1=new libraryBook();
        l1.display();

        System.out.println("enter book title");
        String title=sc.nextLine();

        libraryBook l2=new libraryBook(title);
        l2.display();


        System.out.println("enter book title");
        title = sc.nextLine();
        System.out.println("enter book price");
        double price=sc.nextDouble();
        sc.nextLine();

        libraryBook l3=new libraryBook(title,price);
        l3.display();



    }

}
