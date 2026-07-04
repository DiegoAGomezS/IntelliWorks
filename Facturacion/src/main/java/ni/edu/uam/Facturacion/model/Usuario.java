package ni.edu.uam.Facturacion.model;

import org.openxava.model.Identifiable;

import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name="usuario")
public class Usuario extends Identifiable {
    private String usuario;
    private String password;
}
