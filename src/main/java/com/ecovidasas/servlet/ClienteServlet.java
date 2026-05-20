package com.ecovidasas.servlet;

import com.ecovidasas.dao.ClienteDao;
import com.ecovidasas.model.Cliente;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/clientes")
public class ClienteServlet extends HttpServlet {

    private ClienteDao clienteDao;

    @Override
    public void init() {

        clienteDao = new ClienteDao();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if (accion == null) {

            accion = "listar";
        }

        switch (accion) {

            case "nuevo":

                request.getRequestDispatcher("cliente-form.jsp")
                        .forward(request, response);

                break;

            case "editar":

                int idEditar = Integer.parseInt(request.getParameter("idCliente"));

                Cliente clienteEditar = clienteDao.buscarClientePorId(idEditar);

                request.setAttribute("cliente", clienteEditar);

                request.getRequestDispatcher("cliente-form.jsp")
                        .forward(request, response);

                break;

            case "eliminar":

                int idEliminar = Integer.parseInt(request.getParameter("idCliente"));

                clienteDao.eliminarCliente(idEliminar);

                response.sendRedirect("clientes");

                break;

            default:

                List<Cliente> clientes = clienteDao.listarClientes();

                request.setAttribute("clientes", clientes);

                request.getRequestDispatcher("cliente-lista.jsp")
                        .forward(request, response);

                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idClienteTexto = request.getParameter("idCliente");

        String nombres = request.getParameter("nombres");
        String apellidos = request.getParameter("apellidos");
        String tipoDocumento = request.getParameter("tipoDocumento");
        String numeroDocumento = request.getParameter("numeroDocumento");
        String telefono = request.getParameter("telefono");
        String correoElectronico = request.getParameter("correoElectronico");
        String direccion = request.getParameter("direccion");

        Cliente cliente = new Cliente();

        cliente.setNombres(nombres);
        cliente.setApellidos(apellidos);
        cliente.setTipoDocumento(tipoDocumento);
        cliente.setNumeroDocumento(numeroDocumento);
        cliente.setTelefono(telefono);
        cliente.setCorreoElectronico(correoElectronico);
        cliente.setDireccion(direccion);
        cliente.setActivo(true);

        if (idClienteTexto == null || idClienteTexto.isEmpty()) {

            clienteDao.insertarCliente(cliente);

        } else {

            cliente.setIdCliente(Integer.parseInt(idClienteTexto));

            clienteDao.actualizarCliente(cliente);
        }

        response.sendRedirect("clientes");
    }
}
