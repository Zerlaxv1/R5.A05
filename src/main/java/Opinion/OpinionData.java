package Opinion;

import jakarta.persistence.*;

@Entity
@Table(name = "opinion",
        uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "article_id"}))
public class OpinionData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "user_id", nullable = false)
    private Integer userId;
    @Column(name = "article_id", nullable = false)
    private Integer articleId;
    
    @Convert(converter = OpinionTypeConverter.class)
    @Column(nullable = false)
    private OpinionType type;
    
    @Column(name = "dateOpinion", nullable = false)
    private java.time.LocalDateTime dateOpinion;

    // Constructeurs
    public OpinionData() {
    }

    public OpinionData(Integer userId, Integer articleId, OpinionType type) {
        this.userId = userId;
        this.articleId = articleId;
        this.type = type;
        this.dateOpinion = java.time.LocalDateTime.now();
    }

    public OpinionData(Integer userId, Integer articleId, OpinionType type, java.time.LocalDateTime dateOpinion) {
        this.userId = userId;
        this.articleId = articleId;
        this.type = type;
        this.dateOpinion = dateOpinion;
    }

    // Getters et Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getArticleId() {
        return articleId;
    }

    public void setArticleId(Integer articleId) {
        this.articleId = articleId;
    }

    public OpinionType getType() {
        return type;
    }

    public void setType(OpinionType type) {
        this.type = type;
    }

    public java.time.LocalDateTime getDateOpinion() {
        return dateOpinion;
    }

    public void setDateOpinion(java.time.LocalDateTime dateOpinion) {
        this.dateOpinion = dateOpinion;
    }

    public enum OpinionType {
        LIKE,
        DISLIKE
    }

    @Converter
    public static class OpinionTypeConverter implements AttributeConverter<OpinionType, String> {
        @Override
        public String convertToDatabaseColumn(OpinionType attribute) {
            return attribute == null ? null : attribute.name().toLowerCase();
        }

        @Override
        public OpinionType convertToEntityAttribute(String dbData) {
            return dbData == null ? null : OpinionType.valueOf(dbData.toUpperCase());
        }
    }
}
