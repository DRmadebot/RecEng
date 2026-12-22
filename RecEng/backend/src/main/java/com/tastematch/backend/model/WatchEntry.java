package com.tastematch.backend.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "watch_entries")
public class WatchEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many entries can belong to one user
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    // Many entries can point to one movie
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "movie_id")
    private Movie movie;

    // Stored as text ("WATCHED"), not as a position number
    @Enumerated(EnumType.STRING)
    private WatchStatus status;

    private Integer rating;
    private String review;
    private LocalDate watchedOn;

    protected WatchEntry() {
    }

    public WatchEntry(User user, Movie movie, WatchStatus status) {
        this.user = user;
        this.movie = movie;
        this.status = status;
    }

    public Long getId() { return id; }
    public User getUser() { return user; }
    public Movie getMovie() { return movie; }
    public WatchStatus getStatus() { return status; }
    public Integer getRating() { return rating; }
    public String getReview() { return review; }
    public LocalDate getWatchedOn() { return watchedOn; }
}
