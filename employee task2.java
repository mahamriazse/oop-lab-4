import java.util.Scanner;


 class employee {

    office OFFICE;
    String name;
    int age;

    //cons
    employee(String name,int age,office OFFICE){
        this.name=name;
        this.age=age;
        this.OFFICE=OFFICE;


    }

    //deep copy
    employee(employee o){
        this.name=o.name;
        this.age=o.age;
        this.OFFICE =new office(o.OFFICE);//DEEP COPY DONE


    }

    void display(){
        System.out.println("name: "+name+"\n age: "+age);
        OFFICE.display();

    }

    public static void main(String []args){
        Scanner sc = new Scanner(System.in);

        System.out.println("enter employee name");
        String name=sc.nextLine();

        System.out.println("enter age");
        int age=sc.nextInt();
        sc.nextLine();

        System.out.println("enter office location");
        String location=sc.nextLine();



        office o1=new office(location);
        employee e1=new employee(name,age,o1);

        employee e2=new employee(e1);
        
        System.out.println("enter new office location for"+name);
        String newlocation=sc.nextLine();

        e1.OFFICE.location=newlocation;
        System.out.println("original employee info");
        e1.display();


        System.out.println("employee updated info");
        e2.display();









    }

}
