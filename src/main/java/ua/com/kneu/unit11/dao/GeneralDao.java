package ua.com.kneu.unit11.dao;

import java.util.List;

public interface GeneralDao<T> {

    void save(T t);
    void update(T t);
    void delete(T t);
    List<T> getAll();
    T getById(Long id);

}
