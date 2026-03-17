package ua.com.kneu.lab2;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

public class Books {

    private Long id;
    private String title;

    private Set<Authors> authors = new HashSet<Authors>();

    public Set<Authors> getAuthors() {
        return authors;
    }

    private Genre genre;

    private Publishers publisher;

    public Publishers getPublisher() {
        return publisher;
    }

    public void setPublisher(Publishers publisher) {
        this.publisher = publisher;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public void setAuthors(Set<Authors> authors) {
        this.authors = authors;
    }

    private String description;
    private int pages;
    private Date datePublished;

    @Override
    public String toString() {
        return "Books{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", pages=" + pages +
                ", datePublished=" + datePublished +
                '}';
    }

    public Books() {
    }

    public Books(Long id, String title, String description, int pages, Date datePublished) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.pages = pages;
        this.datePublished = datePublished;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public Date getDatePublished() {
        return datePublished;
    }

    public void setDatePublished(Date datePublished) {
        this.datePublished = datePublished;
    }
}
