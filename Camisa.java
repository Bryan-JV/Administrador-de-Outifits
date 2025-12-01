public class Camisa {
    String nombre;
    String color; 
    String tipo;
    String talla;
    int cooldownUso;
    int cooldownIdeal;
    
    

    public Camisa(String nombre, String color, String tipo, String talla, int cooldownIdeal) {
        this.nombre = nombre;
        this.color = color;
        this.tipo = tipo;
        this.talla = talla;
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
        return nombre + " | Color: " + color + " | Tipo: " + tipo + " | Talla: " + talla + " | Cooldown: " + cooldownUso;
    }
}
