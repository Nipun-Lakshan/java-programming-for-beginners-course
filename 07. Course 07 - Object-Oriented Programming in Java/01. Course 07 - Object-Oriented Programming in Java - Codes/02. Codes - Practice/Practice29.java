class BasicPhone {

    protected void powerOn() {

        System.out.println("BasicPhone powering on.");

    }

}

class SmartPhone extends BasicPhone {

    // Override the powerOn method to announce that the SmartPhone is powered by a
    // touch screen.
    @Override
    protected void powerOn() {

        System.out.println("SmartPhone is powered by a touch screen.");

    }

}

class Practice29 {

    public static void main(String[] args) {

        SmartPhone myPhone = new SmartPhone();
        // Call the powerOn method on myPhone object.
        myPhone.powerOn();

    }

}