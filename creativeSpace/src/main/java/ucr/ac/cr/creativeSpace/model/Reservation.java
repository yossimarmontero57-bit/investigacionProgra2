package ucr.ac.cr.creativeSpace.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name="tb_reservation")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id", unique=true, nullable=false)
    private Integer id;

    @ManyToOne
    @JoinColumn(name="space_id", nullable=false,
            foreignKey=@ForeignKey(name="fk_reservation_space"))
    private CreativeSpace space;

    @ManyToOne
    @JoinColumn(name="user_id", nullable=false,
            foreignKey=@ForeignKey(name="fk_reservation_user"))
    private User user;

    @Column(name="date", nullable=false)
    private LocalDate date;

    @Column(name="status", nullable=false, length=20)
    private String status;

    public Reservation() {}

    public Reservation(Integer id, CreativeSpace space, User user, LocalDate date, String status) {
        this.id = id;
        this.space = space;
        this.user = user;
        this.date = date;
        this.status = status;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public CreativeSpace getSpace() { return space; }
    public void setSpace(CreativeSpace space) { this.space = space; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
