public record Jewelry(String name, String jewel, int beauty) {
    @Override
    public String toString() {
        return name + " (камень: " + jewel + ", красота: " + beauty + "/10)";
    }
}