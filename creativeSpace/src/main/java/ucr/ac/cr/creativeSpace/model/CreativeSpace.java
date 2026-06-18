package ucr.ac.cr.creativeSpace.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name="tb_spaces")
public class CreativeSpace {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id", unique=true, nullable=false)
    private Integer id;

    @Column(name="name", nullable=false, length=100)
    private String name;

    @Column(name="ub", nullable=false, length=150)
    private String ub;

    @Column(name="type", nullable=false, length=50)
    private String type;

    @Column(name="price", nullable=false)
    private Double price;

    @OneToMany(mappedBy="space")
    @JsonIgnore
    private List<Reservation> reservations;

    public CreativeSpace() {}

    public CreativeSpace(Integer id, String name, String ub, String type, Double price) {
        this.id = id;
        this.name = name;
        this.ub = ub;
        this.type = type;
        this.price = price;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getUb() { return ub; }
    public void setUb(String ub) { this.ub = ub; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public List<Reservation> getReservations() { return reservations; }
    public void setReservations(List<Reservation> reservations) { this.reservations = reservations; }
}
