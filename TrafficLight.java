/**
 * Un feu de circulation et sa couleur actuelle.
 *
 * @author Harbili Farouk
 */
public class TrafficLight {

    private LightColor color;

    public TrafficLight(LightColor color) {
        this.color = color;
    }

    /**
     * BINOME : compte une seconde de plus et change de couleur si besoin : vert 30 s, orange 5 s, rouge 35 s.
     * Les deux feux alternent : au depart, le premier est vert et le second est rouge.
     */
    public void updateColor() { }

    /** BINOME : la couleur actuelle. Utilisee par ma camera. */
    public LightColor getColor() { return color; }
}
