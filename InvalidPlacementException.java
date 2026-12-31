/**
 * Camera refusee : sa route n'arrive pas a une intersection a feux.
 *
 * @author Afgoun Mohamed Ilian
 */
public class InvalidPlacementException extends TrafficException {

    public InvalidPlacementException(String message) {
        super(message);
    }
}
