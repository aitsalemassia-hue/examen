package ma.project.dao;

import java.util.List;

public interface IDao<T> {
	boolean creat (T objet);
	T findById(int id);
	List<T> findAll();
	boolean update(T objet);
	boolean delete (int id);

}
