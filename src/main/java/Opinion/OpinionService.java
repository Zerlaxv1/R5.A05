package Opinion;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OpinionService {

    @Autowired
    private OpinionRepo opinionRepo;

    // Récupérer toutes les opinions d'un article
    public List<OpinionData> getOpinionsByArticleId(Integer articleId) {
        return opinionRepo.findByArticleId(articleId);
    }

    // Récupérer les likes d'un article
    public List<OpinionData> getLikesByArticleId(Integer articleId) {
        return opinionRepo.findByArticleIdAndType(articleId, OpinionData.OpinionType.LIKE);
    }

    // Récupérer les dislikes d'un article
    public List<OpinionData> getDislikesByArticleId(Integer articleId) {
        return opinionRepo.findByArticleIdAndType(articleId, OpinionData.OpinionType.DISLIKE);
    }

    // Compter les likes
    public long countLikes(Integer articleId) {
        return opinionRepo.countByArticleIdAndType(articleId, OpinionData.OpinionType.LIKE);
    }

    // Compter les dislikes
    public long countDislikes(Integer articleId) {
        return opinionRepo.countByArticleIdAndType(articleId, OpinionData.OpinionType.DISLIKE);
    }

    // Ajouter ou modifier une opinion
    public OpinionData addOrUpdateOpinion(Integer userId, Integer articleId, OpinionData.OpinionType type) {
        Optional<OpinionData> existingOpinion = opinionRepo.findByUserIdAndArticleId(userId, articleId);

        if (existingOpinion.isPresent()) {
            // Modifier l'opinion existante
            OpinionData opinion = existingOpinion.get();
            opinion.setType(type);
            opinion.setDateOpinion(java.time.LocalDateTime.now());
            return opinionRepo.save(opinion);
        } else {
            // Créer une nouvelle opinion
            OpinionData newOpinion = new OpinionData(userId, articleId, type);
            return opinionRepo.save(newOpinion);
        }
    }

    // Supprimer une opinion
    public void deleteOpinion(Integer userId, Integer articleId) {
        Optional<OpinionData> opinion = opinionRepo.findByUserIdAndArticleId(userId, articleId);
        opinion.ifPresent(opinionData -> opinionRepo.delete(opinionData));
    }
}

