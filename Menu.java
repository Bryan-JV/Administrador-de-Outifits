import java.util.Scanner;

public class Menu {
    static Scanner sc = new Scanner(System.in);

    Camisa[] camisas;
    Pantalon[] pantalones;
    Zapato[] zapatos;

    public Menu() {
        int cooldownCamisa = 5 / 2;
        int cooldownPantalon = 3 / 2;
        int cooldownZapato = 4 / 2;

        camisas = new Camisa[]{
            new Camisa("Nike negra", "Negro", "T-Shirt", "M", cooldownCamisa),
            new Camisa("Vans Gris", "Gris", "T-Shirt", "M", cooldownCamisa),
            new Camisa("Adidas Gris", "Gris", "T-Shirt", "M", cooldownCamisa),
            new Camisa("Rip Curl", "Blanco", "T-Shirt", "M", cooldownCamisa),
            new Camisa("Inter 2024-2025", "Azul", "Jersey", "M", cooldownCamisa)
        };

        pantalones = new Pantalon[]{
            new Pantalon("Cargo café", "32", 8, cooldownPantalon),
            new Pantalon("Pantalon de mezclilla", "32", 4, cooldownPantalon),
            new Pantalon("Ancho Mezclilla", "32", 4, cooldownPantalon)
        };

        zapatos = new Zapato[]{
            new Zapato("Adidas Campus", "Casual", "42", 87, cooldownZapato),
            new Zapato("Nike Jordan", "Casual", "42", 93, cooldownZapato),
            new Zapato("Nike AF1", "Casual", "43", 64, cooldownZapato),
            new Zapato("Pumas Suede XL", "Casual", "43", 98, cooldownZapato),
        };
    }

    public void mostrar() {
        int opcion = 0;
        while (opcion != 3) {
            System.out.println("\nMenu:");
            System.out.println("1- Armar outfit del dia");
            System.out.println("2- Consultar prendas");
            System.out.println("3- Salir");
            System.out.print("Digito: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                armarOutfit();
            } else if (opcion == 2) {
                consultarPrendas();
            } else if (opcion == 3) {
                break;
            } else {
                System.out.println("Opcion invalida");
            }
        }
        System.out.println("Hasta luego!");
    }

    private void armarOutfit() {
        System.out.println("\nArmar Outfir");

        Camisa camisa = elegirCamisa();
        Pantalon pantalon = elegirPantalon();
        Zapato zapato = elegirZapato();

        if (camisa != null && pantalon != null && zapato != null) {
            System.out.println("\nEl outfit es:");
            System.out.println(camisa.nombre);
            System.out.println(pantalon.nombre);
            System.out.println(zapato.nombre);

            camisa.usar();
            pantalon.usar();
            zapato.usar();
        }

        for (int i = 0; i < camisas.length; i++) {
            camisas[i].reducirCooldown();
        }
        for (int i = 0; i < pantalones.length; i++) {
            pantalones[i].reducirCooldown();
        }
        for (int i = 0; i < zapatos.length; i++) {
             zapatos[i].reducirCooldown();
        }

    }

    private Camisa elegirCamisa() {
        System.out.println("Camisas disponibles:");
        for (int i = 0; i < camisas.length; i++) {
            if (camisas[i].disponible()) {
                System.out.println((i+1) + "- " + camisas[i].nombre);
            }
        }
        System.out.print("Opción: ");
        int eleccion = sc.nextInt();
        eleccion--;
        if (eleccion >= 0 && eleccion < camisas.length && camisas[eleccion].disponible()) {
            return camisas[eleccion];
        } else {
            System.out.println("Opción inválida");
            return null;
        }
    }

    private Pantalon elegirPantalon() {
        System.out.println("Pantalones disponibles:");
        for (int i = 0; i < pantalones.length; i++) {
            if (pantalones[i].disponible()) {
                System.out.println((i+1) + "- " + pantalones[i].nombre);
            }
        }
        System.out.print("Opción: ");
        int eleccion = sc.nextInt();
        eleccion--;
        if (eleccion >= 0 && eleccion < pantalones.length && pantalones[eleccion].disponible()) {
            return pantalones[eleccion];
        } else {
            System.out.println("Opción inválida");
            return null;
        }
    }

    private Zapato elegirZapato() {
        System.out.println("Zapatos disponibles:");
        for (int i = 0; i < zapatos.length; i++) {
            if (zapatos[i].disponible()) {
                System.out.println((i+1) + "- " + zapatos[i].nombre);
            }
        }
        System.out.print("Opción: ");
        int eleccion = sc.nextInt();
        eleccion--;
        if (eleccion >= 0 && eleccion < zapatos.length && zapatos[eleccion].disponible()) {
            return zapatos[eleccion];
        } else {
            System.out.println("Opción inválida");
            return null;
        }
    }

    private void consultarPrendas() {
        System.out.println("\n*Camisas*");
        for (int i = 0; i < camisas.length; i++) {
            System.out.println(camisas[i].consultar());
            }
        System.out.println("\n*Pantalones*");
        for (int i = 0; i < pantalones.length; i++) {
            System.out.println(pantalones[i].consultar());
        }
        System.out.println("\n*Zapatos*");
        for (int i = 0; i < zapatos.length; i++) {
            System.out.println(zapatos[i].consultar());
        }
    }
}
