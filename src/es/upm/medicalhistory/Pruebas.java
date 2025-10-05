package es.upm.medicalhistory;

public class Pruebas {
	public static void main(String[] args) {
	//	MedicalHistory rodrigo = new MedicalHistory(); //rodrigo es un objeto que es como un array pq apunta a una direccion de memoria de este array
		MedicalHistory rodrigo = new MedicalHistory("Rodrigo", "AB+", "13/12/1982");
	//	rodrigo.setName("Rodrigo");
	//	rodrigo.bloodType = "AB+";
	//	rodrigo.dob = "13/12/1982";
		
		
		boolean vivo = rodrigo.isAlive();
		System.out.println(vivo);
		rodrigo.hasDied("23/09/25");
		boolean aunVivo = rodrigo.isAlive();
		System.out.println(aunVivo);
		
		
	}
}

// los atributos de una clase suelen ser publicos o privados
/* los privados solo puedo acceder desde3 esa clase */