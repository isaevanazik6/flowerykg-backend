package kg.flowery.backend.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "home_pages")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HomePage {

    @Id
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hero_section_id", nullable = false)
    private HeroSection hero;

    @OneToMany(mappedBy = "homePage", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("sortOrder ASC")
    @Builder.Default
    private List<WhyUsItem> whyUs = new ArrayList<>();
}
