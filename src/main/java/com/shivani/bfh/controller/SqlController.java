package com.shivani.bfh.controller;

import com.shivani.bfh.model.QueryRequest;
import com.shivani.bfh.model.QueryResponse;
import com.shivani.bfh.service.SqlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sql")
public class SqlController {

    @Autowired
    private SqlService sqlService;

    @PostMapping("/run")
    public QueryResponse runQuery(@RequestBody QueryRequest request) {
        return sqlService.executeQuery(request);
    }
}
