import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PatioCargue {

    private Pila<Camion> patio;
    private List<Camion> despachados;

    public PatioCargue(int capacidad) {
        patio = new Pila<>(capacidad);
        despachados = new ArrayList<>();
    }

    public String registrarIngreso(Camion camion) {

        // Validación diferente (bandera)
        boolean repetida = false;

        for (int i = 0; i < patio.cantidad(); i++) {
            if (patio.obtener(i).getPlaca().equals(camion.getPlaca())) {
                repetida = true;
                break;
            }
        }

        if (repetida) {
            return "Error: placa repetida.";
        }

        if (patio.estaLlena()) {
            return "Patio lleno: el camión " + camion.getPlaca() + " debe esperar.";
        }

        patio.push(camion);
        return "Ingreso registrado correctamente.";
    }

    public Camion despachar() {

        if (!patio.tieneElementos()) {
            throw new RuntimeException("No hay camiones para despachar.");
        }

        Camion c = patio.pop();

        // lógica separada
        LocalDateTime salida = LocalDateTime.now();
        c.setHoraSalida(salida);

        despachados.add(c);

        return c;
    }

    public Camion consultarSiguiente() {

        if (!patio.tieneElementos()) {
            throw new RuntimeException("Patio vacío.");
        }

        return patio.verTopeSeguro();
    }

    public String listarPatio() {

        StringBuilder sb = new StringBuilder();

        int i = patio.cantidad() - 1;

        while (i >= 0) {
            sb.append(patio.obtener(i)).append("\n");
            i--;
        }

        return sb.toString();
    }

    public String ocupacion() {
        int ocupados = patio.cantidad();
        return "Ocupados: " + ocupados + " de 8";
    }

    public String generarReporte() {

        if (despachados.isEmpty()) {
            return "No hay despachos registrados.";
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < despachados.size(); i++) {
            Camion c = despachados.get(i);

            sb.append(c).append("\n");
            sb.append("Tiempo en patio: ").append(c.tiempoEnPatio()).append("\n\n");
        }

        return sb.toString();
    }
}