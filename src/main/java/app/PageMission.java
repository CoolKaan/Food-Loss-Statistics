package app;

import java.util.ArrayList;

import app.JDBCConnection.PersonaRow;
import app.JDBCConnection.Student;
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

public class PageMission implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/mission.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Our Mission</title>";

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
                <h1>Our Mission</h1>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";
        
        // Add HTML for the page content
        html = html + """
            <h2>Addressing Food Wastage</h2> 
            <p>Our product ideation addresses the social challenge of food wastage by informing a large audience 
            about food wastage and effects with costs and expenses, and the environmental impacts food wastage,
             this information is presented in a website format with reliable data, The website aims to be accessible 
             as possible to both the average customer and bigger industry influences. If the user wishes to only 
             have a brief overview of the data, vs. an in-depth analysis of each piece of data, this option will
              be provided to them with little difficulty to the user.</p>
            <h2>Site Usage</h2>
            <p>Our site can be used to view a dataset and manipulate it in such a way that the user can view the
             information that they wish, this will involve enabling the user to filter the dataset based on parameters
              that are relevant to the data, this could be filtering by individual countries or a collection of
               countries, or specific food type. Our website will also allow users to read about key statistics 
               about food wastage that may not be present in the data or is more difficult to find and would require 
               more filters in the existing dataset.</p>
            <h2>Personas</h2>
            
            """;

            // Use JDBC to lookup the personas and add each value to the html page
            JDBCConnection jdbc = new JDBCConnection();
            ArrayList<PersonaRow> personas = jdbc.getPersonas();
            if (personas == null) {
                html += """
                    <p>Could not load personas.</p>
                        """;
            } else {
                for (PersonaRow persona : personas) {
                    html += "<div class='card'>";
                    html += "   <div class='headline'>";
                    html += "     <h1>" + persona.Name + "</h1>";
                    html += "   </div>";
                    html += "   <div class='personaImg'>";
                    html += "     <img src='" + persona.ImageLink + "' />";
                    html += "   </div>";
                    html += "   <div class='body'>";
                    html += "       <h4>Description</h4>";
                    html +=             persona.Description;
                    html += "       <h4>Attributes</h4>";
                    html +=             persona.Attributes;
                    html += "       <h4>Goals</h4>";
                    html +=             persona.Goals;
                    html += "       <h4>Needs</h4>";
                    html +=             persona.Needs;
                    html += "       <h4>Skills</h4>";
                    html +=             persona.Skills;
                    html += "       <h4>Experience</h4>";
                    html +=             persona.Experience;
                    html += "   </div>";
                    html += "</div>";

                }
            }
            
            // Perform the same lookup and post but for the students table
            ArrayList<Student> students = jdbc.getStudents();
            if (students == null) {
                html += "<p>Could not load Students 1.</p>";
            } else {
                html += "<div class='student'>";
                for (Student student : students) {
                    html += "<div>" + student.studentNumb + "</div>";
                    html += "<div>" + student.studentName + "</div>";
                }
                html += "</div>";
            }

        // Add HTML for the countries list
        html = html + "<h1>All Countries in the foodloss database (using JDBC Connection)</h1>" + "<ul>";

        // Finish the List HTML
        html = html + "</ul>";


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
