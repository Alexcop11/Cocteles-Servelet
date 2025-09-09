package com.example.act;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "cocteles", value = "/cocteles")
public class Servelet extends HttpServlet {

    private Service service = new Service();

    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {
            String coctel = req.getParameter("nombre");
            String url = "https://www.thecocktaildb.com/api/json/v1/1/search.php?s=" + coctel;
            String json = service.getData(url);

            JSONObject jsonObject = new JSONObject(json);

            if (!jsonObject.isNull("drinks")) {
                JSONArray bebidas = jsonObject.getJSONArray("drinks");
                StringBuilder html = new StringBuilder();

                for (int i = 0; i < bebidas.length(); i++) {
                    JSONObject drink = bebidas.getJSONObject(i);

                    String nombre = drink.optString("strDrink");
                    String imagen = drink.optString("strDrinkThumb");
                    String instrucciones = drink.optString("strInstructionsES");

                    html.append("<div style='margin-bottom: 30px;'>");
                    html.append("<h2>").append(nombre).append("</h2>");
                    html.append("<img src='").append(imagen).append("' alt='").append(nombre).append("' style='max-width:300px;'><br>");
                    html.append("<p>").append(
                            instrucciones.isEmpty() ? "Sin instrucciones en español." : instrucciones
                    ).append("</p>");
                    html.append("</div>");
                }

                req.setAttribute("html", html.toString());

            } else {
                req.setAttribute("html", "<p style='color:red;'>No se encontró el cóctel solicitado.</p>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            res.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error al consultar API");
        }

        req.getRequestDispatcher("index.jsp").forward(req, res);
    }


}
