public class Person {

    private String nombre;
    private int dni;
    private int age;

    public Person(String nombre, int dni, int age) {
        this.nombre = nombre;
        this.dni = dni;
        this.age = age;
    }

    public Person() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDni() {
        return dni;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }


    @Override
    public String toString() {
        return "-----------" + "\n" +
                "Nombre: " + nombre + "\n" +
                "Dni: " + dni + "\n" +
                "Edad: " + age;
    }
}


