package app;

import java.util.ArrayList;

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

public class PageST2A implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page2A.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Filter search for countries</title>";

        // Add some CSS (external file)
        html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
        html = html + "</head>";

        html = html + """
            <header>
            <div class="logo">
            Food loss and waste database
            <nav>
            <a href="#" title="Please don't contact us">Contact us</a>
            </nav>
            </div>
            </header>
            """;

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
            <div class="dropdown">
            <button class="dropbtn" style="verticle-align:center"><span>
                <a href='page3A.html'>Click here for advanced search filter</a></span></button>
                
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";

        // Add HTML for the page content
        JDBCConnection jdbc = new JDBCConnection();
    String filter = "";

    boolean commodity = true;
    boolean foodStage = true;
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

      var order = context.formParam("order");
      if (order != "none") {
        filter += " order by loss_percentage " + order;
      }

      var commodityParam = context.formParam("commodity"); 
      commodity = commodityParam != null;

      var stageParam = context.formParam("foodStage");
      foodStage = stageParam != null;

      var lossParam = context.formParam("lossCause");
      lossCause = lossParam != null;
    }

    filter += "limit 1000";

    // html += context.formParam("commodity");
    ArrayList<Foodloss> foodLosses = jdbc.getFoods(filter);

        html = html + """

                    <div class="container">
                    <div class="filter-section">
                    <h2> Choose your desired filters</h2>
                    """;

        html = html + " <form  action= '/page2A.html' method='post'>";

        html = html + """
        <fieldset>
                <div class='filter-group'>
                <label for='country_drop'> Select country</label>
                <select id='country_drop' name='country_drop'>
                        
                        """;
                ArrayList<String> countries = getCountries();
                for(String country : countries){
                    html = html + "<option>" + country + "</option>";
                }

        html = html + """
                </select>
                </div>
                """;
        

      

        html = html + """
        <div class='filter-group'>
        <label for='startyear_drop'> Select starting year</label>
        <select id='startyear_drop' name='startyear_drop'>
                """;
            
            ArrayList<String> startyears = getYears();
            for(String year : startyears) {
                html = html + "<option>" + year + "</option>";
            }
        html = html + """
                </select>
                </div>
                """;
                html = html + """
                    <div class='filter-group'>
                    <label for='endyear_drop'> Select ending year</label>
                    <select id='endyear_drop' name='endyear_drop'>
                            """;
                        
                        ArrayList<String> endyears = getYears();
                        for(String year : endyears) {
                            html = html + "<option>" + year + "</option>";
                        }
                    html = html + """
                            </select>
                            </div>
                            """;

        html = html + """
                <div class="filter-group">
                <label> Field visibilty</label>
                <div>
                <input type ="checkbox" name="field" value="commodity" checked> Commodity
                </div>
                <div>
                <input type="checkbox" name="field" value="Food stage" checked> Food stage
                </div>
                <div>
                <input type="checkbox" name="field" value="Cause of loss/waste" checked> Cause of loss/waste
                </div>
                </div>
                <div>
                <label>Sort:</label>
                <select name="order">
                  <option selected value="asc">Ascending</option>
                  <option value="desc">Descending</option>
                </select>
                </div>
                
                        
                        """;

                html = html + """
                        
                           <button type='submit' class='btn btn-primary'>Apply filter 
                           </button> 
                           </fieldset>
                           </form> 
                           </div>
                           
                                   """;
                

        html = html + """
                <div class="results-section">
                <table id="styledtable">
                
                        <tr>
                            
                            <th>Year</th>
                            <th>Change in (%) food loss/waste</th>
                        
                            """;
        html += commodity ? "       <th> commodity </th> " : "";
        html += foodStage ? "       <th>Food stage</th>" : "";
        html += lossCause ? "       <th>Cause of loss/waste</th>" : "";
        html += "</tr>";
        if (foodLosses != null)
          for (var foodloss : foodLosses) {
            html += "     <tr>";
            html += "       <td>" + foodloss.year + "</td>";
            html += "       <td>" + foodloss.lossPercentage + "</td>";
            html += commodity ? "       <td>" + foodloss.commodity + "</td>" : "";
            html += foodStage ? "       <td>" + foodloss.foodStage + "</td>" : "";
            html += lossCause ? "       <td>" + foodloss.causeOfLoss + "</td>" : "";
            html += "     </tr>";
          }
        html += "   </table>";
        html += " </div>";  
        html += "</div>";


        
                
                    

        // Close Content div
        html = html + "</div>";

        // Footer
        

        // Finish the HTML webpage
        html = html + "</body>" + "</html>";
        

        // DO NOT MODIFY THIS
        // Makes Javalin render the webpage
        context.html(html);
    }


        public ArrayList<String> getCountries() {
    ArrayList<String> countries = new ArrayList<>();

    Connection connection = null;

    try {

        connection = DriverManager.getConnection(JDBCConnection.DATABASE);

        Statement statement = connection.createStatement();
        statement.setQueryTimeout(30);

        String query = "SELECT country FROM country ORDER BY country ASC";
        System.out.println(query);

        ResultSet results = statement.executeQuery(query);

        while(results.next()) {

            String country = results.getString("country");

            countries.add(country);

        }
        statement.close();

    }
    catch (SQLException e) {

        System.err.println(e.getMessage());
    }
    finally{
        try {
            if (connection != null){
                connection.close();
            }
        }
        catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

        return countries;

    }

    public ArrayList<String> getYears() {
        ArrayList<String> years = new ArrayList<>();
    
        Connection connection = null;
    
        try {
    
            connection = DriverManager.getConnection(JDBCConnection.DATABASE);
    
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);
    
            String query = "Select DISTINCT year FROM foodloss2 ORDER BY year ASC";
            System.out.println(query);
    
            ResultSet results = statement.executeQuery(query);
    
            while(results.next()) {
    
                String year = results.getString("year");
    
                years.add(year);
    
            }
            statement.close();
    
        }
        catch (SQLException e) {
    
            System.err.println(e.getMessage());
        }
        finally{
            try {
                if (connection != null){
                    connection.close();
                }
            }
            catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
    
            return years;
    
        }
    
        // public ArrayList<String> getCommodity() {
        //     ArrayList<String> commodities = new ArrayList<>();
        
        //     Connection connection = null;
        
        //     try {
        
        //         connection = DriverManager.getConnection(JDBCConnection.DATABASE);
        
        //         Statement statement = connection.createStatement();
        //         statement.setQueryTimeout(30);
        
        //         String query = "SELECT DISTINCT commodity FROM Class ORDER BY commodity ASC";
        //         System.out.println(query);
        
        //         ResultSet results = statement.executeQuery(query);
        
        //         while(results.next()) {
        
        //             String commodity = results.getString("commodity");
        
        //             commodities.add(commodity);
        
        //         }
        //         statement.close();
        
        //     }
        //     catch (SQLException e) {
        
        //         System.err.println(e.getMessage());
        //     }
        //     finally{
        //         try {
        //             if (connection != null){
        //                 connection.close();
        //             }
        //         }
        //         catch (SQLException e) {
        //             System.err.println(e.getMessage());
        //         }
        //     }
        
        //         return commodities;
        
        //     }

            // public String outputFoods(String country) {
            //      String html = "";
                // html = html + "<h2>" + country + " foods</h2>";
        
                // // Look up movies from JDBC
                // ArrayList<String> countries = getFoodsByCountry(country);
                
                // // Add HTML for the movies list
                // html = html + "<ul>";
                // for (String countryy : countries) {
                //     html = html + "<li>" + countryy + "</li>";
                // }
                // html = html + "</ul>";

                // return html;

            //     JDBCConnection jdbc = new JDBCConnection();
            //     ArrayList<Foodloss> foodLosses = jdbc.getFoodLosses(country);
            //     if (foodLosses != null)
            //     for (Foodloss food : foodLosses) {
            //       html += "     <tr>";
            //       html += "       <td>" + food.country + "</td>";
            //       html += "       <td>" + food.year + "</td>";
            //       html += "       <td>" + food.foodType + "</td>";
            //       html += "       <td>" + food.lossPercentage + "</td>";
            //       html += "       <td>" + food.foodStage + "</td>";
            //       html += "       <td>" + food.causeOfLoss + "</td>";
            //       html += "     </tr>";
            //     }
            //       return html;
            // }

            // public ArrayList<String> getFoodlosses(String country) {
            //     ArrayList<String> commodity = new ArrayList<String>();
        
            //     // Setup the variable for the JDBC connection
            //     Connection connection = null;
        
            //     try {
            //         // Connect to JDBC data base
            //         connection = DriverManager.getConnection(JDBCConnection.DATABASE);
        
            //         // Prepare a new SQL Query & Set a timeout
            //         Statement statement = connection.createStatement();
            //         statement.setQueryTimeout(30);
        
            //         // The Query
            //         // returns a list of commodities for selected country

            //         String query = "SELECT class.commodity FROM foodloss2 WHERE country.country = '" + country + "'";

            //         // Get Result
            //         ResultSet results = statement.executeQuery(query);
        
            //         // Process all of the results
            //         while (results.next()) {
            //             String food = results.getString("commodity");
        
            //             commodity.add(food);
            //         }
        
            //         // Close the statement because we are done with it
            //         statement.close();
            //     } catch (SQLException e) {
            //         // If there is an error, lets just pring the error
            //         System.err.println(e.getMessage());
            //     } finally {
            //         // Safety code to cleanup
            //         try {
            //             if (connection != null) {
            //                 connection.close();
            //             }
            //         } catch (SQLException e) {
            //             // connection close failed.
            //             System.err.println(e.getMessage());
            //         }
            //     }
        
            //     // Finally we return all of the movies
            //     return commodity;
            // }
        

}
