public class Pila<T> {

    private T[] elementos;
    private int cantidad;
    private int capacidad;

    @SuppressWarnings("unchecked")
    public Pila(int capacidad) {
        this.capacidad = capacidad;
        this.elementos = (T[]) new Object[capacidad];
        this.cantidad = 0;
    }

    public void push(T elemento) {
        if (estaLlena()) {
            throw new RuntimeException("Pila llena");
        }

        // Insertar siempre al final
        elementos[cantidad] = elemento;
        cantidad++;
    }

    public T pop() {
        if (!tieneElementos()) {
            throw new RuntimeException("Pila vacía");
        }

        // Guardar el último
        T eliminado = elementos[cantidad - 1];

        // Limpiar posición (otra lógica)
        elementos[cantidad - 1] = null;

        cantidad--;

        return eliminado;
    }

    public boolean estaLlena() {
        return cantidad == capacidad;
    }

    public boolean tieneElementos() {
        return cantidad > 0;
    }

    public int cantidad() {
        return cantidad;
    }

    public T obtener(int i) {
        if (i < 0 || i >= cantidad) {
            throw new RuntimeException("Índice inválido");
        }
        return elementos[i];
    }

    public T verTopeSeguro() {
        if (!tieneElementos()) {
            throw new RuntimeException("Pila vacía");
        }
        return elementos[cantidad - 1];
    }
}