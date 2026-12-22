package base.enums;

public enum CategoriaArticulo {
    ESQUIS("Esquís"),
    SNOWBOARD("Snowboard"),
    BOTAS("Botas"),
    ROPA_TECNICA("Ropa técnica"),
    PROTECCIONES("Cascos y protecciones"),
    ACCESORIOS("Gafas y accesorios");

    private final String ropa;

    CategoriaArticulo(String ropa) {
        this.ropa = ropa;
    }

    public String getRopa() {
        return ropa;
    }
}
