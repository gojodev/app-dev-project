package anthony.ai_goyslop.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "moons")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Moon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long moonId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Double diameterKm;

    @Column(nullable = false)
    private Double orbitalPeriodDays;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "planet_id", nullable = false)
    private Planet planet;
}
