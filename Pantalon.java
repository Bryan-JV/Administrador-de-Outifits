public class Pantalon {
    String nombre;
    String talla;
    int bolsillos;
    int cooldownUso;
    int cooldownIdeal;

    public Pantalon(String nombre, String talla, int bolsillos, int cooldownIdeal) {
        this.nombre = nombre;
        this.talla = talla;
        this.bolsillos = bolsillos;
        this.cooldownUso = 0;
        this.cooldownIdeal = cooldownIdeal;
    }

    public void usar() {
        cooldownUso = cooldownIdeal + 1;
    }

    public void reducirCooldown() {
        if (cooldownUso > 0){
            cooldownUso--;
        }
    }

    public boolean disponible() {
        return cooldownUso == 0;
    }

    public String consultar() {
        return nombre + " | Talla: " + talla + " | Bolsillos: " + bolsillos + " | Cooldown: " + cooldownUso;
    }
}
