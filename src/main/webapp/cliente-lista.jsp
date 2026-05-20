<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ page import="java.util.List" %>

<%@ page import="com.ecovidasas.model.Cliente" %>

<%
    List<Cliente> clientes = (List<Cliente>) request.getAttribute("clientes");
%>

<!DOCTYPE html>

<html>

<head>

    <title>Listado de Clientes</title>

</head>

<body>

<h1>Lista de Clientes</h1>

<a href="clientes?accion=nuevo">Registrar nuevo cliente</a>

<br><br>

<table border="1">

    <tr>

        <th>ID</th>
        <th>Nombres</th>
        <th>Apellidos</th>
        <th>Documento</th>
        <th>Teléfono</th>
        <th>Correo</th>
        <th>Dirección</th>
        <th>Acciones</th>

    </tr>

    <%
        if (clientes != null) {

            for (Cliente cliente : clientes) {
    %>

    <tr>

        <td><%= cliente.getIdCliente() %></td>

        <td><%= cliente.getNombres() %></td>

        <td><%= cliente.getApellidos() %></td>

        <td><%= cliente.getNumeroDocumento() %></td>

        <td><%= cliente.getTelefono() %></td>

        <td><%= cliente.getCorreoElectronico() %></td>

        <td><%= cliente.getDireccion() %></td>

        <td>

            <a href="clientes?accion=editar&idCliente=<%= cliente.getIdCliente() %>">
                Editar
            </a>

            |

            <a href="clientes?accion=eliminar&idCliente=<%= cliente.getIdCliente() %>"
               onclick="return confirm('¿Desea eliminar este cliente?')">

                Eliminar

            </a>

        </td>

    </tr>

    <%
            }
        }
    %>

</table>

<br>

<a href="index.jsp">Volver al inicio</a>

</body>

</html>