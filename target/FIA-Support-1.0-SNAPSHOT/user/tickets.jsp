<%-- 
    Document   : tickets
    Created on : Nov 14, 2025, 12:40:52 AM
    Author     : romendez
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Fia Support</title>
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="icon" type="img/png" href="img/icon.png"/>
        <link rel="stylesheet" href="css/normalizer.css"/>
        <link rel="stylesheet" href="css/user/tickets.css"/>
    </head>
    <body>
        <nav>
            <button type="button">Ver Reportes y Estadísticas</button>
            <button type="button">Cerrar Sesión</button>
        </nav>
        <main>
            <h1>Bienvenido Usuario</h1>

            <div class="nuevo">
                <h2>Crear Nuevo Ticket</h2>
                <form action="">
                    <label for="asunto">Asunto:</label>
                    <input type="text" name="asunto" placeholder="Ingrese el asunto" required/>

                    <label for="descripcion">Descripción:</label>
                    <textarea name="descripcion" placeholder="Describa su problema" required></textarea>

                    <button type="submit">Crear Ticket</button>
                </form>
            </div>

            <div class="tickets">
                <h2>Mis Tickets</h2>
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Asunto</th>
                            <th>Estado</th>
                            <th>Fecha de Creación</th>
                        </tr>
                    </thead>
                    <tbody>
                        <!-- Ejemplo de ticket -->
                        <tr>
                            <td>1</td>
                            <td>No puedo acceder a mi cuenta</td>
                            <td>Abierto</td>
                            <td>2025-11-14</td>
                        </tr>
                        <!-- Más tickets aquí -->
                    </tbody>
                </table>
            </div>

        </main>
    </body>
</html>
