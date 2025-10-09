package edu.fbansept.e4demo26.dao;

import edu.fbansept.e4demo26.models.HistoryLine;
import edu.fbansept.e4demo26.models.WebSite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WebSiteDao extends JpaRepository<WebSite, Integer> {
}
