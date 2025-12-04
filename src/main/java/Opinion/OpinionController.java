package Opinion;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/opinions")
public class OpinionController {

    @Autowired
    private OpinionService opinionService;

    // Récupérer toutes les opinions d'un article
    @GetMapping("/article/{articleId}")
    public List<OpinionData> getOpinionsByArticle(@PathVariable Integer articleId) {
        return opinionService.getOpinionsByArticleId(articleId);
    }

    // Récupérer les statistiques d'un article
    @GetMapping("/article/{articleId}/stats")
    public Map<String, Object> getArticleStats(@PathVariable Integer articleId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("likes", opinionService.countLikes(articleId));
        stats.put("dislikes", opinionService.countDislikes(articleId));
        stats.put("likedBy", opinionService.getLikesByArticleId(articleId));
        stats.put("dislikedBy", opinionService.getDislikesByArticleId(articleId));
        return stats;
    }

    // Liker un article
    @PostMapping("/article/{articleId}/like")
    public OpinionData likeArticle(@PathVariable Integer articleId, @RequestParam Integer userId) {
        return opinionService.addOrUpdateOpinion(userId, articleId, OpinionData.OpinionType.LIKE);
    }

    // Disliker un article
    @PostMapping("/article/{articleId}/dislike")
    public OpinionData dislikeArticle(@PathVariable Integer articleId, @RequestParam Integer userId) {
        return opinionService.addOrUpdateOpinion(userId, articleId, OpinionData.OpinionType.DISLIKE);
    }

    // Supprimer une opinion
    @DeleteMapping("/article/{articleId}/user/{userId}")
    public String removeOpinion(@PathVariable Integer articleId, @PathVariable Integer userId) {
        opinionService.deleteOpinion(userId, articleId);
        return "Opinion supprimée avec succès";
    }
}
