
package poo;

public class POO {

    public static void main(String[] args) {
        
        var person = new Person("Samuel", 17);
        
        person.name = "Samuel";
        person.age = 17;
        
        person.sayHello();
        
        person.name = "SamuelOrtizGar";
        System.out.println(person.name);
    }
    
}

