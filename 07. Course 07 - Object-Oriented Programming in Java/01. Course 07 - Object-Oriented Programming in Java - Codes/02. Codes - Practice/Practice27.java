class CellPhone {

    protected void display() {

        System.out.println("Basic cell phone display.");

    }

}

class Smartphone extends CellPhone {

    @Override
    public void display() {

        System.out.println("Smartphone with HD display.");

    }

}

class Practice27 {

    public static void main(String[] args) {

        CellPhone myPhone = new CellPhone();
        myPhone.display();
        Smartphone mySmartphone = new Smartphone();
        // This call should print "Smartphone with HD display." after your update
        mySmartphone.display();

    }

}