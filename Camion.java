import java.time.Duration;
import java.time.LocalDateTime;

public class Camion {

    private String placa;
    private String conductor;
    private int bultosCargados;
    private String destino;
    private LocalDateTime horaIngreso;
    private LocalDateTime horaSalida;

    public Camion(String placa, String conductor, int bultosCargados, String destino) {
        this.placa = placa;
        this.conductor = conductor;
        this.bultosCargados = bultosCargados;
        this.destino = destino;
        this.horaIngreso = LocalDateTime.now();
    }

    public String getPlaca() { return placa; }
    public String getConductor() { return conductor; }
    public int getBultosCargados() { return bultosCargados; }
    public String getDestino() { return destino; }

    public void setHoraSalida(LocalDateTime horaSalida) {
        this.horaSalida = horaSalida;
    }

    public String tiempoEnPatio() {
        if (horaSalida == null) return "Aún en patio";

        Duration d = Duration.between(horaIngreso, horaSalida);
        long h = d.toHours();
        long m = d.toMinutes() % 60;
        long s = d.getSeconds() % 60;

        return String.format("%02d:%02d:%02d", h, m, s);
    }

    @Override
    public String toString() {
        return "[ " + placa + " | " + conductor + " | " + bultosCargados + " bultos | " + destino + " ]";
    }
}