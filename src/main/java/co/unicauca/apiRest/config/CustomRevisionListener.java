package co.unicauca.apiRest.config;
import org.hibernate.envers.RevisionListener;
import co.unicauca.apiRest.entities.audit.Revision;

public class CustomRevisionListener implements RevisionListener{

    public void newRevision(Object revisionEntity) {final Revision revision = (Revision) revisionEntity;}
}
