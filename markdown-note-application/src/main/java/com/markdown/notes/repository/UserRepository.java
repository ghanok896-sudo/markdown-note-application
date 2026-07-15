package com.markdown.notes.repository;


import com.markdown.notes.entity.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {

    private final JdbcTemplate jdbcTemplate;

    public UserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<User> rowMapper = (rs, rowNum) -> {

        User user = new User();

        user.setId(rs.getLong("id"));
        user.setUsername(rs.getString("username"));
        user.setEmail(rs.getString("email"));
        user.setPassword(rs.getString("password"));

        if (rs.getTimestamp("created_at") != null) {
            user.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        }

        return user;
    };

    public int save(User user) {

        String sql = """
                INSERT INTO users(username,email,password)
                VALUES(?,?,?)
                """;

        return jdbcTemplate.update(
                sql,
                user.getUsername(),
                user.getEmail(),
                user.getPassword()
        );
    }

    public User findById(Long id) {

        String sql = """
                SELECT * FROM users
                WHERE id=?
                """;

        List<User> users = jdbcTemplate.query(sql, rowMapper, id);

        return users.isEmpty() ? null : users.get(0);
    }

    public User findByEmail(String email) {

        String sql = """
                SELECT * FROM users
                WHERE email=?
                """;

        List<User> users = jdbcTemplate.query(sql, rowMapper, email);

        return users.isEmpty() ? null : users.get(0);
    }

    public List<User> findAll() {

        String sql = """
                SELECT * FROM users
                ORDER BY id
                """;

        return jdbcTemplate.query(sql, rowMapper);
    }

    public int delete(Long id) {

        String sql = """
                DELETE FROM users
                WHERE id=?
                """;

        return jdbcTemplate.update(sql, id);
    }

}