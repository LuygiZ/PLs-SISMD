public record Order(int id) {

    @Override
    public String toString() {
        return "Order #" + id;
    }
}
