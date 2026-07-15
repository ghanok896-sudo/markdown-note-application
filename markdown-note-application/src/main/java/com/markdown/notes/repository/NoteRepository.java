package com.markdown.notes.repository;

import com.markdown.notes.entity.Note;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class NoteRepository {

    private final JdbcTemplate jdbcTemplate;

    public NoteRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Note> rowMapper = (rs, rowNum) -> {

        Note note = new Note();

        note.setId(rs.getLong("id"));
        note.setTitle(rs.getString("title"));
        note.setMarkdownContent(rs.getString("markdown_content"));
        note.setHtmlContent(rs.getString("html_content"));
        note.setFileName(rs.getString("file_name"));

        if (rs.getTimestamp("created_at") != null) {
            note.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        }

        if (rs.getTimestamp("updated_at") != null) {
            note.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        }

        return note;
    };

    public int save(Note note) {

        String sql = """
                INSERT INTO notes
                (
                    title,
                    markdown_content,
                    html_content,
                    file_name
                )
                VALUES
                (
                    ?,?,?,?
                )
                """;

        return jdbcTemplate.update(
                sql,
                note.getTitle(),
                note.getMarkdownContent(),
                note.getHtmlContent(),
                note.getFileName()
        );
    }

    public List<Note> findAll() {

        String sql = """
                SELECT *
                FROM notes
                ORDER BY created_at DESC
                """;

        return jdbcTemplate.query(sql, rowMapper);
    }

    public Note findById(Long id) {

        String sql = """
                SELECT *
                FROM notes
                WHERE id=?
                """;

        List<Note> notes = jdbcTemplate.query(sql, rowMapper, id);

        return notes.isEmpty() ? null : notes.get(0);
    }

    public int update(Note note) {

        String sql = """
                UPDATE notes
                SET
                title=?,
                markdown_content=?,
                html_content=?,
                file_name=?
                WHERE id=?
                """;

        return jdbcTemplate.update(
                sql,
                note.getTitle(),
                note.getMarkdownContent(),
                note.getHtmlContent(),
                note.getFileName(),
                note.getId()
        );
    }

    public int delete(Long id) {

        String sql = """
                DELETE FROM notes
                WHERE id=?
                """;

        return jdbcTemplate.update(sql, id);
    }

    public List<Note> search(String keyword) {

        String sql = """
                SELECT *
                FROM notes
                WHERE title LIKE ?
                OR markdown_content LIKE ?
                ORDER BY created_at DESC
                """;

        String searchValue = "%" + keyword + "%";

        return jdbcTemplate.query(
                sql,
                rowMapper,
                searchValue,
                searchValue
        );
    }

}