/**
 * Une intersection reglee par des feux.
 *
 * BINOME : redefinis aussi updateLights(), qui fait avancer les deux feux avec updateColor(), et reset().
 * Dans reset(), remets la couleur de depart sur les memes objets TrafficLight, sans new :
 * ma camera garde une reference vers son feu, elle regarderait l'ancien.
 *
 * @author Harbili Farouk
 */
public class TrafficLightIntersection extends Intersection {

    public TrafficLightIntersection(String code, String name) {
        super(code, name);
    }

    /** BINOME : le feu qui commande la route r. Utilisee par le constructor de ma camera. */
    public TrafficLight getLight(Road r) { return null; }

    /**
     * BINOME : vrai si le feu de from est vert, ou si le premier de la file est une urgence (isEmergency())
     * ou grille les feux (runsRedLights()).
     */
    @Override
    public boolean canCross(Road from) { return false; }
}
