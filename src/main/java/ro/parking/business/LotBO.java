package ro.parking.business;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import Util.BOException;
import Util.DAOException;
import ro.parking.datastructures.Lot;
import ro.parking.repository.LotRepository;

@Service
public class LotBO {

	@Autowired
	private LotRepository lotRepository;

	public LotRepository getLotRepository() {
		return lotRepository;
	}

	public void setLotRepository(LotRepository lotRepository) {
		this.lotRepository = lotRepository;
	}

	@Transactional
	public void insertLot(int size, boolean available) throws BOException {
		Lot lot = new Lot();

		lot.setSize(size);
		lot.setAvailable(available);

		lotRepository.insertLot(lot);
	}

	@Transactional
	public void deleteLot(int lotId) throws DAOException {
		lotRepository.deleteLot(lotId);
	}

	@Transactional
	public void updateLot(int size, boolean available) throws DAOException {
		Lot lot = new Lot();

		lot.setSize(size);
		lot.setAvailable(available);
		lotRepository.updateLot(lot);

	}

	@Transactional
	public List<Lot> listAllLots() {
		return lotRepository.listLots();
	}

	@Transactional
	public Lot getLotById(int lotId) {
		return lotRepository.findLotById(lotId);
	}

	@Transactional
	public boolean checkAvailability(int id) {
		Lot lot = lotRepository.findLotById(id);
		if (lot.isAvailable() == true) {
			return true;
		}
		return false;
	}

}
