/**
 * L'exception de base du simulateur : les trois autres en heritent.
 *
 * @author Afgoun Mohamed Ilian
 */
public class TrafficException extends Exception {

    public TrafficException(String message) {
        super(message);
    }
}
