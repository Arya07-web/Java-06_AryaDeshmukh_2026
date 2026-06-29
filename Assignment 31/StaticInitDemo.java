class StaticInitDemo {
    static int a = 10;

    static {
        System.out.println("First static block: a = " + a);
        a = 20; // change value
    }

    static {
        System.out.println("Second static block: a = " + a);
    }

    static void showValue() {
        System.out.println("Static method: a = " + a);
    }

    public static void main(String[] args) {
        // Call static method
        StaticInitDemo.showValue();
    }
}
