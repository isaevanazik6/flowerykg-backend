package kg.flowery.backend.entities;

import jakarta.persistence.*;
import kg.flowery.backend.enums.BouquetSize;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "bouquets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Bouquet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(name = "short_description", nullable = false, length = 255)
    private String shortDescription;

    @Column(nullable = false, length = 2000)
    private String description;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @Column(name = "old_price", precision = 12, scale = 2)
    private BigDecimal oldPrice;

    @Column(name = "category_id", nullable = false)
    private Long categoryId;

    @ElementCollection
    @CollectionTable(name = "bouquet_tags", joinColumns = @JoinColumn(name = "bouquet_id"))
    @Column(name = "tag_value", nullable = false)
    @OrderColumn(name = "sort_order")
    @Builder.Default
    private List<String> tags = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "bouquet_color_palette", joinColumns = @JoinColumn(name = "bouquet_id"))
    @Column(name = "color_value", nullable = false)
    @OrderColumn(name = "sort_order")
    @Builder.Default
    private List<String> colorPalette = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private BouquetSize size;

    @Column(name = "is_popular", nullable = false)
    private boolean isPopular;

    @Column(nullable = false, length = 500)
    private String image;

    @ElementCollection
    @CollectionTable(name = "bouquet_gallery", joinColumns = @JoinColumn(name = "bouquet_id"))
    @Column(name = "image_url", nullable = false)
    @OrderColumn(name = "sort_order")
    @Builder.Default
    private List<String> gallery = new ArrayList<>();

    @Builder.Default
    @Column(nullable = false)
    private boolean hidden = false;

}