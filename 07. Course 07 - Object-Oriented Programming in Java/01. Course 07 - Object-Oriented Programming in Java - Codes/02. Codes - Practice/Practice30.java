class CellPhone {

    void connectToInternet() {

        System.out.println("Connecting through 3G...");

    }

}

class SmartPhone extends CellPhone {

    @Override
    void connectToInternet() {

        System.out.println("Connecting through Wi-Fi...");

    }

}

class Practice30 {

    public static void main(String[] args) {

        SmartPhone myPhone = new SmartPhone();
        myPhone.connectToInternet();

    }

}