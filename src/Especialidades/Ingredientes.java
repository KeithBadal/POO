
package Especialidades;


public class Ingredientes {
    String nombre;
    String ingredientes;

    public Ingredientes(String nombre) {
        this.nombre = nombre;
        asignarIngredientes(); 
    }

    public void asignarIngredientes() {
        switch (this.nombre.toLowerCase()) {
            case "peperoni":
                this.ingredientes = "Queso mozzarella, salsa de tomate y peperoni";
                break;

            case "hawaiana":
                this.ingredientes = "Queso mozzarella, jamon, pina y salsa de tomate";
                break;

            case "mexicana":
                this.ingredientes = "Queso mozzarella, chorizo, frijoles, jalapeno y cebolla";
                break;

            case "cuatro quesos":
                this.ingredientes = "Mozzarella, parmesano, gorgonzola y queso de cabra";
                break;

            default:
                this.ingredientes = "Ingredientes no registrados para esta especialidad";
                break;
        }
    }

    public void mostrarEspecialidad() {
        System.out.println("Especialidad: " + this.nombre + "\n" +
                           "Ingredientes: " + this.ingredientes + "\n");
    }
}


