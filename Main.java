import java.util.*;

/**
 * Programme principal : cree le quartier, le scenario et le placement, puis affiche le rapport.
 *
 * @author Afgoun Mohamed Ilian et Harbili Farouk
 */
public class Main {

    public static void main(String[] args) {
        // 1. Le quartier : les intersections
        District district = new District();
        PriorityIntersection e1 = new PriorityIntersection("E1", "Entree 1");
        PriorityIntersection e2 = new PriorityIntersection("E2", "Entree 2");
        TrafficLightIntersection l = new TrafficLightIntersection("L", "Intersection a feux");
        PriorityIntersection p = new PriorityIntersection("P", "Intersection a priorite");
        OfficerIntersection o = new OfficerIntersection("O", "Intersection avec agent", new TrafficOfficer(1001, "Saidi"));
        PriorityIntersection x = new PriorityIntersection("X", "Sortie");
        district.addIntersection(e1);
        district.addIntersection(e2);
        district.addIntersection(l);
        district.addIntersection(p);
        district.addIntersection(o);
        district.addIntersection(x);

        // Les routes, dans l'ordre impose : R7 avant R6
        UrbanStreet r1 = new UrbanStreet("R1", "Rue 1", e1, l, 300, 50, true);
        UrbanStreet r2 = new UrbanStreet("R2", "Rue 2", e2, l, 300, 50, true);
        MotorwaySection r3 = new MotorwaySection("R3", "Autoroute 3", l, p, 600, 90, 60);
        UrbanStreet r4 = new UrbanStreet("R4", "Rue 4", l, p, 210, 50, true);
        UrbanStreet r5 = new UrbanStreet("R5", "Rue 5", p, o, 300, 50, true);
        UrbanStreet r7 = new UrbanStreet("R7", "Rue 7", e2, o, 150, 50, true);
        UrbanStreet r6 = new UrbanStreet("R6", "Rue 6", o, x, 200, 50, true);
        district.addRoad(r1);
        district.addRoad(r2);
        district.addRoad(r3);
        district.addRoad(r4);
        district.addRoad(r5);
        district.addRoad(r7);
        district.addRoad(r6);

        // Les regles : routes principales, feux, rue fermee
        p.setPriorityRoad(r3);
        x.setPriorityRoad(r6);
        l.addRoad(r1, 1);
        l.addRoad(r2, 2);
        district.closeToHeavy(r4);

        try {
            // 2. Le scenario : V1 a V5, dans l'ordre de depart
            Scenario scenario = new Scenario();
            scenario.addVehicle(new PrivateVehicle("V1", 150, 72, false, Arrays.asList(r1, r3, r5, r6)));
            scenario.addVehicle(new HeavyVehicle("V2", 90, 54, true, Arrays.asList(r2, r4, r5, r6)));
            scenario.addVehicle(new EmergencyVehicle("V3", 160, 90, false, Arrays.asList(r1, r3, r5, r6)));
            scenario.addVehicle(new PrivateVehicle("V4", 120, 36, false, Arrays.asList(r7, r6)));
            scenario.addVehicle(new PrivateVehicle("V5", 45, 45, false, Arrays.asList(r1, r3, r5, r6)));

            // 3. Le placement A
            Placement placement = new Placement();
            placement.addRadar(new Radar(r1, 155, 5));
            placement.addOfficer(new EnforcementOfficer(2001, "Benali", r4, 100));
            placement.addCamera(new RedLightCamera(r2));

            // 4. La simulation, avec l'etat du quartier a la seconde 10
            district.display();
            Simulation simulation = new Simulation(district, scenario, placement);
            simulation.setDisplayTime(10);
            simulation.run();
            System.out.print(simulation.report());

            // 5. Le registre, par vehicule et par controle
            OffenceRegister register = simulation.getRegister();
            System.out.println("=== REPORTED OFFENCES PER VEHICLE ===");
            for (Vehicle v : scenario.getVehicles()) {
                System.out.println(v + ": " + register.byVehicle(v).size());
            }
            System.out.println("=== REPORTED OFFENCES PER ENFORCEMENT UNIT ===");
            for (EnforcementUnit u : placement.getUnits()) {
                System.out.println(u + ": " + register.countBy(u));
            }
            System.out.println("Total: " + register.size());
        } catch (TrafficException e) {
            System.out.println("Refuse : " + e.getMessage());
        }
    }
}
