package ro.parking.repository;

import java.util.List;

import Util.DAOException;
import ro.parking.datastructures.Lot;

public interface LotRepositoryInterface {

	public List<Lot> listLots();

	public int insertLot(Lot lot);

	public void deleteLot(int lotId) throws DAOException;

	public void updateLot(Lot lot) throws DAOException;

	public Lot findLotById(int lotId);

}
