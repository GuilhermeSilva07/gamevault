package br.com.gamevault.gamevault.model;

import br.com.gamevault.gamevault.model.enums.Genre;
import jakarta.persistence.*;

@Entity
@Table(name = "games")
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Genre genre;

    @Column(nullable = false)
    private String platform;

    @Column(name = "release_year", nullable = false)
    private Integer releaseYear;

    @ManyToOne
    @JoinColumn(name = "developer_ir", nullable = false)
    private Developer developer;

    public Game() {}

    public Game(String title, Genre genre, String platform, Integer releaseYear, Developer developer) {
        this.title = title;
        this.genre = genre;
        this.platform = platform;
        this.releaseYear = releaseYear;
        this.developer = developer;
    }

    public Long getId() {return id;}

    public String getTitle() {return title;}

    public void setTitle(String title) {this.title = title;}

    public Genre getGenre() {return genre;}

    public void setGenre(Genre genre) {this.genre = genre;}

    public String getPlatform() {return platform;}

    public void setPlatform(String platform) {this.platform = platform;}

    public Developer getDeveloper() {return developer;}

    public Integer getReleaseYear() {return releaseYear;}

    public void setReleaseYear(Integer releaseYear) {this.releaseYear = releaseYear;}

    public void setDeveloper(Developer developer) {this.developer = developer;}

    @Override
    public String toString() {
        return "Game{id=" + id + ", title='" + title + "', genre=" + genre +
                ", platform='" + platform + "', releaseYear=" + releaseYear + "}";
    }
}
