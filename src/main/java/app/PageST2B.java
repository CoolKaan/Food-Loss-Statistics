package app;

import java.util.ArrayList;

import app.JDBCConnection.PersonaRow;
import app.JDBCConnection.Commodity;
import app.JDBCConnection.Foodloss;
import io.javalin.http.Context;
import io.javalin.http.Handler;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Example Index HTML class using Javalin
 * <p>
 * Generate a static HTML page using Javalin
 * by writing the raw HTML into a Java String object
 *
 * @author Timothy Wiley, 2023. email: timothy.wiley@rmit.edu.au
 * @author Santha Sumanasekara, 2021. email: santha.sumanasekara@rmit.edu.au
 * @author Halil Ali, 2024. email: halil.ali@rmit.edu.au
 */

public class PageST2B implements Handler {

  // URL of this page relative to http://localhost:7001/
  public static final String URL = "/page2B.html";

  @Override
  public void handle(Context context) throws Exception {
    // Create a simple HTML webpage in a String
    String html = "<html>";
    

    // Add some Head information
    html = html + "<head>" +
        "<title>Subtask 2.2</title>";

    // Add some CSS (external file)
    html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
    html = html + "</head>";

    // Add the body
    html = html + "<body>";

    // Add the topnav
    // This uses a Java v15+ Text Block
    html = html + """
            <div class='topnav'>
                <a href='/'>Homepage</a>
                <a href='mission.html'>Our Mission</a>
                <a href='page2A.html'>Basic search filter for countries</a>
                <a href='page2B.html'>Basic search filter for food groups</a>
                <a href='page3A.html'>Advanced search filter for countries</a>
                <a href='page3B.html'>Advanced search filter for food groups</a>
            </div>
        """;

    // Add header content block
    html = html + """
            <div class='header'>
                <h1>Subtask 2.B</h1>
            </div>
        """;

    // Add Div for page Content
    html = html + "<div class='content'>";

    // Add HTML for the page content
    JDBCConnection jdbc = new JDBCConnection();
    String filter = "";

    boolean activity = true;
    boolean supplyStage = true;
    boolean lossCause = true;
    if (context.method() == "POST") {
      var sYear = context.formParam("SYear");
      if (sYear != "") {
        filter += " AND Year >= " + sYear;
      }

      var eYear = context.formParam("EYear");
      if (eYear != "") {
        filter += " AND Year <= " + eYear;
      }

      var foodgroup = context.formParam("FoodGroups");
      if (foodgroup != "") {
        filter += " AND Class.cpc_code = '" + foodgroup + "'";
      }
      
      var order = context.formParam("order");
      if (order != "none") {
        filter += " order by loss_percentage " + order;
      }
      


      var activityParam = context.formParam("Activity"); 
      activity = activityParam != null;

      var supplyParam = context.formParam("SupplyStage");
      supplyStage = supplyParam != null;

      var lossParam = context.formParam("LossCause");
      lossCause = lossParam != null;
    }

    filter += " limit 1000";

    // html += context.formParam("order");// Debug
    ArrayList<Foodloss> foodLosses = jdbc.getFoodLosses(filter);
    ArrayList<Commodity> commidityList = jdbc.getCommodities();
    var cpcCode = context.formParam("FoodGroups");
    html += "  <div class='results'>";
    html += "    <div class='filters'>";
    html += "      <form method='post'>";
    html += "        <fieldset>";
    html += "          <legend>Filter Details</legend>";
    html += "           <p>";
    html += "            <label for='FoodGroups'>Choose a Food Group:<label/>";
    html += "            <select name='FoodGroups' Id='foodgroups'>";
    html += "             <option value=''>None</option>";
      for (var commodity : commidityList) {
    html += "             <option " + (commodity.cpc_code.equals(cpcCode)? "selected":"") + " value='" + commodity.cpc_code + "'>" + commodity.commodity + "</option>";
      }
    html += "            </select>";
    html += "          </p>";
    html += "           Start Year: <input type='text' name='SYear' value='" + (context.formParam("SYear") != null? context.formParam("SYear"): "") + "' />";
    html += "          </p>";
    html += "          <p>";
    html += "           End Year: <input type='text' name='EYear' value='" + (context.formParam("EYear") != null? context.formParam("EYear"): "")+ "' />";
    html += "          <p/>";
    html += "          <p>";
    html += "           <input type='checkbox' name='Activity' " + (activity? "checked": "")+ "> Activity";
    html += "          </p>";
    html += "          <p>";
    html += "           <input type='checkbox' name='SupplyStage' " + (supplyStage? "checked": "")+ "> Food Supply Stage";
    html += "          </p>";
    html += "          <p>";
    html += "           <input type='checkbox' name='LossCause' " + (lossCause? "checked": "")+ "> Cause of Loss";
    html += "          </p>";
    html += "           <p>";
    html += "            <label>Sort:</label>";
    html += "            <select name='order'>";            
    html += "             <option " + ("asc".equals(context.formParam("order"))? "selected": "") + " value='asc'>Ascending</option>";
    html += "             <option " + ("desc".equals(context.formParam("order"))? "selected": "") + " value='desc'>Descending</option>";
    html += "            </select>";
    html += "          </p>";
    html += "          <p>";
    html += "           <input type='submit' name='ApplyFilter' value='Apply Filter'/>";
    html += "          </p>";
    html += "        </fieldset>";
    html += "      </form>";
    html += "    </div>";
    html += "    <div class='table'>";
    html += "   <table>";
    html += "     <tr>";
    html += "       <th>Country</th>";
    html += "       <th>Year</th>";
    html += "       <th>FoodType</th>";
    html += "       <th>% Lost</th>";
    html += supplyStage? "       <th>Food Supply Stage</th>" : "";
    html += lossCause? "       <th>Cause of Loss</th>" : "";
    html += activity? "       <th>Activity</th>" : "";
    html = html + "     </tr>";
      if (foodLosses != null)
        for (var foodloss : foodLosses) {
          html += "     <tr>";
          html += "       <td>" + foodloss.country + "</td>";
          html += "       <td>" + foodloss.year + "</td>";
          html += "       <td>" + foodloss.foodType + "</td>";
          html += "       <td>" + foodloss.lossPercentage + "</td>";
          html += supplyStage ? "       <td>" + foodloss.foodStage + "</td>" : "";
          html += lossCause ? "       <td>" + foodloss.causeOfLoss + "</td>" : "";
          html += activity ? "       <td>" + foodloss.activity + "</td>" : "";
          html += "     </tr>";
        }
    html += "   </table>";
    html += " </div>";  
    html += "</div>";

    // Close Content div
    html = html + "</div>";

    // Footer
    html = html + """
            <div class='footer'>
                <p>COSC2803 - Studio Project Starter Code (Apr24)</p>
            </div>
        """;

    // Finish the HTML webpage
    html = html + "</body>" + "</html>";

    // DO NOT MODIFY THIS
    // Makes Javalin render the webpage
    context.html(html);
  }

}
