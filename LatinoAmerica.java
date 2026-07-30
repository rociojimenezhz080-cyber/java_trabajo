package persona;

public class LatinoAmerica extends Persona{
	String genero;
	int telefono;
	
	public LatinoAmerica() {
		super();
		this.genero = "";
		this.telefono = 0;
	}
	public LatinoAmerica(String nombre,String puesto,double sueldo,int edad,String genero,int telefono) {
		super(nombre,puesto,sueldo,edad);
		this.genero = "";
		this.telefono = 0;	
	}
	public String getGenero() {
		return genero;
	}
	public int getTelefono() {
		return telefono;
	}
	public void setGenero(String genero) {
		this.genero = genero;
	}
	public void setTelefono(int telefono) {
		this.telefono = telefono;
	}
	public void latam() {
		System.out.println("El empleado " + getNombre() + " ocupa el púesto laboral de  " + getPuesto() + " gana un salario de Q" + getSueldo() + " tiene " + getEdad() + " es del genero " + getGenero() + " y su numero telefonico es "+ getTelefono());
	}

} 
