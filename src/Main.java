//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main
{
    public static void main(String[] args)
    {
        //Ejercicio 2 (no hay 1 xq era feo el ejercicio)
        Management manage = new Management();
        Person a = new Person("Juan Manuel", 42549245, 25);
        manage.list.put(a.getDni(), a);

        Person a2 = new Person("María López", 38451236, 30);
        manage.list.put(a2.getDni(), a2);

        Person a3 = new Person("Carlos Gómez", 41785623, 27);
        manage.list.put(a3.getDni(), a3);

        Person a4 = new Person("Lucía Fernández", 40321789, 22);
        manage.list.put(a4.getDni(), a4);

        Person a5 = new Person("Pedro Sánchez", 39214578, 35);
        manage.list.put(a5.getDni(), a5);

        Person a6 = new Person("Valentina Ruiz", 42658974, 29);
        manage.list.put(a6.getDni(), a6);

        Person a7 = new Person("Martín Torres", 41578963, 24);
        manage.list.put(a7.getDni(), a7);

        Person a8 = new Person("Camila Díaz", 43789456, 21);
        manage.list.put(a8.getDni(), a8);

        Person a9 = new Person("Diego Ramírez", 40236879, 33);
        manage.list.put(a9.getDni(), a9);

        Person a10 = new Person("Sofía Herrera", 41987564, 26);
        manage.list.put(a10.getDni(), a10);

        Person a11 = new Person("Nicolás Castro", 38874125, 28);
        manage.list.put(a11.getDni(), a11);

        Person a12 = new Person("Florencia Méndez", 43568214, 31);
        manage.list.put(a12.getDni(), a12);

        Person a13 = new Person("Tomás Aguilar", 41023587, 23);
        manage.list.put(a13.getDni(), a13);

        Person a14 = new Person("Julieta Morales", 41894563, 32);
        manage.list.put(a14.getDni(), a14);

        Person a15 = new Person("Agustín Rojas", 39784125, 27);
        manage.list.put(a15.getDni(), a15);

        manage.printOrdenado(manage);




    }
}