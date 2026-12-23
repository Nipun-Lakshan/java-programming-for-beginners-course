class CellPhone {

    // Define attributes for the brand and model of the phone
    String brand = "TechPhone";
    String model = "X2";

    // Create a method `callDial` taking a parameter `long phoneNumber`
    // to simulate dialing a phone number (just print a message to the console)
    void callDial(long phoneNumber) {

        System.out.println("Dialing " + phoneNumber +
                " from my " + brand + " " + model);

    }

    // Create a method `hangUp` to simulate ending a call (just print a message to
    // the console)
    void hangUp() {

        System.out.println("Call Ended!");

    }

}

class Practice10 {

    public static void main(String[] args) {

        // Create an instance of CellPhone and use it to dial a number and then hang up
        CellPhone myPhone = new CellPhone();
        myPhone.callDial(94776010560L);
        myPhone.hangUp();

    }

}