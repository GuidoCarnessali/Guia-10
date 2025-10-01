import com.sun.source.tree.Tree;

import java.util.*;

public class Management {

    HashMap<Integer, Person> list = new HashMap<>();

    public void addPerson (Person x)
    {
        list.put(x.getDni(), x);
    }

    public void deletePerson(Person x)
    {
        list.remove(x.getDni());
    }

    public void modifyPerson (Person x)
    {
        Scanner scan = new Scanner(System.in);
        Character flag = 's';
        int opcion = 0;

        while (flag == 's')
        {
            System.out.println("1. Modificar nombre. ");
            System.out.println("2. Modificar DNI. ");
            System.out.println("3. Modificar edad. ");
            opcion = scan.nextInt();
            scan.nextLine();

            switch (opcion)
            {
                case 1:

                    System.out.println("Ingrese el nuevo nombre: ");
                    x.setNombre(scan.nextLine());
                    System.out.println("Nombre modificado. ");


                    break;

                case 2:

                    System.out.println("Ingrese el nuevo DNI: ");
                    x.setDni(scan.nextInt());
                    System.out.println("DNI modifcado. ");


                    break;

                case 3:

                    System.out.println("Ingrese la nueva edad: ");
                    x.setAge(scan.nextInt());
                    System.out.println("Edad modificada. ");

                    break;

            }

            System.out.println("Desea modificar otro campo?: ");
            flag = scan.next().charAt(0);

        }
    }

    public void addNewPerson ()
    {
        Scanner scan = new Scanner(System.in);
        Person x = new Person();

        System.out.println("Ingrese un nombre: ");
        x.setNombre(scan.nextLine());
        System.out.println("Ingrese un dni: ");
        x.setDni(scan.nextInt());
        System.out.println("Ingrese una edad: ");
        x.setAge(scan.nextInt());

        list.put(x.getDni(), x);
    }

    public void addNewList (List<Person> x)
    {
        for (Person p : x)
        {
            list.put(p.getDni(), p);
        }
    }

    public TreeMap<Integer,Person> ordenarList ()
    {
        TreeMap<Integer, Person> treeList = new TreeMap<>();

        treeList.putAll(list);

        return treeList;

    }

    public void printOrdenado (Management x)
    {
        TreeMap<Integer, Person> ordenado = ordenarList();

        for(Map.Entry<Integer, Person> entrada : ordenado.entrySet())
        {
            System.out.println(entrada.getValue().toString());
        }
    }
}
