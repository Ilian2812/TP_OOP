/**
 * Programme principal : cree le quartier, le scenario et le placement, puis affiche le rapport.
 *
 * @author Afgoun Mohamed Ilian et Harbili Farouk
 */
public class Main {

    public static void main(String[] args) {
        // 1. Le quartier : les 6 intersections, puis les 7 routes dans l'ordre R1, R2, R3, R4, R5, R7, R6.
        //    Ensuite la route principale de P (R3) et de X (R6), les feux de R1 et R2, et R4 fermee aux poids lourds.
        // 2. Le scenario : V1 a V5, dans l'ordre. addVehicle et addCamera peuvent lancer une exception : try / catch.
        // 3. Le placement A : le radar sur R1, l'agent Benali sur R4, la camera au bout de R2.
        //    Relier les feux aux routes avant de creer la camera : son constructor cherche le feu tout de suite.
        // 4. La simulation : run(), puis afficher report().
        // 5. Comparer avec la sortie imposee. Taux attendu : 4/10 = 0.40
    }
}
