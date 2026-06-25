public class Config {

    private static Config instance;

    private String nomeSistema;

    private Config() {
        this.nomeSistema = "Sistema Biblioteca";
    }

    public static Config getInstance() {
        if (instance == null) {
            instance = new Config();
        }
        return instance;
    }

    public String getNomeSistema() {
        return nomeSistema;
    }
}