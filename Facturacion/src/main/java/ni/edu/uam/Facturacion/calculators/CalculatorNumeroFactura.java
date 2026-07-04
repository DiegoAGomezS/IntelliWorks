package ni.edu.uam.Facturacion.calculators;


import ni.edu.uam.Facturacion.Servicio.ServicioSecuencia;
import org.openxava.calculators.ICalculator;
import org.openxava.jpa.XPersistence;

import javax.persistence.LockModeType;

public class CalculatorNumeroFactura implements ICalculator {
    @Override
    public Object calculate() throws Exception {
        return ServicioSecuencia.getNumeroSecuencia("numerofactura");
    }
}
