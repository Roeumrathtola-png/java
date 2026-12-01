package oop;

public class Person {
    String firstname,lastname; //instance variable
    public Person(String fn,String ln){//constructor
        firstname=fn;
        lastname=ln;
    }
    public String getFullName(){
        return firstname+" "+lastname;//method to get full name
    }
    public static void main(String[] args) {
        Person[] Allperson = new Person[5];//array of object


        Person p1=new Person("NEARY","SOKKLEY");
        Person p2=new Person("Phai","Phanit");
        Person p3=new Person("Dy","Oudom");
        Person p4=new Person("Prak","SOKKLEY");
        Person p5=new Person("jim","SOKKLEY");

        Allperson[0]=p1;
        Allperson[1]=p2;
        Allperson[2]=p3;
        Allperson[3]=p4;
        Allperson[4]=p5;

        for(int i=0;i<Allperson.length;i++){
            System.out.println(Allperson[i].getFullName());//print full name of each person in the array
        }


    }
    
}
