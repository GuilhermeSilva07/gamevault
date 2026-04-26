package br.com.gamevault.gamevault.model;

import br.com.gamevault.gamevault.model.enums.DeveloperSize;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "developers")
public class Developer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = false)
    private String name;

    @Column(nullable = false)
    private String country;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DeveloperSize size;

    @OneToMany(mappedBy = "developer", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Game> games = new ArrayList<>();

    private Developer(){}

    public Developer(String name, String country, DeveloperSize size){
        this.name = name;
        this.country = country;
        this.size = size;
    }

    public Long getId() {return id;}

    public String getName() {return name;}

    public void setName(String name) {this.name = name;}

    public String getCountry() {return country;}

    public void setCountry(String country) {this.country = country;}

    public DeveloperSize getSize() {return size;}

    public void setSize(DeveloperSize size) {this.size = size;}

    public List<Game> getGames() {return games;}

    public void setGames(List<Game> games) {this.games = games;}

    @Override
    public String toString(){
        return "Developer{id=" + id + ", name='" + name + "', country='" + country + "', size=" + size + "}";
    }
}
