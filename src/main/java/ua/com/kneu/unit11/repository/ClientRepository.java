package ua.com.kneu.unit11.repository;

import ua.com.kneu.unit11.configuration.ConnectionToDB;
import ua.com.kneu.unit11.dao.ClientDao;
import ua.com.kneu.unit11.entity.Clients;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClientRepository extends ConnectionToDB implements ClientDao {

    Connection connection = null;

    public ClientRepository() {
        this.connection = getConnection();
    }

    @Override
    public void save(Clients clients) {
        CallableStatement cs = null;

        String sql = "{call saveNewClient(?,?)}";

        try {
            cs = connection.prepareCall(sql);
            cs.setString(1, clients.getUsername());
            cs.setString(2, clients.getPassword());
            cs.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if (cs != null) {
                try {
                    cs.close();
                } catch (SQLException e) {}
            }
        }

    }

    @Override
    public void update(Clients clients) {

    }

    @Override
    public void delete(Clients clients) {

    }

    @Override
    public List<Clients> getAll() {
        List<Clients> clients = new ArrayList<>();

        String sql = "{call getAllClient()}";

        CallableStatement cs = null;
        ResultSet rs =  null;
        try {
            cs = connection.prepareCall(sql);
            rs = cs.executeQuery();

            while (rs.next()) {
                Clients client = new Clients();
                client.setId(rs.getLong(1));
                client.setUsername(rs.getString(2));
                client.setPassword(rs.getString(3));

                clients.add(client);
            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {}
            }

            if (cs != null) {
                try {
                    cs.close();
                } catch (SQLException e) {}
            }
        }


        return clients;
    }

    @Override
    public Clients getById(Long id) {
        return null;
    }
}
