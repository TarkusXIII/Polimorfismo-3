package entities;

public abstract class TaxPayer {

	private String name;
	private Double anualInCome;

	public TaxPayer() {

	}

	public TaxPayer(String name, Double anualInCome) {
		super();
		this.name = name;
		this.anualInCome = anualInCome;
	}

	public abstract Double tax();
		

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getAnualInCome() {
		return anualInCome;
	}

	

}
