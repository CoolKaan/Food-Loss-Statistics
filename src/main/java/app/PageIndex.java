package app;

import java.util.ArrayList;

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

public class PageIndex implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Header information
        html = html + "<head>" + 
               "<title>Homepage</title>";

        // Add some CSS (external file)
        html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
        html = html + "</head>";

        // Add the body
        html = html + "<body>";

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
                <h1>
                    <img src='image.png' class='top-image' alt='food logo' height='200'>
                    
                </h1>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";

        

        html = html + """
            <div class="video">
                <video width="1000" height="500" loop autoplay muted playsinline preload="auto" id="video">
                <source src = "food.mp4" type="video/mp4">
                </video>
                </div>
                <div class="ref"> Source: Food loss and waste database: Technical platform on the measurement and reduction of food loss and waste: Food and Agriculture Organization of the United Nations (no date) FoodLossWaste. Available at: https://www.fao.org/platform-food-loss-waste/flw-data (Accessed: 15 June 2024).
                </div>
                
                """;

        // Add HTML for the page content
        html = html + """
        <div class="text">
            <h1>Food waste and loss is destroying our world!</h1>
            """;

        html = html + """
                <h2>Food loss and waste is evidently increasing as years go by, 
                click below to learn more about how much food is lost and wasted.</h2>
                    """;

        html = html + """
                <div class="dropdown">
                <button class="dropbtn" style="verticle-align:middle"><span>
                Learn more in terms of countries</span></button>
                <div class="dropdown-content">
                <a href="page2A.html"> Basic search filter</a>
                <a href="page3A.html"> Advanced search filter</a>
                </div>
                </div>
                """;

        html = html + """
                <div class="dropdown">
                <button class="dropbtn" style="vertical-align:middle"><span>
                Learn more in terms of food groups</span></button>
                <div class="dropdown-content">
                <a href="page2B.html"> Basic search filter</a>
                <a href="page3B.html"> Advanced search filter</a>
                </div>
                </div>
                """;

        html = html + """
                <section class = "data-info">
                <h2>Accurate data with extensive research</h2>
                <p>A wide range of data captured from <strong>1966 to 2022</strong></p>
                </section>
                """;

        html = html + """
                <div class="container">
                    <div class="box">
                            <img src='icon1.png' class="icon" alt='food logo' height='100'>
                        
                        <div class="title>Food security is at risk?</div>
                        <div class="text">
                        According to world data, China lost over 45% of their rice at the post-harvest stage in 2013.
                        </div>
                    </div>

                    <div class="box">
                            <img src='icon2.png' class="icon" alt='food logo' height='100'>
                        
                        <div class="title>Resources are becoming scarce</div>
                        <div class="text">
                        According to world data, India lost over 30% of their onions and shallots at the storage stage in 2012.
                        </div>
                    </div>
                    </div>
                    </div>

                    
                """;
        

        // Get the ArrayList of Strings of all countries
       // ArrayList<String> countryNames = getAllCountries();

        // Add HTML for the country list
       // html = html + "<h1>All Countries in the food loss database</h1>" + "<ul>";

        // Finally we can print out all of the countries
        // for (String name : countryNames) {
        //     html = html + "<li>" + name + "</li>";
        // }

        // Finish the List HTML
        html = html + "</ul>";

        // Close Content div
        html = html + "</div>";

        // Footer
        // html = html + """
        //     <div class='footer'>
        //         <p>COSC2803 - Studio Project Starter Code (Apr24)</p>
        //     </div>
        // """;

        // Finish the HTML webpage
        html = html + "</body>" + "</html>";


        // DO NOT MODIFY THIS
        // Makes Javalin render the webpage
        context.html(html);
    }


    /**
     * Get the names of the countries in the database.
     */
    // public ArrayList<String> getAllCountries() {
    //     // Create the ArrayList of String objects to return
    //     ArrayList<String> countries = new ArrayList<String>();

    //     // Setup the variable for the JDBC connection
    //     Connection connection = null;

    //     try {
    //         // Connect to JDBC data base
    //         connection = DriverManager.getConnection(JDBCConnection.DATABASE);

    //         // Prepare a new SQL Query & Set a timeout
    //         Statement statement = connection.createStatement();
    //         statement.setQueryTimeout(30);

    //         // The Query
    //         String query = "SELECT * FROM country";
            
    //         // Get Result
    //         ResultSet results = statement.executeQuery(query);

    //         // Process all of the results
    //         while (results.next()) {
    //             String countryName  = results.getString("countryName");

    //             // Add the country object to the array
    //             countries.add(countryName);
    //         }

    //         // Close the statement because we are done with it
    //         statement.close();
    //     } catch (SQLException e) {
    //         // If there is an error, lets just print the error
    //         System.err.println(e.getMessage());
    //         //e.printStackTrace();
    //     } finally {
    //         // Safety code to cleanup
    //         try {
    //             if (connection != null) {
    //                 connection.close();
    //             }
    //         } catch (SQLException e) {
    //             // connection close failed.
    //             System.err.println(e.getMessage());
    //             //e.printStackTrace();
    //         }
    //     }

    //     // Finally we return all of the countries
    //     return countries;
    // }
}
