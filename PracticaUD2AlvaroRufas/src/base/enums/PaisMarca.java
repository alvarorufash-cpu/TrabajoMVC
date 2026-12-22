package base.enums;

public enum PaisMarca {
    ESPANA("España"),
    FRANCIA("Francia"),
    AUSTRIA("Austria"),
    ITALIA("Italia"),
    SUIZA("Suiza"),
    ESTADOS_UNIDOS("Estados Unidos"),
    CHINA("China");

    private String pais;

    PaisMarca(String pais){
        this.pais = pais;
    }

    public String getPais() {
        return pais;
    }
}
