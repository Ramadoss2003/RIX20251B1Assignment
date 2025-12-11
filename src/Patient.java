
public class Patient {
	private int id;
	private String name;
	private String disease;
	private double bill;
	
	public Patient(int id, String name, String disease, double bill) {
		super();
		this.id = id;
		this.name = name;
		this.disease = disease;
		this.bill = bill;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDisease() {
		return disease;
	}

	public void setDisease(String disease) {
		this.disease = disease;
	}

	public double getBill() {
		return bill;
	}

	public void setBill(double bill) {
		this.bill = bill;
	}

	@Override
	public String toString() {
		return "Patient [id=" + id + ", name=" + name + ", disease=" + disease + ", bill=" + bill + "]";
	}
	
}
