package singleton;

public class Connection {

    private static Connection instance;

    private Connection() {
    }

    public static Connection getConnection(){
        if (instance==null){
            synchronized (Connection.class) {
                if (instance == null) {
                    instance = new Connection();
                    return instance;
                }
            }
        }

        return instance;

    }
}
