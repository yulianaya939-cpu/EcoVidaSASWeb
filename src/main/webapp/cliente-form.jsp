<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ page import="com.ecovidasas.model.Cliente" %>

<%
    Cliente cliente = (Cliente) request.getAttribute("cliente");

    boolean editar = cliente != null;
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Formulario Cliente</title>
</head>
<body>

<h1><%= editar ? "Editar Cliente" : "Registrar Cliente" %></h1>

<form action="clientes" method="post">

    <% if (editar) { %>

        <input type="hidden" name="idCliente" value="<%= cliente.getIdCliente() %>">

    <% } %>

    <label>Nombres:</label>
    <input type="text" name="nombres"
           value="<%= editar ? cliente.getNombres() : "" %>" required>
    <br><br>

    <label>Apellidos:</label>
    <input type="text" name="apellidos"
           value="<%= editar ? cliente.getApellidos() : "" %>" required>
    <br><br>

    <label>Tipo Documento:</label>
    <input type="text" name="tipoDocumento"
           value="<%= editar ? cliente.getTipoDocumento() : "" %>" required>
    <br><br>

    <label>Número Documento:</label>
    <input type="text" name="numeroDocumento"
           value="<%= editar ? cliente.getNumeroDocumento() : "" %>" required>
    <br><br>

    <label>Teléfono:</label>
    <input type="text" name="telefono"
           value="<%= editar ? cliente.getTelefono() : "" %>">
    <br><br>

    <label>Correo:</label>
    <input type="email" name="correoElectronico"
           value="<%= editar ? cliente.getCorreoElectronico() : "" %>">
    <br><br>

    <label>Dirección:</label>
    <input type="text" name="direccion"
           value="<%= editar ? cliente.getDireccion() : "" %>">
    <br><br>

    <button type="submit">Guardar</button>

</form>

<br>

<a href="clientes">Volver al listado</a>

</body>
</html>