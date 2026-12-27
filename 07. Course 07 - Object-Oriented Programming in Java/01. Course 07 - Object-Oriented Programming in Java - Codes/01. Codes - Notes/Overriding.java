class CellPhone {

    // Attribute in the Parent Class
    public boolean hasTouchScreen = false;

    // Protected Attribute in Parent Class
    protected boolean hasPhysicalKeypad = true;

    // Parent Class Method
    public void displayBatteryStatus() {

        System.out.println("Battery status displayed with an icon.");

    }

}

class Smartphone extends CellPhone {

    // Attribute Overridden in the Child Class
    public boolean hasTouchScreen = true;

    // Attribute Overridden in the Child Class
    protected boolean hasPhysicalKeypad = false;

    // Child Class Method
    @Override
    public void displayBatteryStatus() {

        System.out.println("Battery status displayed as a percentage.");

    }

}

class Overriding {

    public static void main(String[] args) {

        CellPhone phone = new CellPhone();
        // Error! Can't directly access protected field
        System.out.println(phone.hasPhysicalKeypad);

    }

}