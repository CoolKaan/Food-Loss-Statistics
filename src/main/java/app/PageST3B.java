package app;

import java.util.ArrayList;

import app.JDBCConnection.PersonaRow;
import app.JDBCConnection.AvgDifference;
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

public class PageST3B implements Handler {

  // URL of this page relative to http://localhost:7001/
  public static final String URL = "/page3B.html";

  @Override
  public void handle(Context context) throws Exception {
    // Create a simple HTML webpage in a String
    String html = "<html>";
    

    // Add some Head information
    html = html + "<head>" +
        "<title>Subtask 3.2</title>";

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
                <h1>Subtask 3.B</h1>
            </div>
        """;

    // Add Div for page Content
    html = html + "<div class='content'>";

    // Add HTML for the page content
    JDBCConnection jdbc = new JDBCConnection();
    String filter = "";

    boolean ratio = true;
    boolean highest = false;
    boolean lowest = false;

    String length = "10";
    
    if (context.method() == "POST") {
      var foodGroup = context.formParam("FoodGroups");
      filter += " WHERE c1.cpc_code = '" + foodGroup + "'";

      var param = context.formParam("Simularity"); 
      
      
      
      ratio = param.equals("loss");
      highest = param.equals("highest");
      lowest = param.equals("lowest");

      if (ratio) {
        filter += " ORDER BY sim ASC";
      }
      if (highest) {
        filter += " ORDER BY max ASC";
      }
      if (lowest) {
        filter += " ORDER BY min ASC";
      }

      length = context.formParam("length");
    }
    else {
        filter += " WHERE c1.cpc_code = ''";
        filter += " ORDER BY sim ASC";
    }

    filter += " LIMIT " + length;

    // html += filter;// Debug
    ArrayList<AvgDifference> avgDifferences = jdbc.getAverageDifferences(filter);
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
    html += "            <label>Simularity:</label>";
    html += "            <select name='Simularity'>";            
    html += "             <option value='loss' " + ("loss".equals(context.formParam(("Similarity")))?"selected":"") + ">Ratio Of Foodloss</option>";
    html += "             <option value='highest' " + ("highest".equals(context.formParam(("Similarity")))?"selected":"") + ">Highest Percentage</option>";
    html += "             <option value='lowest'" + ("lowest".equals(context.formParam(("Similarity")))?"selected":"") + ">Lowest Percentage</option>";
    html += "            </select>";
    html += "          </p>";
    html += "          <p>";
    html += "           <label># Results</label>";
    html += "           <input type='text' value='" + length + "' name='length'>";
    html += "          </p>";
    html += "          <p>";
    html += "           <input type='submit' name='ApplyFilter' value='Apply Filter'/>";
    html += "          </p>";
    html += "        </fieldset>";
    html += "      </form>";
    html += "    </div>";
    html += " <table>";
    html += "     <tr>";
    html += "       <th>Commodity</th>";
    html += "       <th>CPC code</th>";
    html += ratio? "       <th>Ratio of Food Loss</th>" : "";
    html += highest? "       <th>Highest Percentage</th>" : "";
    html += lowest? "       <th>Lowest Percentage</th>" : "";
    html = html + "     </tr>";
      if (avgDifferences != null)
        for (var avgDifference : avgDifferences) {
          html += "     <tr>";
          html += "       <td>" + avgDifference.commodityName + "</td>";
          html += "       <td>" + avgDifference.cpc_code2 + "</td>";
          html += ratio ? "       <td>" + avgDifference.comparison + "</td>" : "";
          html += highest ? "       <td>" + avgDifference.comparisonMax + "</td>" : "";
          html += lowest ? "       <td>" + avgDifference.comparisonMin + "</td>" : "";
          html += "     </tr>";
        }
    html += "   </table>";
    html += " </div>";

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