package com.restAPI.departmentAPI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;

/**
 * JDBC Demo Service for Employee database operations
 * 
 * Steps:
 * Step 1: Load the Driver And Establishing a Connection (handled by Spring DataSource)
 * Step 2: Create a statement using connection object
 * Step 3: Execute the query or update query (execute(), executeUpdate(), executeQuery())
 * Step 4: Process the ResultSet object
 * Step 5: Close the connection (handled by try-with-resources)
 */
@Service
public class JDBCDemo {
    
    private static final Logger logger = LoggerFactory.getLogger(JDBCDemo.class);
    
    @Autowired
    private DataSource dataSource;
    
    /**
     * Insert employee record into database
     */
    public void insertEmployee(int id, String name, String city) {
        String sql = "INSERT INTO emp (id, name, city) VALUES (?, ?, ?)";
        
        try (Connection con = dataSource.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            
            pst.setInt(1, id);
            pst.setString(2, name);
            pst.setString(3, city);
            
            int rowsInserted = pst.executeUpdate();
            logger.info("Inserted {} row(s) successfully", rowsInserted);
            
        } catch (Exception e) {
            logger.error("Error inserting employee: ", e);
        }
    }
    
    /**
     * Update employee city by id
     */
    public void updateEmployee(int id, String newCity) {
        String sql = "UPDATE emp SET city = ? WHERE id = ?";
        
        try (Connection con = dataSource.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            
            pst.setString(1, newCity);
            pst.setInt(2, id);
            
            int rowsUpdated = pst.executeUpdate();
            logger.info("Updated {} row(s) successfully", rowsUpdated);
            
        } catch (Exception e) {
            logger.error("Error updating employee: ", e);
        }
    }
    
    /**
     * Retrieve and display all employees
     */
    public void selectAllEmployees() {
        String sql = "SELECT * FROM emp";
        
        try (Connection con = dataSource.getConnection();
             Statement st = con.createStatement();
             ResultSet result = st.executeQuery(sql)) {
            
            int count = 0;
            logger.info("========== Employee Records ==========");
            
            while (result.next()) {
                int id = result.getInt(1);
                String name = result.getString(2);
                String city = result.getString(3);
                
                String output = "Employee #%d: ID=%d, Name=%s, City=%s";
                logger.info(String.format(output, ++count, id, name, city));
            }
            
            logger.info("Total employees: {}", count);
            logger.info("=====================================");
            
        } catch (Exception e) {
            logger.error("Error retrieving employees: ", e);
        }
    }
    
    /**
     * Retrieve employee by id
     */
    public void selectEmployeeById(int employeeId) {
        String sql = "SELECT * FROM emp WHERE id = ?";
        
        try (Connection con = dataSource.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            
            pst.setInt(1, employeeId);
            
            try (ResultSet result = pst.executeQuery()) {
                if (result.next()) {
                    int id = result.getInt(1);
                    String name = result.getString(2);
                    String city = result.getString(3);
                    
                    logger.info("Found: ID={}, Name={}, City={}", id, name, city);
                } else {
                    logger.warn("Employee with ID {} not found", employeeId);
                }
            }
            
        } catch (Exception e) {
            logger.error("Error retrieving employee by id: ", e);
        }
    }
    
    /**
     * Delete employee by id
     */
    public void deleteEmployee(int employeeId) {
        String sql = "DELETE FROM emp WHERE id = ?";
        
        try (Connection con = dataSource.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            
            pst.setInt(1, employeeId);
            
            int rowsDeleted = pst.executeUpdate();
            logger.info("Deleted {} row(s) successfully", rowsDeleted);
            
        } catch (Exception e) {
            logger.error("Error deleting employee: ", e);
        }
    }
}
