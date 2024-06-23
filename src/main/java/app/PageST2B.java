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
                <a href='page2A.html'>Sub Task 2.A</a>
                <a href='page2B.html'>Sub Task 2.B</a>
                <a href='page3A.html'>Sub Task 3.A</a>
                <a href='page3B.html'>Sub Task 3.B</a>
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

    html += context.formParam("FoodGroups");
    ArrayList<Foodloss> foodLosses = jdbc.getFoodLosses(filter);
    ArrayList<Commodity> commidityList = jdbc.getCommodities();
    html = html + """
      <div class="results">
        <div class="filters">
          <form method="post">
            <fieldset>
              <legend>Filter Details</legend>
              <p>
                <label for="FoodGroups">Choose a food group:<label/>
                <select name="FoodGroups" Id="food groups">
                """;
                for (var commodity : commidityList) {
                  html += "<option value='" + commodity.cpc_code + "'>" + commodity.commodity + "</option>";

                }
    html = html + """
                </select>
              </p>
              <p>
                Start Year: <input type="text" name="SYear" />
              </p>
              <p>
                End Year: <input type="text" name="EYear" />
              <p/>
              <p>
                <input type="checkbox" name="Activity" checked> Activity
              </p>
              <p>
                <input type="checkbox" name="SupplyStage" checked> Food Supply Stage
              </p>
              <p>
                <input type="checkbox" name="LossCause" checked> Cause of Loss
              </p>
              <p>
                
                <label>Sort:</label>
                <select name="order">
                  <option selected value="asc">Ascending</option>
                  <option value="desc">Descending</option>
                </select>
                
              </p>
              <p>
                <input type="submit" name="ApplyFilter" value="Apply Filter" />
              </p>
            </fieldset>
          </form>
        </div>
        <div class="table">
      """;
        html += "   <table>";
        html += "     <tr>";
        html += "       <th>Country</th>";
        html += "       <th>Year</th>";
        html += "       <th>FoodType</th>";
        html += "       <th>% Lost</th>";
        html += supplyStage ? "       <th>Food Supply Stage</th>" : "";
        html += lossCause ? "       <th>Cause of Loss</th>" : "";
        html += activity ? "       <th>Activity</th>" : "";
        html += "     </tr>";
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
