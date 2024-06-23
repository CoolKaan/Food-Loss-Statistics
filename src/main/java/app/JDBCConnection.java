package app;

import java.util.ArrayList;

import ognl.ASTThisVarRef;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Class for Managing the JDBC Connection to a SQLLite Database.
 * Allows SQL queries to be used with the SQLLite Databse in Java.
 *
 * @author Timothy Wiley, 2023. email: timothy.wiley@rmit.edu.au
 * @author Santha Sumanasekara, 2021. email: santha.sumanasekara@rmit.edu.au
 * @author Halil Ali, 2024. email: halil.ali@rmit.edu.au
 */

public class JDBCConnection {

    // Name of database file (contained in database folder)
    public static final String DATABASE = "jdbc:sqlite:database/foodloss.db";

    /**
     * This creates a JDBC Object so we can keep talking to the database
     */
    public JDBCConnection() {
        System.out.println("Created JDBC Connection Object");
    }

    /**
     * Get all of the Countries in the database.
     * 
     * @return
     *         Returns an ArrayList of Country objects
     */
    public ArrayList<Country> getAllCountries() {
        // Create the ArrayList of Country objects to return
        ArrayList<Country> countries = new ArrayList<Country>();

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT * FROM Country";

            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                // Lookup the columns we need
                String m49Code = results.getString("m49code");
                String name = results.getString("countryName");

                // Create a Country Object
                Country country = new Country(m49Code, name);

                // Add the Country object to the array
                countries.add(country);
            }

            // Close the statement because we are done with it
            statement.close();
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }

        // Finally we return all of the countries
        return countries;
    }

    class PersonaRow {
        public int Id;
        public String Name;
        public String ImageLink;
        public String Description;
        public String Attributes;
        public String Goals;
        public String Needs;
        public String Skills;
        public String Experience;
    }

    class Student {
        public int studentId;
        public String studentNumb;
        public String studentName;
    }

    class Foodloss {
        public String country;
        public String year;
        public String foodType;
        public String lossPercentage;
        public String foodStage;
        public String causeOfLoss;
        public String activity;
    }

    // TODO: Add your required methods here
    public ArrayList<PersonaRow> getPersonas() {

        ArrayList<PersonaRow> personaList = new ArrayList<PersonaRow>();

        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT Id, Name, ImageLink, Description, Attributes, Goals, Needs, Skills, Experience FROM Personas";

            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                PersonaRow newPersona = new PersonaRow();
                newPersona.Id = results.getInt(1);
                newPersona.Name = results.getString(2);
                newPersona.ImageLink = results.getString(3);
                newPersona.Description = results.getString(4);
                newPersona.Attributes = results.getString(5);
                newPersona.Goals = results.getString(6);
                newPersona.Needs = results.getString(7);
                newPersona.Skills = results.getString(8);
                newPersona.Experience = results.getString(9);

                personaList.add(newPersona);
            }

            statement.close();

            return personaList;
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
            return null;
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }
    }

    // TODO: Add your required methods here
    public PersonaRow getPersona(int id) {

        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT Id, Name, ImageLink, Description, Attributes, Goals, Needs, Skills, Experience FROM Personas WHERE Id = "
                    + id;

            ResultSet results = statement.executeQuery(query);
            PersonaRow newPersona = new PersonaRow();
            if (results.next()) {
                newPersona.Id = results.getInt(1);
                newPersona.Name = results.getString(2);
                newPersona.ImageLink = results.getString(3);
                newPersona.Description = results.getString(4);
                newPersona.Attributes = results.getString(5);
                newPersona.Goals = results.getString(6);
                newPersona.Needs = results.getString(7);
                newPersona.Skills = results.getString(8);
                newPersona.Experience = results.getString(9);
            }

            statement.close();

            return newPersona;
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
            return null;
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }
    }

    public ArrayList<Student> getStudents() {

        ArrayList<Student> StudentList = new ArrayList<Student>();

        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT StudentId, StudentNumb, StudentName FROM Students";

            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                Student newStudent = new Student();
                newStudent.studentId = results.getInt(1);
                newStudent.studentNumb = results.getString(2);
                newStudent.studentName = results.getString(3);

                StudentList.add(newStudent);
            }

            statement.close();

            return StudentList;
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
            return null;
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }
    }

    public ArrayList<Foodloss> getFoodLosses(String filter) {

        ArrayList<Foodloss> FoodLosses = new ArrayList<Foodloss>();

        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT Country.country, Foodloss2.year, class.commodity, Foodloss2.loss_percentage, "
                    + "Foodloss2.food_supply_stage, Foodloss2.cause_of_loss, Foodloss2.activity "
                    + "from Country, Foodloss2, Class "
                    + "WHERE Country.m49code = FoodLoss2.m49code AND Class.cpc_code = Foodloss2.cpc_code " + filter;
                    
            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                Foodloss newfoodloss = new Foodloss();
                newfoodloss.country = results.getString(1);
                newfoodloss.year = results.getString(2);
                newfoodloss.foodType = results.getString(3);
                newfoodloss.lossPercentage = results.getString(4);
                newfoodloss.foodStage = results.getString(5);
                newfoodloss.causeOfLoss = results.getString(6);
                newfoodloss.activity = results.getString(7);

                FoodLosses.add(newfoodloss);
            }

            statement.close();

            return FoodLosses;
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
            return null;
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }
    }

    public class AvgDifference {
        public String cpc_code1;
        public String cpc_code2;
        public String commodityName;
        public double comparison;
        public double comparisonMax;
        public double comparisonMin;
    }

    public ArrayList<AvgDifference> getAverageDifferences(String filter) {

        ArrayList<AvgDifference> AvgDifferenceList = new ArrayList<AvgDifference>();

        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT"  
            + "                 c1.cpc_code AS c1c, "
            + "                 c2.cpc_code AS c2c, "
            + "                 c2.commodity,"
            + "                 ABS((SELECT AVG(loss_percentage) FROM FoodLoss2 WHERE cpc_code = c1.cpc_code) - (SELECT AVG(loss_percentage) FROM FoodLoss2 WHERE cpc_code = c2.cpc_code)) AS sim,"
            + "                 ABS((SELECT MAX(loss_percentage) FROM FoodLoss2 WHERE cpc_code = c1.cpc_code) - (SELECT MAX(loss_percentage) FROM FoodLoss2 WHERE cpc_code = c2.cpc_code)) AS max,"
            + "                 ABS((SELECT MIN(loss_percentage) FROM FoodLoss2 WHERE cpc_code = c1.cpc_code) - (SELECT MIN(loss_percentage) FROM FoodLoss2 WHERE cpc_code = c2.cpc_code)) AS min"
            + "                FROM "
            + "                    Class AS c1, Class AS c2 "
            + filter;

            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                AvgDifference newAvgDifference = new AvgDifference();
                newAvgDifference.cpc_code1 = results.getString(1);
                newAvgDifference.cpc_code2 = results.getString(2);
                newAvgDifference.commodityName = results.getString(3);
                newAvgDifference.comparison = results.getDouble(4);
                newAvgDifference.comparisonMax = results.getDouble(5);
                newAvgDifference.comparisonMin = results.getDouble(6);

                AvgDifferenceList.add(newAvgDifference);
            }

            statement.close();

            return AvgDifferenceList;
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
            return null;
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }
    }

    public ArrayList<Foodloss> getFoodsByCountry(String country) {
        ArrayList<Foodloss> foods = new ArrayList<Foodloss>();

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC data base
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            // The Query
            String query = "SELECT commodity FROM food WHERE country = '" + country + "'";

            // Get Result
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                // Create a Movie Object
                Foodloss food = new Foodloss();

                food.country = results.getString("country");
                food.year = results.getString("year");
                food.foodType = results.getString("commodity");
                food.lossPercentage = results.getString("loss_percentage");
                food.foodStage = results.getString("food_supply_stage");
                food.causeOfLoss = results.getString("cause_of_loss");

                foods.add(food);
            }

            // Close the statement because we are done with it
            statement.close();
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }

        // Finally we return all of the movies
        return foods;
    }

    public class Commodity {
        public String cpc_code;
        public String commodity;
    }
    public ArrayList<Commodity> getCommodities() {
        ArrayList<Commodity> commodities = new ArrayList<Commodity>();

        Connection connection = null;

        try {

            connection = DriverManager.getConnection(JDBCConnection.DATABASE);

            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "SELECT DISTINCT cpc_code, commodity FROM Class ORDER BY commodity ASC";

            ResultSet results = statement.executeQuery(query);

            while (results.next()) {

                var commodity = new Commodity();
                commodity.commodity = results.getString("commodity");
                commodity.cpc_code = results.getString("cpc_code");

                commodities.add(commodity);

            }
            statement.close();

        } catch (SQLException e) {

            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return commodities;
    }
}