package ni.edu.uam.Facturacion.model;


import lombok.Getter;
import lombok.Setter;
import ni.edu.uam.Facturacion.calculators.CalculatorNumeroFactura;
import org.openxava.annotations.DefaultValueCalculator;
import org.openxava.annotations.DescriptionsList;
import org.openxava.annotations.ZerosFilled;
import org.openxava.calculators.CurrentDateCalculator;
import org.openxava.model.Identifiable;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name="factura")
@Getter
@Setter
public class Factura extends Identifiable {

    @ZerosFilled
    @Column(length=5)
    @DefaultValueCalculator(CalculatorNumeroFactura.class)
    private String numeroFactura;

    @DefaultValueCalculator(CurrentDateCalculator.class)
    private LocalDate fecha;

    @ManyToOne (fetch = FetchType.LAZY)
    @DescriptionsList
    private Customer customer;


}
