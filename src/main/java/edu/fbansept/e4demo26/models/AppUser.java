package edu.fbansept.e4demo26.models;

import com.fasterxml.jackson.annotation.JsonView;
import edu.fbansept.e4demo26.views.AppUserView;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonView(AppUserView.class)
    protected Integer id;

    @JsonView(AppUserView.class)
    protected String email;

    protected String password;

    public void setEmail(String email) {
        this.email = email.toLowerCase();
    }
}
