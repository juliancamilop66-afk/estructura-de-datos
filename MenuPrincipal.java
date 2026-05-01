import java.util.Scanner;

public class MenuPrincipal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PatioCargue sistema = new PatioCargue(8);

        int opcion = 0;

        while (opcion != 7) {

            System.out.println("\n=== MENÚ ===");
            System.out.println("1. Registrar ingreso");
            System.out.println("2. Despachar");
            System.out.println("3. Consultar siguiente");
            System.out.println("4. Listar patio");
            System.out.println("5. Ocupación");
            System.out.println("6. Reporte");
            System.out.println("7. Salir");

            opcion = sc.nextInt();
            sc.nextLine();

            try {
                switch (opcion) {

                    case 1:
                        System.out.print("Placa: ");
                        String placa = sc.nextLine();

                        System.out.print("Conductor: ");
                        String conductor = sc.nextLine();

                        System.out.print("Bultos: ");
                        int bultos = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Destino: ");
                        String destino = sc.nextLine();

                        if (bultos < 1 || bultos > 700) {
                            System.out.println("Cantidad inválida.");
                            continue;
                        }

                        Camion nuevo = new Camion(placa, conductor, bultos, destino);
                        System.out.println(sistema.registrarIngreso(nuevo));
                        break;

                    case 2:
                        Camion salido = sistema.despachar();
                        System.out.println("Despachado: " + salido);
                        System.out.println("Tiempo: " + salido.tiempoEnPatio());
                        break;

                    case 3:
                        System.out.println("Siguiente: " + sistema.consultarSiguiente());
                        break;

                    case 4:
                        System.out.println(sistema.listarPatio());
                        break;

                    case 5:
                        System.out.println(sistema.ocupacion());
                        break;

                    case 6:
                        System.out.println(sistema.generarReporte());
                        break;

                    case 7:
                        System.out.println("Fin del programa.");
                        break;
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        sc.close();
    }
}