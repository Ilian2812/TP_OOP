/**
 * Tout ce qui peut signaler une infraction : agent de controle, radar, camera.
 *
 * @author Afgoun Mohamed Ilian
 */
public interface EnforcementUnit {

    /** Ajoute au registre les infractions constatees pendant la seconde time. */
    void detect(int time, OffenceRegister register);
}
