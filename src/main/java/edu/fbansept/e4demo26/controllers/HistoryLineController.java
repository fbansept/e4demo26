package edu.fbansept.e4demo26.controllers;

import com.fasterxml.jackson.annotation.JsonView;
import edu.fbansept.e4demo26.dao.AppUserDao;
import edu.fbansept.e4demo26.dao.HistoryLineDao;
import edu.fbansept.e4demo26.models.AppUser;
import edu.fbansept.e4demo26.models.HistoryLine;
import edu.fbansept.e4demo26.views.AppUserView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/history")
public class HistoryLineController {

    @Autowired
    protected HistoryLineDao historyLineDao;

    @GetMapping("/{id}")
    public HistoryLine get(@PathVariable int id) {

        Optional<HistoryLine> optionalHistoryLine = historyLineDao.findById(id);

        return optionalHistoryLine.orElse(null);

    }

}
