public class Pizza {
    private final int size;
    private final boolean cheese;
    private final boolean pepperoni;
    private final boolean bacon;

    private Pizza(PizzaBuilder builder) {
        this.size = builder.size;
        this.cheese = builder.cheese;
        this.pepperoni = builder.pepperoni;
        this.bacon = builder.bacon;
    }

    @Override
    public String toString() {
        return "Pizza{" + "size=" + size + ", cheese=" + cheese + ", pepperoni=" + pepperoni + ", bacon=" + bacon + '}';
    }

    public static class PizzaBuilder {
        private final int size;
        private boolean cheese;
        private boolean pepperoni;
        private boolean bacon;

        public PizzaBuilder(int size) {
            this.size = size;
        }

        public PizzaBuilder cheese() {
            this.cheese = true;
            return this;
        }

        public PizzaBuilder pepperoni() {
            this.pepperoni = true;
            return this;
        }

        public PizzaBuilder bacon() {
            this.bacon = true;
            return this;
        }

        public Pizza build() {
            return new Pizza(this);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Pizza p1 = new Pizza.PizzaBuilder(12).cheese().pepperoni().build();
        Pizza p2 = new Pizza.PizzaBuilder(10).bacon().build();

        System.out.println(p1);
        System.out.println(p2);
    }
}