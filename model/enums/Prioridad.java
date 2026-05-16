package model.enums;

public enum Prioridad {
    ALTA, MEDIA, BAJA;

    @Override
    public String toString() {
        return name().charAt(0) + name().substring(1).toLowerCase();
    }
}
