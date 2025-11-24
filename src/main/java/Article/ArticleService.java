package Article;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArticleService {

    @Autowired
    private ArticleRepo articleRepo;

    public List<ArticleData> getAllArticles() {
        return articleRepo.findAll();
    }

    public Optional<ArticleData> getArticleById(Integer id) {
        return articleRepo.findById(id);
    }

    public ArticleData createArticle(ArticleData article) {
        return articleRepo.save(article);
    }

    public ArticleData updateArticle(Integer id, ArticleData articleDetails) {
        Optional<ArticleData> optionalArticle = articleRepo.findById(id);
        if (optionalArticle.isPresent()) {
            ArticleData article = optionalArticle.get();
            article.setContenu(articleDetails.getContenu());
            article.setAuteur(articleDetails.getAuteur());
            return articleRepo.save(article);
        }
        return null;
    }

    public void deleteArticle(Integer id) {
        articleRepo.deleteById(id);
    }
}

