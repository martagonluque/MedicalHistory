package es.upm.medicalhistory;

import java.time.LocalDate;
import java.util.List;

public class MedicalHistory {
	
	private String name;
	private String dob;
	private String bloodType;
	private boolean alive;
	private String dod;
	private List<Disesase> diseases; //list es una intefaz
	
	public List<Disesase> getDiseases(){
		return diseases;
	}
	
	public void addDisease(Disesase disease) {
		this.diseases.add(disease);
	}
	
	public boolean hasDisease(Disesase disease) {
		//Si la lista de enfermedades la contiene, devuelve true
		//Si no,decolcver fales
	}
	
	//este metodo no tiene retorno pq devuelve un objeto de la clase es el constructor
	MedicalHistory(){
		this.alive = true;
		this.diseases = new ArrayList<Disesase>();
	}
	// un metodo es una caja que hace un trabajo
	//todo metodo se ejecuta siempre sobre un objeto
	
	
	
	boolean isAlive() {
		return alive;
	}
	
	public MedicalHistory(String name, String dob, String bloodType) {
		super();
		this.name = name;
		this.dob = dob;
		this.bloodType = bloodType;
		this.alive = true;
	}
	void hasDied(String dod) {
		 this.dod = dod; // this es para acceder a los atributos. == "mi.dod=dod;"
		 this.alive = false;
	} //este metodo sustituiria a los dos set de dod y alive pq ya lo esta cambiando aqui

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDob() {
		return dob;
	}

	public String getBloodType() {
		return bloodType;
	}

	public void setDod(String dod) {
		this.dod = dod;
	}
	
	
	
}
