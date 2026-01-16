package com.example.todo;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class TodoController {

    private final JdbcTemplate jdbc;

    public TodoController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    /* =========================
       READ TODOS
       ========================= */
    @GetMapping("/")
    public String home(Model model) {

        String sql = "SELECT id, title, description FROM datasource ORDER BY id";

        List<Todo> todos = jdbc.query(
                sql,
                (rs, rowNum) -> new Todo(
                        rs.getLong("id"),
                        rs.getString("title"),
                        rs.getString("description")
                )
        );

        model.addAttribute("todos", todos);
        return "index";
    }

    /* =========================
       CREATE TODO
       ========================= */
    @PostMapping("/data")
    public String addTodo(
            @RequestParam("titlevalue") String title,
            @RequestParam("desvalue") String description) {

        String sql = "INSERT INTO datasource(title, description) VALUES (?, ?)";

        jdbc.update(sql, title, description);
        return "redirect:/";
    }

    /* =========================
       DELETE TODO
       ========================= */
    @PostMapping("/delete")
    public String deleteTodo(@RequestParam("id") Long id) {

        jdbc.update("DELETE FROM datasource WHERE id = ?", id);
        return "redirect:/";
    }

    /* =========================
       EDIT PAGE
       ========================= */
    @GetMapping("/edit/{id}")
    public String editTodo(@PathVariable Long id, Model model) {

        String sql = "SELECT id, title, description FROM datasource WHERE id = ?";

        Todo todo = jdbc.queryForObject(
                sql,
                (rs, rowNum) -> new Todo(
                        rs.getLong("id"),
                        rs.getString("title"),
                        rs.getString("description")
                ),
                id
        );

        model.addAttribute("todo", todo);
        return "edit";
    }

    /* =========================
       UPDATE TODO
       ========================= */
    @PostMapping("/update")
    public String updateTodo(
            @RequestParam Long id,
            @RequestParam String title,
            @RequestParam String description) {

        jdbc.update(
                "UPDATE datasource SET title = ?, description = ? WHERE id = ?",
                title, description, id
        );

        return "redirect:/";
    }
}
