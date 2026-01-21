package app.server;

public class ServerDemo {

    private static final int PORT = 8081;

    public static void main(String[] args) {
        Server.start(PORT);
    }
}
