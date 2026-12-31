/**
 * Itineraire refuse : il est vide, ou deux routes ne se suivent pas.
 *
 * @author Afgoun Mohamed Ilian
 */
public class InvalidItineraryException extends TrafficException {

    public InvalidItineraryException(String message) {
        super(message);
    }
}
