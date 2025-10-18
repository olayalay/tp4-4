package entities;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "salles")
public class Salle {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_salle")
    private Long id;
    
    @Column(name = "code", unique = true, nullable = false)
    private String code;
    
    @Column(name = "type", nullable = false)
    private String type;
    
    // Relation One-to-Many avec Machine
    @OneToMany(mappedBy = "salle", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Machine> machines = new ArrayList<>();
    
    // Constructeurs
    public Salle() {
    }
    
    public Salle(String code, String type) {
        this.code = code;
        this.type = type;
    }
    
    // Méthodes utilitaires pour la relation
    public void addMachine(Machine machine) {
        machines.add(machine);
        machine.setSalle(this);
    }
    
    public void removeMachine(Machine machine) {
        machines.remove(machine);
        machine.setSalle(null);
    }
    
    // Getters et Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getCode() {
        return code;
    }
    
    public void setCode(String code) {
        this.code = code;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public List<Machine> getMachines() {
        return machines;
    }
    
    public void setMachines(List<Machine> machines) {
        this.machines = machines;
    }
    
    @Override
    public String toString() {
        return "Salle{" +
                "id=" + id +
                ", code='" + code + '\'' +
                ", type='" + type + '\'' +
                ", nombreMachines=" + machines.size() +
                '}';
    }
}
