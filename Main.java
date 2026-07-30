package persona;

public class Main {

	public static void main(String[] args) {
		LatinoAmerica empleado1 = new LatinoAmerica("Juan","Gerente",8200.56,45,"masculino",34256789);
		empleado1.latam();
		
		System.out.println("-------------------------------------------------");
		
		Empleado2 empleado = new Empleado2("Matilda","Contador",5000.32,34,"Baja Verapaz", 1);
		empleado.emple();
		
		System.out.println("-------------------------------------------------");
		

	}

}
