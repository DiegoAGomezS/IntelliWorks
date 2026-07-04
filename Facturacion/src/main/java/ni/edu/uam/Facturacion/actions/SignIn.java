package ni.edu.uam.Facturacion.actions;

import com.openxava.naviox.actions.ForwardToOriginalURIBaseAction;

import ni.edu.uam.Facturacion.model.Usuario;
import org.openxava.jpa.XPersistence;
import org.openxava.util.*;

import com.openxava.naviox.impl.*;

import javax.persistence.Query;


public class SignIn extends ForwardToOriginalURIBaseAction {
    public void execute() throws Exception {
        SignInHelper.initRequest(getRequest(), getView());
        if (getErrors().contains()) return;
        String userName = getView().getValueString("user");
        String password = getView().getValueString("password");
        if (Is.emptyString(userName, password)) {
            addError("unauthorized_user");
            return;
        }
        Query q = XPersistence.getManager()
                .createQuery("select e from Usuario e" +
                        "where upper(e.usuario) = :usuario" +
                        "and upper(e.password) = :password");
        q.setParameter("usuario", userName.toUpperCase());
        q.setParameter("password", password.toUpperCase());
        Usuario usuario = (Usuario) q.getSingleResult();
        if (usuario == null) {
            addError("unauthorized_user");
            return;
        }
        // SignInHelper.signIn(getRequest(), userName);
        getView().reset();
        getContext().resetAllModulesExceptCurrent(getRequest());
        forwardToOriginalURI();
    }
}
