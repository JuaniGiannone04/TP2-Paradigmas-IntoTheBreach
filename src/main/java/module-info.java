module edu.fiuba.algo3 {
    requires javafx.controls;
    requires json.simple;
    requires javafx.graphics;
    requires java.desktop;
    requires javafx.base;
    exports edu.fiuba.algo3;
    exports edu.fiuba.algo3.vistas;

    exports edu.fiuba.algo3.modelo;
    opens edu.fiuba.algo3.modelo to org.mockito;

    exports edu.fiuba.algo3.modelo.ubicacion;
    opens edu.fiuba.algo3.modelo.ubicacion to org.mockito;

    exports edu.fiuba.algo3.modelo.unidad;
    opens edu.fiuba.algo3.modelo.unidad to org.mockito;

    exports edu.fiuba.algo3.modelo.terreno;
    opens edu.fiuba.algo3.modelo.terreno to org.mockito;

    exports edu.fiuba.algo3.modelo.arma;
    opens edu.fiuba.algo3.modelo.arma to org.mockito;
    exports edu.fiuba.algo3.modelo.turno;
    opens edu.fiuba.algo3.modelo.turno to org.mockito;
    exports edu.fiuba.algo3.modelo.IA;
    opens edu.fiuba.algo3.modelo.IA to org.mockito;
}