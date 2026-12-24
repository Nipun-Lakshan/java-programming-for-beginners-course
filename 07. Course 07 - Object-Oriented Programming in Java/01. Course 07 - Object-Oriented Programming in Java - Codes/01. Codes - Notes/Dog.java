class Dog {

  String breed; // Attribute 1
  int age; // Attribute 2

  // No-argument constructor
  Dog() {
    breed = "Unknown";
    age = 0;
  }

  // Parameterized constructor
  // Dog class constructor
  Dog(String breed, int age) {
    this.breed = breed; // Initialize attribute 1
    this.age = age; // Initialize attribute 2
    System.out.println("Initialized Dog class with breed=" + this.breed + " and age=" + this.age);
  }

  // Age-only constructor
  Dog(int age) {
    this.age = age;
    breed = "Unknown";
  }

  public static void main(String[] args) {

    // Create 'fido' using the Dog class constructor
    Dog fido = new Dog("Alsatian", 5); // Prints: Initialized Dog class with breed=Alsatian and age=5

    System.out.println(fido.breed); // prints: Alsatian
    System.out.println(fido.age); // prints: 5

    Dog dog1 = new Dog("Husky", 3);
    System.out.println(dog1.breed); // prints: Husky
    System.out.println(dog1.age); // prints: 3

    Dog dog2 = new Dog(10);
    System.out.println(dog2.breed); // prints: Unknown
    System.out.println(dog2.age); // prints: 10

    Dog dog3 = new Dog();
    System.out.println(dog3.breed); // prints: Unknown
    System.out.println(dog3.age); // prints: 0
  }

}