package gm.tareas.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity //Determina a la clase como entidad y se comunica con la base de datos para crear su tabla
        // con columnas, correspondiente a cada atributo de la clase
@Data //Se generan automaticamente los GET Y SET de cada propiedad de la clase
@NoArgsConstructor //Constructor sin argumentos, requerido por JPA
@AllArgsConstructor //Constructor con todos los argumentos
@ToString //Se genera ToString() de forma automatica
public class Tarea {
    @Id //Marca el campo como Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY) //indica que el valor del ID se generará automaticamente
                                                        // y de forma incremental
    private Integer idTarea;
    private String nombreTarea;
    private String responsable;
    private String estatus;
}
