package ro.parking.repository;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;

import Util.DAOException;
import ro.parking.datastructures.Lot;

@Repository
public class LotRepository implements LotRepositoryInterface {
	@PersistenceContext
	EntityManager em;

	@Override
	public List<Lot> listLots() {
		return em.createQuery("FROM Lot", Lot.class).getResultList();
	}

	@Override
	public int insertLot(Lot lot) {
		em.persist(lot);
		em.flush();
		return lot.getLot_id();
	}

	@Override
	public void deleteLot(int lotId) throws DAOException {
		Lot lot = em.find(Lot.class, lotId);
		if (lot != null) {
			em.remove(lot);
		} else {
			throw new DAOException("Lot with id : " + lotId + "not found");
		}
	}

	@Override
	public void updateLot(Lot lot) throws DAOException {

		int lotId = lot.getLot_id();

		Lot foundLot = em.find(Lot.class, lotId);
		if (foundLot != null) {
			foundLot.setSize(lot.getSize());
			em.merge(foundLot);
		} else {
			throw new DAOException("Lot not found [id " + lotId + "]");
		}
		em.merge(lot);
	}

	@Override
	public Lot findLotById(int lotId) {
		Lot lot = em.find(Lot.class, lotId);
		return lot;
	}

}
