package ni.edu.uam.Facturacion.model;


import lombok.Getter;
import lombok.Setter;
import org.openxava.model.Identifiable;

import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Getter
@Setter
@Table(name="departamento")
public class Departamento extends Identifiable {
    private String direccion;
    private String descripcion;
}
