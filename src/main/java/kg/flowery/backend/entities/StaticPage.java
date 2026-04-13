package kg.flowery.backend.entities;

import jakarta.persistence.*;
import kg.flowery.backend.enums.PageType;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "static_pages")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StaticPage {

    @Id
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true, length = 40)
    private PageType type;

    @OneToMany(mappedBy = "page", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("sortOrder ASC")
    @Builder.Default
    private List<StaticPageSection> sections = new ArrayList<>();
}
