package ni.edu.uam.Facturacion.model;

import javax.persistence.*;
import lombok.*;
import org.openxava.annotations.ListProperties;

import java.util.Collection;


@Entity
@Table(name = "cliente")
@Getter @Setter
public class Customer extends Nameable {

    private String nombre;
    private String apellido;
    @ElementCollection
    @ListProperties("direccion,indicaciones, departamento.nombre, municipio.nombre")
    private Collection<Direccion> direcciones;
    private String telefono;

}
