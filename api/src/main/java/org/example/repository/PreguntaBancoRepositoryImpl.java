package org.example.repository;

import org.example.repository.modelo.PreguntaBanco;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class PreguntaBancoRepositoryImpl implements IPreguntaBancoRepository {

    private final JdbcTemplate jdbcTemplate;

    public PreguntaBancoRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private PreguntaBanco map(ResultSet rs) throws SQLException {
        PreguntaBanco p = new PreguntaBanco();
        p.setId(rs.getLong("preg_id"));
        p.setTema(rs.getString("preg_tema"));
        p.setNivel(rs.getString("preg_nivel"));
        p.setTipo(rs.getString("preg_tipo"));
        p.setEnunciado(rs.getString("preg_enunciado"));
        p.setRespuesta(rs.getString("preg_respuesta"));

        p.setCreadoPor(rs.getInt("preg_creado_por"));

        Timestamp t = rs.getTimestamp("preg_creado_at");
        p.setCreadoAt(t != null ? t.toLocalDateTime() : null);

        p.setAreaId((Integer) rs.getObject("area_id"));
        p.setEspId((Integer) rs.getObject("esp_id"));

        p.setAreaNombre(rs.getString("area_nombre"));
        p.setEspNombre(rs.getString("esp_nombre"));

        return p;
    }

    @Override
    public PreguntaBanco buscarPorId(Long id) {
        String sql = """
            SELECT p.*, a.area_nombre, e.esp_nombre
            FROM preguntas_banco p
            LEFT JOIN areas_estudio a ON a.area_id = p.area_id
            LEFT JOIN areas_especificas e ON e.esp_id = p.esp_id
            WHERE p.preg_id = ?
        """;
        try {
            return jdbcTemplate.queryForObject(sql, (rs, rn) -> map(rs), id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public Long insertar(PreguntaBanco p) {
        String sql = """
            INSERT INTO preguntas_banco
            (preg_tema, preg_nivel, preg_tipo, preg_enunciado, preg_respuesta, preg_creado_por, area_id, esp_id)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
        """;

        KeyHolder key = new GeneratedKeyHolder();

        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, p.getTema());
            ps.setString(2, p.getNivel());
            ps.setString(3, p.getTipo());
            ps.setString(4, p.getEnunciado());

            if (p.getRespuesta() == null) ps.setNull(5, Types.VARCHAR);
            else ps.setString(5, p.getRespuesta());

            ps.setInt(6, p.getCreadoPor());

            if (p.getAreaId() == null) ps.setNull(7, Types.INTEGER);
            else ps.setInt(7, p.getAreaId());

            if (p.getEspId() == null) ps.setNull(8, Types.INTEGER);
            else ps.setInt(8, p.getEspId());

            return ps;
        }, key);

        return key.getKey() != null ? key.getKey().longValue() : null;
    }

    @Override
    public void actualizar(PreguntaBanco p) {
        String sql = """
            UPDATE preguntas_banco
            SET preg_tema = ?,
                preg_nivel = ?,
                preg_tipo = ?,
                preg_enunciado = ?,
                preg_respuesta = ?,
                area_id = ?,
                esp_id = ?
            WHERE preg_id = ?
        """;

        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, p.getTema());
            ps.setString(2, p.getNivel());
            ps.setString(3, p.getTipo());
            ps.setString(4, p.getEnunciado());

            if (p.getRespuesta() == null) ps.setNull(5, Types.VARCHAR);
            else ps.setString(5, p.getRespuesta());

            if (p.getAreaId() == null) ps.setNull(6, Types.INTEGER);
            else ps.setInt(6, p.getAreaId());

            if (p.getEspId() == null) ps.setNull(7, Types.INTEGER);
            else ps.setInt(7, p.getEspId());

            ps.setLong(8, p.getId());
            return ps;
        });
    }

    @Override
    public void eliminar(Long id) {
        jdbcTemplate.update("DELETE FROM preguntas_banco WHERE preg_id = ?", id);
    }

    @Override
    public List<PreguntaBanco> listarFiltrado(Integer creadoPor, boolean esAdmin,
                                              String temaLike, String nivel, String tipo,
                                              Integer areaId, Integer espId) {

        StringBuilder sb = new StringBuilder("""
            SELECT p.*, a.area_nombre, e.esp_nombre
            FROM preguntas_banco p
            LEFT JOIN areas_estudio a ON a.area_id = p.area_id
            LEFT JOIN areas_especificas e ON e.esp_id = p.esp_id
            WHERE 1=1
        """);

        List<Object> params = new ArrayList<>();

        if (!esAdmin) {
            sb.append(" AND p.preg_creado_por = ? ");
            params.add(creadoPor);
        }

        if (temaLike != null && !temaLike.isBlank()) {
            sb.append(" AND p.preg_tema ILIKE ? ");
            params.add("%" + temaLike.trim() + "%");
        }

        if (nivel != null && !nivel.isBlank()) {
            sb.append(" AND UPPER(p.preg_nivel) = UPPER(?) ");
            params.add(nivel.trim());
        }

        if (tipo != null && !tipo.isBlank()) {
            sb.append(" AND UPPER(p.preg_tipo) = UPPER(?) ");
            params.add(tipo.trim());
        }

        if (areaId != null) {
            sb.append(" AND p.area_id = ? ");
            params.add(areaId);
        }

        if (espId != null) {
            sb.append(" AND p.esp_id = ? ");
            params.add(espId);
        }

        sb.append(" ORDER BY p.preg_id DESC ");

        return jdbcTemplate.query(sb.toString(), (rs, rn) -> map(rs), params.toArray());
    }

    @Override
    public List<PreguntaBanco> listarPublico(String q, Integer areaId, Integer espId) {
        StringBuilder sb = new StringBuilder("""
            SELECT p.*, a.area_nombre, e.esp_nombre
            FROM preguntas_banco p
            LEFT JOIN areas_estudio a ON a.area_id = p.area_id
            LEFT JOIN areas_especificas e ON e.esp_id = p.esp_id
            WHERE 1=1
        """);

        List<Object> params = new ArrayList<>();

        if (q != null && !q.isBlank()) {
            sb.append("""
                 AND (
                    p.preg_tema ILIKE ?
                    OR p.preg_enunciado ILIKE ?
                    OR COALESCE(p.preg_respuesta, '') ILIKE ?
                    OR COALESCE(a.area_nombre, '') ILIKE ?
                    OR COALESCE(e.esp_nombre, '') ILIKE ?
                 )
            """);
            String like = "%" + q.trim() + "%";
            params.add(like);
            params.add(like);
            params.add(like);
            params.add(like);
            params.add(like);
        }

        if (areaId != null) {
            sb.append(" AND p.area_id = ? ");
            params.add(areaId);
        }

        if (espId != null) {
            sb.append(" AND p.esp_id = ? ");
            params.add(espId);
        }

        sb.append(" ORDER BY p.preg_id DESC ");

        return jdbcTemplate.query(sb.toString(), (rs, rn) -> map(rs), params.toArray());
    }
}