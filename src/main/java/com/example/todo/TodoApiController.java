package com.example.todo;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TodoApiController {

    private final JdbcTemplate jdbc;

    public TodoApiController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    /* =========================
       GET ALL TODOS (JSON)
       ========================= */
    @GetMapping
    public List<Todo> getAllTodos() {

        String sql = "SELECT id, title, description FROM datasource ORDER BY id";

        return jdbc.query(
                sql,
                (rs, rowNum) -> new Todo(
                        rs.getLong("id"),
                        rs.getString("title"),
                        rs.getString("description")
                )
        );
    }
}
