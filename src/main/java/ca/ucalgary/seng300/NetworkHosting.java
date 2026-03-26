package ca.ucalgary.seng300;

/**
 * Platform-level network stub per platform UML.
 * Internally delegates to the existing {@link NetworkStub}.
 */
public class NetworkHosting {
    private final NetworkStub delegate = new NetworkStub();

    public boolean connectToServer() {
        return delegate.connectToServer();
    }

    public void broadcastStateUpdate(GameState state) {
        delegate.broadcastStateUpdate(state);
    }

    public void disconnect() {
        delegate.disconnect();
    }
}

