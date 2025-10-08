package edu.fbansept.e4demo26.dao;

import edu.fbansept.e4demo26.models.AppUser;
import edu.fbansept.e4demo26.models.HistoryLine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HistoryLineDao extends JpaRepository<HistoryLine, Integer> {
}
