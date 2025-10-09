package edu.fbansept.e4demo26.models;

import com.fasterxml.jackson.annotation.JsonView;
import edu.fbansept.e4demo26.views.HistoryLineView;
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
    @JsonView(HistoryLineView.class)
    protected Integer id;

    @JsonView(HistoryLineView.class)
    protected String url;

    @JsonView(HistoryLineView.class)
    protected String title;

    @JsonView(HistoryLineView.class)
    protected String description;

    @JsonView(HistoryLineView.class)
    protected String logoUrl;

    @ManyToOne
    protected HistoryLine historyLine;

}
