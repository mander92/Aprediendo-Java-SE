public class Perro {

    // ATRIBUTOS O PROPIEDADES
    private String nombre;
    private int edad;
    private String raza;
    private String color;

    //CONTRUCTOR
    //UNA CLASE SIEMPRE TIENE CONTRUCTOR
    // Cuando en una clase no defines un contructor explicitamente. Dicha clase tiene un contructor vacio.
    public Perro() {

    }

    public Perro(String nombre, int edad, String raza, String color) {
        this.nombre = nombre;
        this.edad = edad;
        this.raza = raza;
        this.color = color;
    }

    //GETTERS Y SETTERS

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }


    // METODOS PROPIOS

    public void correr(){
        //Implementacion del metodo: defnir programaticamente lo que es el metodo
       // System.out.println("Perro corriendo");
        System.out.println(this.nombre + " esta corriendo");
    }

    public void ladrar(){
        System.out.println(this.nombre + " esta ladrando");
    }









    // SOBREESCRITUTA ETC..










}
