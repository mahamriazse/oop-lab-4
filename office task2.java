
import java.util.Scanner;
class office {

    String location;

    //constructor
    office(String location){
        this.location=location;



    }

    //COPY CONST
    office(office o){
        this.location=o.location;



    }

    void display() {
        System.out.println("office location" +location);

    }
}