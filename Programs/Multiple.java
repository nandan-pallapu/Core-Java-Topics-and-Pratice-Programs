public class Multiple {
    interface Father {
        void house();
    }

    interface Mother {
        void car();
    }

    static class Child implements Father, Mother {
        public void house() {
            System.out.println("Child gets house from Father");
        }

        public void car() {
            System.out.println("Child gets car from Mother");
        }

        void ownBusiness() {
            System.out.println("Child starts own business");
        }
    }

    public static void main(String[] args) {
        Child c = new Child();
        c.house();
        c.car();
        c.ownBusiness();
    }
}

