package edu.fbansept.e4demo26.controllers;

import com.fasterxml.jackson.annotation.JsonView;
import edu.fbansept.e4demo26.dao.AppUserDao;
import edu.fbansept.e4demo26.dao.HistoryLineDao;
import edu.fbansept.e4demo26.models.AppUser;
import edu.fbansept.e4demo26.models.HistoryLine;
import edu.fbansept.e4demo26.views.AppUserView;
import edu.fbansept.e4demo26.views.HistoryLineView;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/history")
@RequiredArgsConstructor
@CrossOrigin
public class HistoryLineController {

    final protected HistoryLineDao historyLineDao;

    @GetMapping("/list")
    @JsonView(HistoryLineView.class)
    public List<HistoryLine> list() {
        return historyLineDao.findAll();
    }

    @GetMapping("/{id}")
    @JsonView(HistoryLineView.class)
    public HistoryLine get(@PathVariable int id) {

        Optional<HistoryLine> optionalHistoryLine = historyLineDao.findById(id);

        return optionalHistoryLine.orElse(null);

    }

}
