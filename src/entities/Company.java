package entities;

public class Company extends TaxPayer {

	private int numberOfEmployess;

	public Company() {

	}

	public Company(String name, Double anualInCome, int numberOfEmployess) {
		super(name, anualInCome);
		this.numberOfEmployess = numberOfEmployess;
	}

	@Override
	public Double tax() {
		if (numberOfEmployess > 10) {
			return getAnualInCome() * 0.14;
		} else {
			return getAnualInCome() * 0.16;
		}
	}

	public int getNumberOfEmployess() {
		return numberOfEmployess;
	}

	public void setNumberOfEmployess(int numberOfEmployess) {
		this.numberOfEmployess = numberOfEmployess;
	}

}
