
package Escuela;

import org.bson.Document;

public class EstudianteControlador {
    EstudianteDAO dao = new EstudianteDAO();

    public void insertar(String cedula, String nombres, String materia, double nota1, double nota2, double promedio) {
        dao.insertar(cedula, nombres, materia, nota1, nota2, promedio);
    }

    public Iterable<Document> listar() {
        return dao.listar();
    }

    public void actualizar(String id, String cedula, String nombres, String materia, double nota1, double nota2, double promedio) {
        dao.actualizar(id, cedula, nombres, materia, nota1, nota2, promedio);
    }

    public void eliminar(String id) {
        dao.eliminar(id);
    }
}
