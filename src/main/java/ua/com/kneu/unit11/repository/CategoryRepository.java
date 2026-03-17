package ua.com.kneu.unit11.repository;

import ua.com.kneu.unit11.configuration.ConnectionToDB;
import ua.com.kneu.unit11.dao.CategoryDao;
import ua.com.kneu.unit11.entity.Category;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CategoryRepository extends ConnectionToDB implements CategoryDao {

    Connection connection;

    public CategoryRepository() {
        this.connection = getConnection();
    }

    @Override
    public void save(Category category) {

        String query = "INSERT INTO `categories` (`name`, `description`, `image`) VALUES ('"
                +category.getName()+ "', '"
                +category.getDescription()+"', '"
                +category.getImage()+"')";


        Statement statement = null;
        try {
            statement = connection.createStatement();
            statement.execute(query);

            statement.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException e) {}
            }
        }
    }

    @Override
    public void update(Category category) {

    }

    @Override
    public void delete(Category category) {

    }

    @Override
    public List<Category> getAll() {

        List<Category> categories = new ArrayList<>();

        String query = "SELECT * FROM `categories`";
        Statement statement = null;

        ResultSet resultSet = null;
        try {
            statement = connection.createStatement();

            resultSet = statement.executeQuery(query);

            while (resultSet.next()) {
                Category category = new Category();
                category.setId(resultSet.getLong("id"));
                category.setName(resultSet.getString("name"));
                category.setDescription(resultSet.getString("description"));
                category.setImage(resultSet.getString("image"));

                categories.add(category);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if (resultSet != null) {
                try {
                    resultSet.close();
                } catch (SQLException e) {}
            }
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException e) {}
            }
        }

        return categories;
    }

    @Override
    public Category getById(Long id) {
        Category category = new Category();

        String query = "SELECT * FROM `categories` where id = "+id+"";
        Statement statement = null;
        ResultSet resultSet = null;
        try {
            statement = connection.createStatement();
            resultSet = statement.executeQuery(query);

            while (resultSet.next()) {
                category.setId(resultSet.getLong("id"));
                category.setName(resultSet.getString("name"));
                category.setDescription(resultSet.getString("description"));
                category.setImage(resultSet.getString("image"));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if (resultSet != null) {
                try {
                    resultSet.close();
                } catch (SQLException e) {}
            }
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException e) {}
            }
        }

        return category;
    }
}
