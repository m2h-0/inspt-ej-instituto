package instituto.Conections;

public class BD {

    // Acción conectar se hace una sola vez, por eso no se crea objeto BD (y se hace estático)
    public static void conectarBDArchivo(String nomArc) {
        BDArchivos bda = new BDArchivos(nomArc);
        bda.inicializarBD();
    }
}
