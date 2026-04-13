package kg.flowery.backend.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "static_page_sections")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StaticPageSection {

    @Id
    private Long id;

    @Column(length = 255)
    private String title;

    @Column(length = 3000)
    private String text;

    @Column(length = 500)
    private String image;

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "page_id", nullable = false)
    private StaticPage page;
}
