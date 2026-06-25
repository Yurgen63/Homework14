package org.skypro.skyshop.product;

import org.skypro.skyshop.Search.Searchable;

import java.util.Objects;

public class Article implements  Searchable {
    private final String titleArticle;
    private final String textArticle;

    public Article(String titleArticle, String textArticle) {
        validateTitleArticle(titleArticle);
        validateTextArticle(textArticle);
        this.titleArticle = titleArticle;
        this.textArticle = textArticle;
    }
    private void validateTitleArticle(String titleArticle) {
        if (titleArticle == null || titleArticle.isBlank()) {
            throw new IllegalArgumentException(
                    "Заголовок статьи не может быть пустой строкой "
            );
        }
    }

    private void validateTextArticle(String textArticle) {
        if (textArticle == null) {
            throw new IllegalArgumentException(
                    "Текст статьи не может быть пустой строкой"
            );
        }
        if (textArticle.isBlank()) {
            throw new IllegalArgumentException(
                    "Текст статьи не может быть пустой строкой "
            );
        }
    }

    @Override
    public String getName() {
        return titleArticle;
    }

    @Override
    public String getSearchTerm() {
        return toString();
    }

    @Override
    public String getContentType() {
        return "ARTICLE";
    }

    @Override
    public String toString() {
        return titleArticle + "\n" + textArticle;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Article article = (Article) obj;
        return Objects.equals(titleArticle, article.titleArticle);
    }

    @Override
    public int hashCode() {
        return Objects.hash(titleArticle);
    }
}
