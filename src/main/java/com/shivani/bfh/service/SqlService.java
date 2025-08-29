package com.shivani.bfh.service;

import com.shivani.bfh.model.QueryRequest;
import com.shivani.bfh.model.QueryResponse;
import org.springframework.stereotype.Service;

import java.sql.*;

@Service
public class SqlService {

    private static final String JDBC_URL = "jdbc:h2:mem:bfhdb"; // in-memory for testing
    private static final String USER = "sa";
    private static final String PASS = "";

    public QueryResponse executeQuery(QueryRequest request) {
        StringBuilder output = new StringBuilder();
        try (Connection conn = DriverManager.getConnection(JDBC_URL, USER, PASS);
             Statement stmt = conn.createStatement()) {

            boolean hasResultSet = stmt.execute(request.getSql());
            if (hasResultSet) {
                ResultSet rs = stmt.getResultSet();
                ResultSetMetaData md = rs.getMetaData();
                int cols = md.getColumnCount();

                while (rs.next()) {
                    for (int i = 1; i <= cols; i++) {
                        output.append(md.getColumnName(i)).append("=").append(rs.getString(i)).append(" ");
                    }
                    output.append("\n");
                }
            } else {
                output.append("Update Count: ").append(stmt.getUpdateCount());
            }
        } catch (SQLException e) {
            return new QueryResponse("Error: " + e.getMessage());
        }
        return new QueryResponse(output.toString());
    }
}
