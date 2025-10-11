import java.text.DecimalFormat;

class Person implements Comparable<Person> {

    private String nombres;
    private String apellidos;
    private int edad;
    private float peso;

    public Person(String n, String a, int e, float p) {
        nombres = n;
        apellidos = a;
        edad = e;
        peso = p;
    }

    public String getNombres() {
        return nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public int getEdad() {
        return edad;
    }

    public float getPeso() {
        return peso;
    }

    public String toString() {
        return nombres+" "+apellidos+" : "+edad+", "+df.format(peso);
    }

    @Override
    public int compareTo(Person o) {
        // Manejar caso null
        if (o == null) {
            return 1;
        }

        // Extraer el primer apellido
        String[] misApellidos = this.apellidos.trim().split("\\s+");
        String[] otrosApellidos = o.apellidos.trim().split("\\s+");
        
        String miPrimerApellido = "";
        if (misApellidos.length > 0) {
            miPrimerApellido = misApellidos[0];
        }
        
        String otroPrimerApellido = "";
        if (otrosApellidos.length > 0) {
            otroPrimerApellido = otrosApellidos[0];
        }

        // Comparar apellidos (insensible a mayúsculas)
        int comparacionApellidos = miPrimerApellido.compareToIgnoreCase(otroPrimerApellido);

        if (comparacionApellidos < 0) {
            return -1;
        }
        if (comparacionApellidos > 0) {
            return 1;
        }

        // Si los apellidos son iguales, comparar por nombre
        int comparacionNombres = this.nombres.trim().compareToIgnoreCase(o.nombres.trim());
        if (comparacionNombres < 0) {
            return -1;
        }
        if (comparacionNombres > 0) {
            return 1;
        }

        return 0;
    }  
    
    private static final DecimalFormat df = new DecimalFormat();
    {
        df.setMaximumFractionDigits(2);
    }

}