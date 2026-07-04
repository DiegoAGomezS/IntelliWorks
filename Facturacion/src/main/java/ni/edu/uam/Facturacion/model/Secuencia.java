package ni.edu.uam.Facturacion.model;

import com.mchange.v1.identicator.Identicator;
import lombok.Getter;
import lombok.Setter;
import org.openxava.model.Identifiable;

import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Getter
@Setter
@Table(name="Secuencia")
public class Secuencia extends Identifiable {
    private String nombre;
    private String valorInicial;
    private String valorActual;

}
