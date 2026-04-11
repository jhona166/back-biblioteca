package org.example.repository;

import org.example.dto.TraceDataDto;
import org.example.dto.TraceResumenDto;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;

@Repository
public class TraceRepositoryImpl implements ITraceRepository {

    private final JdbcTemplate jdbcTemplate;

    public TraceRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void upsertLogin(Integer usuId) {
        String sql = """
            INSERT INTO usuario_trace (usu_id, last_login_at, last_seen_at)
            VALUES (?, NOW(), NOW())
            ON CONFLICT (usu_id)
            DO UPDATE SET last_login_at = NOW(), last_seen_at = NOW()
        """;
        jdbcTemplate.update(sql, usuId);
    }

    @Override
    public void updateLastSeen(Integer usuId) {
        String sql = """
            INSERT INTO usuario_trace (usu_id, last_seen_at)
            VALUES (?, NOW())
            ON CONFLICT (usu_id)
            DO UPDATE SET last_seen_at = NOW()
        """;
        jdbcTemplate.update(sql, usuId);
    }

    @Override
    public TraceDataDto buscarPorUsuarioId(Integer usuId) {
        String sql = """
            SELECT usu_id, last_login_at, last_seen_at
            FROM usuario_trace
            WHERE usu_id = ?
        """;

        try {
            return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
                TraceDataDto dto = new TraceDataDto();
                dto.setUsuId(rs.getInt("usu_id"));

                Timestamp l1 = rs.getTimestamp("last_login_at");
                Timestamp l2 = rs.getTimestamp("last_seen_at");

                dto.setLastLoginAt(l1 != null ? l1.toLocalDateTime() : null);
                dto.setLastSeenAt(l2 != null ? l2.toLocalDateTime() : null);
                return dto;
            }, usuId);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public List<TraceResumenDto> listarResumenPorRol(String rol) {
        String sql = """
            SELECT
              u.usu_id,
              u.usu_nombre,
              u.usu_apellido,
              u.usu_correo,
              t.last_login_at,
              t.last_seen_at
            FROM usuarios u
            LEFT JOIN usuario_trace t ON t.usu_id = u.usu_id
            WHERE UPPER(u.usu_rol) = UPPER(?)
            ORDER BY u.usu_nombre ASC
        """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            TraceResumenDto dto = new TraceResumenDto();
            dto.setUsuId(rs.getInt("usu_id"));
            dto.setNombre(rs.getString("usu_nombre"));
            dto.setApellido(rs.getString("usu_apellido"));
            dto.setCorreo(rs.getString("usu_correo"));

            Timestamp l1 = rs.getTimestamp("last_login_at");
            Timestamp l2 = rs.getTimestamp("last_seen_at");

            dto.setLastLoginAt(l1 != null ? l1.toLocalDateTime() : null);
            dto.setLastSeenAt(l2 != null ? l2.toLocalDateTime() : null);
            return dto;
        }, rol);
    }

    @Override
    public void deleteByUsuarioId(Integer usuId) {
        String sql = "DELETE FROM usuario_trace WHERE usu_id = ?";
        jdbcTemplate.update(sql, usuId);
    }
}