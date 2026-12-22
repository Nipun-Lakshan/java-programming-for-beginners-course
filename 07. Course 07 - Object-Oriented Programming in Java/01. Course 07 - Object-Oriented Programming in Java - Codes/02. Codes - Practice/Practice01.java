class Automobile {
    
    void startEngine() {
        System.out.println("The engine is starting!");
    }
    
}

class Practice01 {
    
    public static void main(String[] args) {
        Automobile myCar = new Automobile();
        myCar.startEngine(); // This will print "The engine is starting!"
    }
    
}