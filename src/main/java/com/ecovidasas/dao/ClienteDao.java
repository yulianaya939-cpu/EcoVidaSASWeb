package com.ecovidasas.dao;

import com.ecovidasas.config.ConexionBD;
import com.ecovidasas.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class ClienteDao {

    public void insertarCliente(Cliente cliente) {

        String sql = "INSERT INTO cliente (nombres, apellidos, tipoDocumento, numeroDocumento, telefono, correoElectronico, direccion, activo) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setString(1, cliente.getNombres());
            statement.setString(2, cliente.getApellidos());
            statement.setString(3, cliente.getTipoDocumento());
            statement.setString(4, cliente.getNumeroDocumento());
            statement.setString(5, cliente.getTelefono());
            statement.setString(6, cliente.getCorreoElectronico());
            statement.setString(7, cliente.getDireccion());
            statement.setBoolean(8, cliente.isActivo());

            statement.executeUpdate();

            System.out.println("Cliente registrado correctamente.");

        } catch (SQLException e) {

            System.out.println("Error al insertar cliente: " + e.getMessage());
        }
    }

    public List<Cliente> listarClientes() {

        List<Cliente> clientes = new ArrayList<>();

        String sql = "SELECT * FROM cliente";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                Cliente cliente = new Cliente();

                cliente.setIdCliente(resultSet.getInt("id"));
                cliente.setNombres(resultSet.getString("nombres"));
                cliente.setApellidos(resultSet.getString("apellidos"));
                cliente.setTipoDocumento(resultSet.getString("tipoDocumento"));
                cliente.setNumeroDocumento(resultSet.getString("numeroDocumento"));
                cliente.setTelefono(resultSet.getString("telefono"));
                cliente.setCorreoElectronico(resultSet.getString("correoElectronico"));
                cliente.setDireccion(resultSet.getString("direccion"));
                cliente.setActivo(resultSet.getBoolean("activo"));

                clientes.add(cliente);
            }

        } catch (SQLException e) {

            System.out.println("Error al listar clientes: " + e.getMessage());
        }

        return clientes;
    }

    public Cliente buscarClientePorId(int idCliente) {

        Cliente cliente = null;

        String sql = "SELECT * FROM cliente WHERE id=?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setInt(1, idCliente);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {

                cliente = new Cliente();

                cliente.setIdCliente(resultSet.getInt("id"));
                cliente.setNombres(resultSet.getString("nombres"));
                cliente.setApellidos(resultSet.getString("apellidos"));
                cliente.setTipoDocumento(resultSet.getString("tipoDocumento"));
                cliente.setNumeroDocumento(resultSet.getString("numeroDocumento"));
                cliente.setTelefono(resultSet.getString("telefono"));
                cliente.setCorreoElectronico(resultSet.getString("correoElectronico"));
                cliente.setDireccion(resultSet.getString("direccion"));
                cliente.setActivo(resultSet.getBoolean("activo"));
            }

        } catch (SQLException e) {

            System.out.println("Error al buscar cliente: " + e.getMessage());
        }

        return cliente;
    }

    public void actualizarCliente(Cliente cliente) {

        String sql = "UPDATE cliente SET nombres=?, apellidos=?, tipoDocumento=?, numeroDocumento=?, telefono=?, correoElectronico=?, direccion=?, activo=? WHERE id=?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setString(1, cliente.getNombres());
            statement.setString(2, cliente.getApellidos());
            statement.setString(3, cliente.getTipoDocumento());
            statement.setString(4, cliente.getNumeroDocumento());
            statement.setString(5, cliente.getTelefono());
            statement.setString(6, cliente.getCorreoElectronico());
            statement.setString(7, cliente.getDireccion());
            statement.setBoolean(8, cliente.isActivo());
            statement.setInt(9, cliente.getIdCliente());

            statement.executeUpdate();

        } catch (SQLException e) {

            System.out.println("Error al actualizar cliente: " + e.getMessage());
        }
    }

    public void eliminarCliente(int idCliente) {

        String sql = "DELETE FROM cliente WHERE id=?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setInt(1, idCliente);

            statement.executeUpdate();

        } catch (SQLException e) {

            System.out.println("Error al eliminar cliente: " + e.getMessage());
        }
    }
}