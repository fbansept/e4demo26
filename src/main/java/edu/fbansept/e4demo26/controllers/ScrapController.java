package edu.fbansept.e4demo26.controllers;

import edu.fbansept.e4demo26.dao.HistoryLineDao;
import edu.fbansept.e4demo26.models.HistoryLine;
import edu.fbansept.e4demo26.services.api.GoogleApiResponse;
import edu.fbansept.e4demo26.services.api.GoogleSearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/scrap")
@RequiredArgsConstructor
@CrossOrigin
public class ScrapController {

    final protected HistoryLineDao historyLineDao;
    final protected GoogleSearchService googleSearchService;

    @PostMapping
    public List<GoogleApiResponse.Item> create(@RequestBody HistoryLine historyLine) {

        List<GoogleApiResponse.Item> list = googleSearchService.search(historyLine.getSearch());

        historyLine.setWebSiteCount((int)(Math.random() * 10000));

        historyLineDao.save(historyLine);

        return list;

    }

}
