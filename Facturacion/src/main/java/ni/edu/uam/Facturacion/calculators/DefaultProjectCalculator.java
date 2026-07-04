package ni.edu.uam.Facturacion.calculators;

import org.openxava.calculators.*;

import ni.edu.uam.Facturacion.model.*;

public class DefaultProjectCalculator implements ICalculator {

	
	public Object calculate() throws Exception {
		Project unique = Project.findUnique();
		return unique == null?null:unique.getId();
	}
	
	

}
