package com.klef.fsad.exam;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "movies")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "movie_id")
    private int id;

    @Column(name = "movie_name", nullable = false, length = 100)
    private String name;

    @Column(name = "release_date", nullable = false)
    private LocalDate date;

    @Column(name = "status", nullable = false, length = 30)
    private String status;

    @Column(name = "genre", length = 50)
    private String genre;

    @Column(name = "director", length = 100)
    private String director;

    @Column(name = "duration_minutes")
    private int durationMinutes;

    @Column(name = "rating")
    private double rating;

    public Movie() {
    }

    public Movie(String name, LocalDate date, String status, String genre, String director,
                 int durationMinutes, double rating) {
        this.name = name;
        this.date = date;
        this.status = status;
        this.genre = genre;
        this.director = director;
        this.durationMinutes = durationMinutes;
        this.rating = rating;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", date=" + date +
                ", status='" + status + '\'' +
                ", genre='" + genre + '\'' +
                ", director='" + director + '\'' +
                ", durationMinutes=" + durationMinutes +
                ", rating=" + rating +
                '}';
    }
}
