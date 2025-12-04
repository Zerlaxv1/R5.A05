package Opinion;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OpinionRepo extends JpaRepository<OpinionData, Integer> {
    List<OpinionData> findByArticleId(Integer articleId);

    List<OpinionData> findByArticleIdAndType(Integer articleId, OpinionData.OpinionType type);

    Optional<OpinionData> findByUserIdAndArticleId(Integer userId, Integer articleId);

    long countByArticleIdAndType(Integer articleId, OpinionData.OpinionType type);
}

