package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername("root");
        dataSource.setPassword(System.getenv("DB_PASSWORD"));

        displayCategories(dataSource);

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Category ID to search for: ");
        int categoryID = scanner.nextInt();


        String sql = "SELECT CategoryID, ProductID, ProductName, UnitPrice, UnitsInStock FROM Products WHERE CategoryID = ?";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, categoryID);

            try (ResultSet resultSet = statement.executeQuery()) {
                int count = 0;
                while (resultSet.next()) {
                    displayProducts(resultSet);
                    count++;
                }
                System.out.println(count + " product(s) found!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public static void displayProducts(ResultSet resultSet) throws SQLException {
        System.out.println("+-----------+------------------------------+------------+---------------+");

        System.out.printf("| %-9s | %-28s | %-10s | %-13s |%n",
                "ProductID", "Product Name", "Unit Price", "Units In Stock");

        System.out.println("+-----------+------------------------------+------------+---------------+");

        while (resultSet.next()) {
            System.out.printf("| %-9d | %-28s | $%9.2f | %-13d |%n",
                    resultSet.getInt("ProductID"),
                    resultSet.getString("ProductName"),
                    resultSet.getBigDecimal("UnitPrice"),
                    resultSet.getInt("UnitsInStock"));
        }

        System.out.println("+-----------+------------------------------+------------+---------------+");

    }
    public static void displayCategories(DataSource dataSource) {
        String sql = "SELECT CategoryID, CategoryName FROM Categories";
        try (Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery()) {
        while (resultSet.next()) {
            int categoryID = resultSet.getInt("CategoryId");
            String categoryName = resultSet.getString("CategoryName");
            System.out.printf("%d) %s\n", categoryID, categoryName);
        }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
