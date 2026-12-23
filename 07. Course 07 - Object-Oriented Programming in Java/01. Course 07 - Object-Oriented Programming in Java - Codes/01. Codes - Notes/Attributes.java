class CellPhone {

    public String brand = "iPhone";
    public String model = "15 Pro Max";
    public final String chargerType = "Type-C";

    public void callDial(String phoneNumber) {

        System.out.println("Dialing " + phoneNumber + " from my " + brand + " " + model);
    }

    public void hangUp() {

        System.out.println("Call ended.");

    }

    public void updateModel(String newModel) {

        this.model = newModel;
        System.out.println("Model updated to " + newModel);

    }

}

class Attributes {

    public static void main(String[] args) {

        // Create an instance of CellPhone
        CellPhone cellPhone = new CellPhone();
        cellPhone.callDial("+1-212-456-7890");
        cellPhone.hangUp();

    }

}