package test;

import entities.Machine;
import entities.Salle;
import services.MachineService;
import services.SalleService;
import util.HibernateUtil;

/**
 * Classe de test pour démontrer les fonctionnalités du projet Hibernate
 */
public class Test {
    
    public static void main(String[] args) {
        System.out.println("=== DÉBUT DES TESTS HIBERNATE ===\n");
        
        try {
            // Initialisation des services
            SalleService salleService = new SalleService();
            MachineService machineService = new MachineService();
            
            // Test 1: Création de salles
            System.out.println("1. Création de salles :");
            System.out.println("----------------------");
            Salle salle1 = new Salle("S001", "Laboratoire");
            Salle salle2 = new Salle("S002", "Atelier");
            Salle salle3 = new Salle("S003", "Bureau");
            
            salleService.create(salle1);
            salleService.create(salle2);
            salleService.create(salle3);
            System.out.println();
            
            // Test 2: Création de machines
            System.out.println("2. Création de machines :");
            System.out.println("-------------------------");
            Machine machine1 = new Machine("REF001", "Dell", 1500.0, salle1);
            Machine machine2 = new Machine("REF002", "HP", 1200.0, salle1);
            Machine machine3 = new Machine("REF003", "Lenovo", 1800.0, salle2);
            Machine machine4 = new Machine("REF004", "Dell", 900.0, salle3);
            
            machineService.create(machine1);
            machineService.create(machine2);
            machineService.create(machine3);
            machineService.create(machine4);
            System.out.println();
            
            // Test 3: Affichage de toutes les salles
            System.out.println("3. Toutes les salles :");
            System.out.println("---------------------");
            salleService.findAll().forEach(System.out::println);
            System.out.println();
            
            // Test 4: Affichage de toutes les machines
            System.out.println("4. Toutes les machines :");
            System.out.println("------------------------");
            machineService.findAll().forEach(System.out::println);
            System.out.println();
            
            // Test 5: Recherche par ID
            System.out.println("5. Recherche par ID :");
            System.out.println("--------------------");
            Salle salleTrouvee = salleService.findById(1L);
            Machine machineTrouvee = machineService.findById(1L);
            System.out.println();
            
            // Test 6: Recherche par code de salle
            System.out.println("6. Recherche par code de salle :");
            System.out.println("-------------------------------");
            Salle salleParCode = salleService.findByCode("S001");
            System.out.println();
            
            // Test 7: Recherche par référence de machine
            System.out.println("7. Recherche par référence de machine :");
            System.out.println("---------------------------------------");
            Machine machineParRef = machineService.findByReference("REF001");
            System.out.println();
            
            // Test 8: Recherche par marque
            System.out.println("8. Recherche par marque (Dell) :");
            System.out.println("-------------------------------");
            machineService.findByMarque("Dell").forEach(System.out::println);
            System.out.println();
            
            // Test 9: Recherche par type de salle
            System.out.println("9. Recherche par type de salle (Laboratoire) :");
            System.out.println("----------------------------------------------");
            salleService.findByType("Laboratoire").forEach(System.out::println);
            System.out.println();
            
            // Test 10: Recherche par salle
            System.out.println("10. Machines dans la salle S001 :");
            System.out.println("---------------------------------");
            machineService.findBySalle(1L).forEach(System.out::println);
            System.out.println();
            
            // Test 11: Recherche par fourchette de prix
            System.out.println("11. Machines entre 1000 et 2000 euros :");
            System.out.println("---------------------------------------");
            machineService.findByPrixRange(1000.0, 2000.0).forEach(System.out::println);
            System.out.println();
            
            // Test 12: Comptage
            System.out.println("12. Comptage des entités :");
            System.out.println("-------------------------");
            System.out.println("Nombre de salles : " + salleService.count());
            System.out.println("Nombre de machines : " + machineService.count());
            System.out.println();
            
            // Test 13: Mise à jour
            System.out.println("13. Mise à jour d'une machine :");
            System.out.println("-------------------------------");
            machine1.setPrix(1600.0);
            machineService.update(machine1);
            System.out.println();
            
            // Test 14: Suppression
            System.out.println("14. Suppression d'une machine :");
            System.out.println("-------------------------------");
            machineService.delete(machine4);
            System.out.println();
            
            // Test 15: Affichage final
            System.out.println("15. État final des entités :");
            System.out.println("----------------------------");
            System.out.println("Salles restantes :");
            salleService.findAll().forEach(System.out::println);
            System.out.println("\nMachines restantes :");
            machineService.findAll().forEach(System.out::println);
            
        } catch (Exception e) {
            System.err.println("Erreur lors des tests : " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Fermeture de Hibernate
            System.out.println("\n=== FERMETURE DE HIBERNATE ===");
            HibernateUtil.shutdown();
        }
        
        System.out.println("\n=== FIN DES TESTS ===");
    }
}
