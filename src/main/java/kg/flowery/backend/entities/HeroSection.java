package kg.flowery.backend.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "hero_sections")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HeroSection {

    @Id
    private Long id;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(nullable = false, length = 500)
    private String subtitle;

    @Column(name = "button_text", nullable = false, length = 120)
    private String buttonText;

    @Column(name = "route_to", nullable = false, length = 120)
    private String routeTo;

    @ElementCollection
    @CollectionTable(name = "hero_images", joinColumns = @JoinColumn(name = "hero_section_id"))
    @Column(name = "image_url", nullable = false)
    @OrderColumn(name = "sort_order")
    @Builder.Default
    private List<String> images = new ArrayList<>();
}
