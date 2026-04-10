public class GenericNumeric<T extends Number> {

    private T value;

    public GenericNumeric(T value) {
        this.value = value;
    }

    public double reciprocal() {
        return 1.0 / value.doubleValue();
    }

    public double fractionalPart() {
        double d = value.doubleValue();
        return d - (long) d;
    }

    public static <A extends Number, B extends Number> boolean absEqual(A a, B b) {
        return Math.abs(a.doubleValue()) == Math.abs(b.doubleValue());
    }

    public static void main(String[] args) {
        GenericNumeric<Double> a = new GenericNumeric<>(9.76);
        GenericNumeric<Integer> b = new GenericNumeric<>(5);

        System.out.println("Reciprocal of 5: " + b.reciprocal());
        System.out.println("Fractional part of 9.76: " + a.fractionalPart());
        System.out.println("absEqual(-7.5 , 7.5): " + absEqual(-7.5, 7.5f));
    }
}