public enum DiscountRule {
    NONE(0) {
        @Override
        public double calculateDiscount(double subtotal) { return 0.0; }
    },
    FESTIVAL_10_PERCENT(10) {
        @Override
        public double calculateDiscount(double subtotal) { return subtotal * 0.10; }
    },
    FLAT_500_OFF(500) {
        @Override
        public double calculateDiscount(double subtotal) {
            return subtotal >= 2000 ? 500.0 : 0.0; // Flat Rs 500 off only on orders above 2000
        }
    };

    private final double value;
    DiscountRule(double value) { this.value = value; }
    public abstract double calculateDiscount(double subtotal);
}
