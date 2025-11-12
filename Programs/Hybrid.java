public class Hybrid {
    interface Father {
        void property();
    }

    static class Grandfather {
        void legacy() {
            System.out.println("Legacy from Grandfather");
        }
    }

    static class Parent extends Grandfather implements Father {
        public void property() {
            System.out.println("Property from Father");
        }
    }

    static class Child extends Parent {
        void newIdeas() {
            System.out.println("Child brings new ideas");
        }
    }

    public static void main(String[] args) {
        Child c = new Child();
        c.legacy();     // from Grandfather
        c.property();   // from Father (interface)
        c.newIdeas();   // from Child
    }
}
