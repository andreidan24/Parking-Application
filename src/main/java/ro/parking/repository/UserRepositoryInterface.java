package ro.parking.repository;

import java.util.List;

import Util.DAOException;
import ro.parking.datastructures.User;

public interface UserRepositoryInterface {

	public List<User> listUsers();

	public int insertUser(User user);

	public void deleteUser(int userId) throws DAOException;

	public void updateUser(User user) throws DAOException;

	public User findUserById(int userId);

	public User findUserbyUsername(String username);
}
