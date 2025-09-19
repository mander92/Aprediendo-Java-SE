

public class Principal {


    public static void main(String[] args) {

        Perro toby = new Perro();
        Perro dientitos = new Perro();
        Perro Luna = new Perro("Luna", 7, "Labrador", "blanco");


        //toby.correr();
        //dientitos.correr();
        //toby.ladrar();
        //dientitos.ladrar();

        toby.setNombre("Toby");
        dientitos.setNombre("Nombre");
        toby.setEdad(7);

        System.out.println(toby.getNombre());
        System.out.println(toby.getEdad());
        System.out.println(Luna.getNombre());


    }



}
