public class Zapato {
    String nombre;
    String tipo;
    String talla;
    int estado;
    int cooldownUso;
    int cooldownIdeal;

    public Zapato(String nombre, String tipo, String talla, int estado, int cooldownIdeal) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.talla = talla;
        this.estado = estado;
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
        return nombre + " | Tipo: " + tipo + " | Talla: " + talla + " | Estado: " + estado + "% | Cooldown: " + cooldownUso;
    }
}
