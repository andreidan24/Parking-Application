package ro.parking.repository;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

import org.springframework.stereotype.Repository;

import Util.DAOException;
import ro.parking.datastructures.User;

@Repository
public class UserRepository implements UserRepositoryInterface {

	@PersistenceContext
	EntityManager em;

	@Override
	public List<User> listUsers() {
		return em.createQuery("FROM User", User.class).getResultList();

	}

	@Override
	public int insertUser(User user) {
		em.persist(user);
		em.flush();
		return user.getId();
	}

	@Override
	public void deleteUser(int userId) throws DAOException {

		User user = em.find(User.class, userId);
		if (user != null) {
			em.remove(user);
		} else {
			throw new DAOException("User with id : " + userId + " not found");
		}
	}

	@Override
	public void updateUser(User user) throws DAOException {
		int userId = user.getId();

		User foundUser = em.find(User.class, userId);
		if (foundUser != null) {
			foundUser.setFirstName(user.getFirstName());
			foundUser.setLastName(user.getLastName());
			foundUser.setUserName(user.getUserName());
			foundUser.setGender(user.getGender());
			em.merge(foundUser);
		} else {
			throw new DAOException("User not found [id " + userId + "]");
		}
		em.merge(user);
	}

	@Override
	public User findUserById(int userId) {

		User user = em.find(User.class, userId);
		return user;
	}

	@Override
	public User findUserbyUsername(String username) {

		TypedQuery<User> query = em.createQuery("FROM User u WHERE u.userName = :username", User.class);
		query.setParameter("username", username);

		return query.getSingleResult();
	}
}