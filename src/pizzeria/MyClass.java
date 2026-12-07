
package pizzeria;


public class MyClass {
    
    private String cajero = "Keith";
    private String cliente ="cliente";
    private int precio ;
    
   public MyClass () {}
   
   public MyClass ( String cajero, String cliente, int precio ) {
       this.cajero = cajero;
       this.cliente = cliente;
       this.precio = precio;
   }
    
    public String getCajero(){
        return cajero;
    }
    public void setCajero( String cajero ){
        this.cajero = cajero;
    }

    public String getCliente(){
        return cliente;
    }
    public void setCliente ( String cliente ){
        this.cliente = cliente;
    }   
    public Integer getPrecio() {
        return precio;
    }
    public void setPrecio (int precio) { 
        this.precio = precio;
    }
    
   public void especialidadyPrecio () {
       System.out.println("\n\nCajero:" + this.cajero +"\nCliente: " + this.cliente + "\nPrecio: $" + this.precio);
   }
    
    
    
    
}
