package org.example;


public class Main {
    public static void main(String[] args) {
        //Q1-------------->
        Book b1 = new Book("light is there", 144, "Saud");
        Book b2 = new Book("light is not there", 200, "Saud");
        Movie m1 = new Movie("Dexter", 11, "Saud");
        Movie m2 = new Movie("Dexter2", 20, "Saud");

        System.out.println("Books: ");
        System.out.println("before discount: " + b1.getPrice());
        System.out.println("After discount: " + b1.getDiscount());
        System.out.println("before discount: " + b2.getPrice());
        System.out.println("After discount: " + b2.getDiscount());

        System.out.println("Movies: ");
        System.out.println("before discount: " + m1.getPrice());
        System.out.println("After discount: " + m1.getDiscount());
        System.out.println("before discount: " + m2.getPrice());
        System.out.println("After discount: " + m2.getDiscount());

        //Q2-------------->
        MovablePoint point= new MovablePoint(0,0,1,1);
        //moving the point to x=3 and y=-1
        point.moveRight();
        point.moveRight();
        point.moveRight();
        point.moveDown();
        System.out.println("The point coordination is: x = "+point.getX()+" y = "+point.getY());

    }
}