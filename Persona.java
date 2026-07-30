package persona;

public class Persona {
	String nombre;
	String puesto;
	double sueldo;
	int edad;
	
	public Persona() {
		this.nombre = "";
		this.puesto = "" ;
		this.sueldo = 0.0;
		this.edad = 0;	
	}
	
	public Persona(String nombre,String puesto,double sueldo,int edad ) {
		this.nombre = nombre;
		this.puesto = puesto;
		this.sueldo = sueldo;
		this.edad = edad;
	}
	
	public String getNombre() {
		return nombre;
	}
	public String getPuesto() {
		return puesto;
	}
	public double getSueldo() {
		return sueldo;
	}
	public int getEdad() {
		return edad;
	}
	public void setNombre (String nombre) {
		this.nombre = nombre; 
	}
	public void setPuesto(String puesto) {
		this.puesto = puesto;
	}
	public void setSaueldo(double sueldo) {
		this.sueldo = sueldo;
	}
	public void setEdad(int edad) {
		this.edad = edad;
	}
	public void person() {
		System.out.println("Empleado (a) " + getNombre() + " su puesto es de: " + getPuesto() + " gana un salario de Q" + getSueldo() + " tiene la edad de " + getEdad());
	}

}
