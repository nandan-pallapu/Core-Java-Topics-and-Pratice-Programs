class InstanceVariableExample {
    int number = 100; // Instance variable

    void display() {
        System.out.println("Instance Variable: " + number);
    }

    public static void main(String[] args) {
        InstanceVariableExample obj1 = new InstanceVariableExample();
        obj1.display();

        InstanceVariableExample obj2 = new InstanceVariableExample();
        obj2.number = 200;
        obj2.display();
    }
}
