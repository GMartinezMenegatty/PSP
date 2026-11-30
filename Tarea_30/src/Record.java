public class Record {

    private int mejor_intento = 0;
    private String mejor_jugador = "";

    public synchronized void actualizarRecord(String nombre, int intentos) {
        if (mejor_intento == 0 || intentos < mejor_intento) {
            mejor_intento = intentos;
            mejor_jugador = nombre;
        }
    }

    public synchronized String getRecord() {
        if (mejor_intento == 0) {
            return "No hay récord";
        }
        return "Récord: " + mejor_intento
                + " intentos (" + mejor_jugador + ")";
    }
}