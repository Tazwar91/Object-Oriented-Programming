
class Car { 

    String make; 

    String model; 

    int year; 

 

    public void start() { 

        System.out.println("Car started"); 

    } 

 

    public void stop() { 

        System.out.println("Car stopped"); 

    } 

 

    public void drive(int distance) { 

        System.out.println("Car drove " + distance + " miles"); 

    } 

    public static void main(String[] args) { 

        Car myCar = new Car(); 

        myCar.make = "Toyota"; 

        myCar.model = "Camry"; 

        myCar.year = 2020; 

        myCar.start(); 

        myCar.drive(25); 

        myCar.stop(); 

    } 

} 

