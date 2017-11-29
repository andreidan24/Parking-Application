package ro.parking.datastructures;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "lots")
public class Lot {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "lot_id")
	private int lot_id;

	@Column(name = "size")
	private int size;

	@Column(name = "available")
	private boolean available;

	public int getLot_id() {
		return lot_id;
	}

	public void setLot_id(int lot_id) {
		this.lot_id = lot_id;
	}

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}

	public boolean isAvailable() {
		return available;
	}

	public void setAvailable(boolean available) {
		this.available = available;
	}

}
