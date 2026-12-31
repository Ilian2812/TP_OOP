/**
 * Vitesse habituelle refusee : negative, nulle, ou superieure a la vitesse maximale.
 *
 * @author Afgoun Mohamed Ilian
 */
public class InvalidSpeedException extends TrafficException {

    public InvalidSpeedException(String message) {
        super(message);
    }
}
