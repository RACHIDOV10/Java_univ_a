package annotations;


import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

// L'annotation sera disponible à l'exécution via réflexion
@Retention(RetentionPolicy.RUNTIME)
public @interface Version {
    double value();
}