package ro.parking.repository;

import java.util.List;

import Util.DAOException;
import ro.parking.datastructures.Role;

public interface RoleRepositoryInterface {

	public List<Role> listRoles();

	public int insertRole(Role role);

	public void deleteRole(int roleId) throws DAOException;

	public void updateRole(Role role) throws DAOException;

	public Role findRoleById(int roleId) throws DAOException;

}
