package edu.fbansept.e4demo26.models;

import com.fasterxml.jackson.annotation.JsonView;
import edu.fbansept.e4demo26.views.AppUserView;
import edu.fbansept.e4demo26.views.HistoryLineView;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class HistoryLine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonView(HistoryLineView.class)
    protected Integer id;

    @JsonView(HistoryLineView.class)
    protected String search;

    @JsonView(HistoryLineView.class)
    protected Instant date = Instant.now();

    @OneToMany(mappedBy = "historyLine")
    @JsonView(HistoryLineView.class)
    protected List<WebSite> webSites = new ArrayList<>();

}
