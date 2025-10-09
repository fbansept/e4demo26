package edu.fbansept.e4demo26.controllers;

import edu.fbansept.e4demo26.dao.HistoryLineDao;
import edu.fbansept.e4demo26.dao.WebSiteDao;
import edu.fbansept.e4demo26.models.HistoryLine;
import edu.fbansept.e4demo26.models.WebSite;
import edu.fbansept.e4demo26.services.api.GoogleApiResponse;
import edu.fbansept.e4demo26.services.api.GoogleSearchService;
import edu.fbansept.e4demo26.services.api.ServerApiException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/scrap")
@RequiredArgsConstructor
@CrossOrigin
public class ScrapController {

    final protected HistoryLineDao historyLineDao;
    final protected WebSiteDao webSiteDao;
    final protected GoogleSearchService googleSearchService;

    @PostMapping
    public ResponseEntity<List<WebSite>> create(@RequestBody HistoryLine historyLine) {

        List<GoogleApiResponse.Item> list = googleSearchService.search(historyLine.getSearch());

        historyLineDao.save(historyLine);

        List<WebSite> webSiteList = list
                .stream()
                .map(i -> new WebSite(
                        null,
                        i.getLink(),
                        i.getTitle(),
                        i.getSnippet(),
                        i.getPagemap() == null || i.getPagemap().getCse_image() == null || i.getPagemap().getCse_image().length == 0
                                ? null
                                : i.getPagemap().getCse_image()[0].getSrc(),
                        historyLine))
                .toList();

        webSiteDao.saveAll(webSiteList);

        return new ResponseEntity<>(webSiteList, HttpStatus.CREATED);

    }

}
