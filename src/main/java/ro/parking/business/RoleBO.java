package ro.parking.business;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import Util.BOException;
import Util.DAOException;
import ro.parking.datastructures.Role;
import ro.parking.repository.RoleRepository;

@Service
public class RoleBO {

	@Autowired
	private RoleRepository roleRepository;

	public RoleBO() {
	}

	public RoleRepository getRoleDAO() {
		return roleRepository;
	}

	public void setRoleDAO(RoleRepository roleRepository) {
		this.roleRepository = roleRepository;
	}

	@Transactional
	public void insertRole(String name, String description) throws BOException {
		Role role = new Role();
		role.setName(name);
		role.setDescription(description);
		roleRepository.insertRole(role);
	}

	@Transactional
	public void deleteRole(int roleId) throws DAOException {
		roleRepository.deleteRole(roleId);
	}

	@Transactional
	public List<Role> listAllRoles() {
		return roleRepository.listRoles();
	}

	@Transactional
	public void updateRole(int id, String name, String description) throws DAOException {
		Role role = new Role();
		role.setRole_id(id);
		role.setName(name);
		role.setDescription(description);
		roleRepository.updateRole(role);
	}

	@Transactional
	public Role getRoleById(int roleId) throws DAOException {
		return roleRepository.findRoleById(roleId);
	}
}