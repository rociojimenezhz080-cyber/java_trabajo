package persona;

public class Empleado2 extends Persona{
	String lugar;
	int id;
	
	public Empleado2() {
		super();
		this.lugar = "";
		this.id = 0;
	}
	public Empleado2(String nombre,String puesto,double sueldo,int edad,String lugar,int id) {
		super(nombre,puesto,sueldo,edad);
		this.lugar = "";
		this.id = 0;	
	}
	public String getLugar() {
		return lugar;
	}
	public int getId() {
		return id;
	}
	public void setLugar(String lugar) {
		this.lugar = lugar;
	}
	public void setId(int id) {
		this.id = id;
	}
	public void emple() {
		System.out.println( getId ()+ "El empleado " + getNombre() + " ocupa el púesto laboral de  " + getPuesto() + " gana un salario de Q" + getSueldo() + " tiene " + getEdad() + " es originario del departamento de " + getLugar());
	}


}
