class CellPhone {

    String brand = "TechPhone";
    String model = "X2";
    final String chargerType = "Micro-USB";

    // Write a method 'makeCall' to simulate making a phone call
    void makeCall() {

        System.out.println("Making a call with the " + this.model + " by " + this.brand + "...");

    }

}

class Practice09 {

    public static void main(String[] args) {

        // Create a CellPhone object and call the 'makeCall' method
        CellPhone myPhone = new CellPhone();
        myPhone.makeCall();

    }

}