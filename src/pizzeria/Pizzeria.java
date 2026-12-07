
package pizzeria;

import Especialidades.Ingredientes; 

public class Pizzeria {

    public static void main(String[] args) {
        MyClass myClass = new MyClass("Keith", "Cliente1", 99);
        myClass.especialidadyPrecio();
        
        Ingredientes pizza = new Ingredientes("cuatro quesos");
        pizza.mostrarEspecialidad();

        MyClass otraClase = new MyClass("Keith", "Cliente2", 169);
        otraClase.especialidadyPrecio();

        Ingredientes otraPizza = new Ingredientes("hawaiana");
        otraPizza.mostrarEspecialidad();
    }
}
