package services.interfaces;

public interface ICRUD {
    <T> java.util.List<T> getAll(String nameQuery, Class<T> clazz);
    <T>void insert(T entity);
    <T>void update(T entity);
    <T>void delete(T entity);
    <T> T findById(Integer id, Class<T> clazz);
}
