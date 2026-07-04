package ni.edu.uam.Facturacion.model;


import lombok.Getter;
import lombok.Setter;
import org.openxava.annotations.DescriptionsList;
import org.openxava.model.Identifiable;

import javax.persistence.Embeddable;
import javax.persistence.FetchType;
import javax.persistence.ManyToOne;

@Embeddable
@Getter
@Setter
public class Direccion {
    private String direccion;
    private String indicaciones;
    @ManyToOne(fetch = FetchType.EAGER)
    @DescriptionsList
    private Departamento departamento;
    @ManyToOne(fetch = FetchType.EAGER)
    @DescriptionsList(
            depends = "departamento",
            condition = "${departamento}$ = ?"
    )
    private Municipio municipio;
}
