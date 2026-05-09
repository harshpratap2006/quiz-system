package service;

import dao.ResultDAO;
import model.Result;
import java.util.*;

public class ResultService {

    private ResultDAO dao = new ResultDAO();

    public void save(Result r) {
        dao.saveResult(r);
    }

    public List<Result> getResults(int userId) {
        return dao.getUserResults(userId);
    }
}