package edu.fbansept.e4demo26.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class WebSite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Integer id;

    protected String url;

    protected String title;

    protected String description;

    protected String logoUrl;

    @ManyToOne
    protected HistoryLine historyLine;

}
