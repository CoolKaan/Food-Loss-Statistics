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

        // Add the body
        html = html + "<body>";

        // Add the topnav
        // This uses a Java v15+ Text Block
        html = html + """
            <div class='topnav'>
                <a href='/'>Homepage</a>
                <a href='mission.html'>Our Mission</a>
                <a href='page2A.html'>Basic filter search for countries</a>
                <a href='page2B.html'>Basic filter search for food groups</a>
                <a href='page3A.html'>Advanced filter search for countries</a>
                <a href='page3B.html'>Advanced filter search for food groups</a>
            </div>
        """;

        // Add header content block
        html = html + """
            <div class='header'>
                <h1>Subtask 2.A</h1>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";

        // Add HTML for the page content
        html = html + """
            <p>Subtask 2.A page content</p>
            """;

        html = html + """
                    <div class="header">
                    <button class="advanced-search-button> View recent filter history</button>
                    </div>

                    <div class="container">
                    <div class="filter-section">
                    <h2> Apply Filter</h2>
                    """;

        html = html + " <form  action= '/page2A.html' method='post'>";

        html = html + """
                <div class='filter-group'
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

        String query = "Select DISTINCT countryName FROM country ASC";
        System.out.println(query);

        ResultSet results = statement.executeQuery(query);

        while(results.next()) {

            String country = results.getString("countryName");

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

}
