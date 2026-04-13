package kg.flowery.backend.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "stores")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Store {

    @Id
    private Long id;

    @Column(nullable = false, length = 120)
    private String city;

    @Column(nullable = false, length = 255)
    private String address;

    @Column(name = "work_time", nullable = false, length = 100)
    private String workTime;

    @Column(name = "map_link", length = 500)
    private String mapLink;

    @Column(nullable = false, length = 50)
    private String phone;

    @Column(length = 50)
    private String whatsapp;

    @Column(length = 120)
    private String instagram;
}
