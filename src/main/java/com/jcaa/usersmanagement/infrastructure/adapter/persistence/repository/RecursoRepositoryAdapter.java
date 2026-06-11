package com.jcaa.usersmanagement.infrastructure.adapter.persistence.repository;

import com.jcaa.usersmanagement.application.port.out.IRecursoRepositoryPort;
import com.jcaa.usersmanagement.domain.model.Recurso;
import com.jcaa.usersmanagement.infrastructure.adapter.persistence.entity.RecursoEntity;
import com.jcaa.usersmanagement.infrastructure.adapter.persistence.mapper.RecursoMapper;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// Implementación del puerto de salida usando JDBC puro
public class RecursoRepositoryAdapter implements IRecursoRepositoryPort {

    private final Connection connection;

    public RecursoRepositoryAdapter(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Recurso save(Recurso recurso) {
        if (recurso.getIdRecurso() == null) {
            String sql = "INSERT INTO recurso (tipo, descripcion, disponibilidad) VALUES (?, ?, ?)";
            try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, recurso.getTipo());
                ps.setString(2, recurso.getDescripcion());
                ps.setString(3, recurso.getDisponibilidad());
                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        recurso.setIdRecurso(rs.getInt(1));
                    }
                }
                return recurso;
            } catch (SQLException e) {
                throw new RuntimeException("Error al insertar el recurso en la base de datos", e);
            }
        } else {
            String sql = "UPDATE recurso SET tipo = ?, descripcion = ?, disponibilidad = ? WHERE id_recurso = ?";
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setString(1, recurso.getTipo());
                ps.setString(2, recurso.getDescripcion());
                ps.setString(3, recurso.getDisponibilidad());
                ps.setInt(4, recurso.getIdRecurso());
                ps.executeUpdate();
                return recurso;
            } catch (SQLException e) {
                throw new RuntimeException("Error al actualizar el recurso en la base de datos", e);
            }
        }
    }

    @Override
    public Optional<Recurso> findById(Integer id) {
        String sql = "SELECT * FROM recurso WHERE id_recurso = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    RecursoEntity entity = new RecursoEntity(
                            rs.getInt("id_recurso"),
                            rs.getString("tipo"),
                            rs.getString("descripcion"),
                            rs.getString("disponibilidad")
                    );
                    return Optional.of(RecursoMapper.toDomain(entity));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar el recurso con ID: " + id, e);
        }
        return Optional.empty();
    }

    @Override
    public List<Recurso> findAll() {
        List<Recurso> lista = new ArrayList<>();
        String sql = "SELECT * FROM recurso";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                RecursoEntity entity = new RecursoEntity(
                        rs.getInt("id_recurso"),
                        rs.getString("tipo"),
                        rs.getString("descripcion"),
                        rs.getString("disponibilidad")
                );
                lista.add(RecursoMapper.toDomain(entity));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener la lista de recursos", e);
        }
        return lista;
    }

    @Override
    public void deleteById(Integer id) {
        String sql = "DELETE FROM recurso WHERE id_recurso = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar el recurso con ID: " + id, e);
        }
    }
}