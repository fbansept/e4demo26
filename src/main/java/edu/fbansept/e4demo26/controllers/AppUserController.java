package edu.fbansept.e4demo26.controllers;

import com.fasterxml.jackson.annotation.JsonView;
import edu.fbansept.e4demo26.dao.AppUserDao;
import edu.fbansept.e4demo26.models.AppUser;
import edu.fbansept.e4demo26.views.AppUserView;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/user")
@RequiredArgsConstructor
@CrossOrigin
public class AppUserController {

    final protected AppUserDao appUserDao;

    @GetMapping("/list")
    @JsonView(AppUserView.class)
    public List<AppUser> list() {

        return appUserDao.findAll();

    }

}
