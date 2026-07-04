package ni.edu.uam.Facturacion.calculators;

import org.openxava.calculators.*;

import ni.edu.uam.Facturacion.model.*;

public class DefaultIssueStatusCalculator implements ICalculator {

	
	public Object calculate() throws Exception {
		IssueStatus theDefaultOne = IssueStatus.findTheDefaultOne();
		return theDefaultOne == null?null:theDefaultOne.getId();
	}
	
}
