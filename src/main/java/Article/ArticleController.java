package Article;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/articles")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    // Récupérer tous les articles
    @GetMapping
    public Iterable<ArticleData> getArticles() {
        return articleService.getAllArticles();
    }

    // Récupérer un article par ID
    @GetMapping("/{id}")
    public ArticleData getArticleById(@PathVariable Integer id) {
        return articleService.getArticleById(id).orElse(null);
    }

    // Créer un nouvel article
    @PostMapping
    public ArticleData createArticle(@RequestBody ArticleData article) {
        return articleService.createArticle(article);
    }

    // Modifier un article
    @PutMapping("/{id}")
    public ArticleData updateArticle(@PathVariable Integer id, @RequestBody ArticleData articleDetails) {
        return articleService.updateArticle(id, articleDetails);
    }

    // Supprimer un article
    @DeleteMapping("/{id}")
    public String deleteArticle(@PathVariable Integer id) {
        articleService.deleteArticle(id);
        return "Article supprimé avec succès";
    }
}
