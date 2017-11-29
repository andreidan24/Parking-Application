package ro.parking.repository;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;

import Util.DAOException;
import ro.parking.datastructures.Role;

@Repository
public class RoleRepository implements RoleRepositoryInterface {

	@PersistenceContext
	private EntityManager em;

	@Override
	public List<Role> listRoles() {

		return em.createQuery("FROM Role", Role.class).getResultList();
	}

	@Override
	public int insertRole(Role role) {
		em.persist(role);
		em.flush();
		return role.getRole_id();
	}

	@Override
	public void deleteRole(int roleId) throws DAOException {

		Role role = em.find(Role.class, roleId);
		if (role != null) {
			em.remove(role);
		} else {
			throw new DAOException("Role not found [id" + roleId + "]");
		}
	}

	@Override
	public void updateRole(Role role) throws DAOException {

		int roleId = role.getRole_id();

		Role foundRole = em.find(Role.class, roleId);
		if (foundRole != null) {
			em.merge(foundRole);
		} else {
			throw new DAOException(("Role not found [id" + roleId + "]"));
		}
		em.merge(role);

	}

	@Override
	public Role findRoleById(int roleId) throws DAOException {

		Role role = em.find(Role.class, roleId);

		return role;
	}
}