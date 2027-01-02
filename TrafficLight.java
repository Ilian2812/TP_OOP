/**
 * Un feu de circulation et sa couleur actuelle.
 *
 * @author Harbili Farouk
 */
public class TrafficLight {

    private LightColor color;
    private final LightColor firstcolor;
    private int cpt;// compteur de secondes depuis le dernier changement de couleur
    public TrafficLight(LightColor color) {
        this.color = color;
        this.firstcolor = color;
        this.cpt = 0;
    }

    /** Compte une seconde de plus et change de couleur : vert 30 s, orange 5 s, rouge 35 s. */
    public void updateColor() {
        cpt++;
        if (cpt ==30 && color==LightColor.GREEN) {
            color=LightColor.ORANGE;
        } else if (cpt ==35 && color==LightColor.ORANGE) {
            color=LightColor.RED;
            cpt = 0;
        } else if (cpt ==35 && color==LightColor.RED) {
            color=LightColor.GREEN;
            cpt = 0;
        }
        
     }

    /** Remet la couleur de depart. */
     public void reset() {
        color = firstcolor;
        cpt = 0;
    }

    /** La couleur actuelle. */
    public LightColor getColor() { return color; }
}
