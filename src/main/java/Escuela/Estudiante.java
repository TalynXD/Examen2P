
package Escuela;

public class Estudiante {
    private String id, cedula, nombres, materia;
    private double nota1, nota2, promedio;

    public Estudiante() {
    }

    public Estudiante(String id, String cedula, String nombres, String materia, double nota1, double nota2, double promedio) {
        this.id = id;
        this.cedula = cedula;
        this.nombres = nombres;
        this.materia = materia;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.promedio = promedio;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) throws Exception {
        if(nota1<0){
        throw new Exception ("Nota no valida");
        }
        this.nota1 = nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) throws Exception {
        if(nota2<0){
        throw new Exception ("La nota no es valida");
        }
        this.nota2 = nota2;
    }



    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

   public void calcularPromedio(){
   promedio = (nota1+nota2)/2 ;
   
   }
    
    
    
}
