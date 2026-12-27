class BasicCellPhone {

    protected String batteryType = "Removable";

    public void powerOn() {

        System.out.println("Basic CellPhone powering on with " + batteryType + " battery.");

    }

}

class CellPhone extends BasicCellPhone {

    protected String batteryType = "Non-removable";

    // Overrides powerOn method from BasicCellPhone
    public void powerOn() {

        System.out.println("Smartphone powering on with " + batteryType + " battery.");

    }

}

class Practice26 {

    public static void main(String[] args) {

        CellPhone myPhone = new CellPhone();
        myPhone.powerOn(); // Displays: Smartphone powering on with Non-removable battery.

    }

}