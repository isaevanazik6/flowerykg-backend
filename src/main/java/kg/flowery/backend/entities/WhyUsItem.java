package kg.flowery.backend.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "why_us_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WhyUsItem {

    @Id
    private Long id;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(nullable = false, length = 1000)
    private String text;

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "home_page_id", nullable = false)
    private HomePage homePage;
}
