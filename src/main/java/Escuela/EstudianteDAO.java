
package Escuela;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.bson.types.ObjectId;
public class EstudianteDAO {
     private MongoCollection<Document> coleccion;

    public EstudianteDAO() {
        MongoDatabase db = ConexionMongo.getDatabase();
        coleccion = db.getCollection("Estudiantes");
    }

    public void insertar(String cedula, String nombres, String materia, double nota1, double nota2, double promedio) {
        Document doc = new Document("cedula", cedula)
                .append("nombres", nombres)
                .append("materia", materia)
                .append("nota1", nota1)
                .append("nota2", nota2)
                .append("promedio", promedio);

        coleccion.insertOne(doc);
    }

    public Iterable<Document> listar() {
        return coleccion.find();
    }

    public void actualizar(String id, String cedula, String nombres, String materia, double nota1, double nota2, double promedio) {
        coleccion.updateOne(
                new Document("_id", new ObjectId(id)),
                new Document("$set", new Document("cedula", cedula)
                        .append("nombres", nombres)
                        .append("materia", materia)
                        .append("nota1", nota1)
                        .append("nota2", nota2)
                        .append("promedio", promedio))
        );
    }

    public void eliminar(String id) {
        coleccion.deleteOne(new Document("_id", new ObjectId(id)));
    }
}
