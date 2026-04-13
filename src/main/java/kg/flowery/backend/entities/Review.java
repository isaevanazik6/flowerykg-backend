package kg.flowery.backend.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "reviews")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Review {

    @Id
    private Long id;

    @Column(name = "author_name", nullable = false, length = 120)
    private String authorName;

    @Column(nullable = false, length = 2000)
    private String text;

    @Column(length = 500)
    private String avatar;

    @Column(length = 120)
    private String source;

    @Column(name = "source_link", length = 500)
    private String sourceLink;
}
