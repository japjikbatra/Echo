package echo;

import java.net.Socket;

public class ProxyHandler extends RequestHandler {

    protected Correspondent peer;

    public ProxyHandler(Socket s) { super(s); }
    public ProxyHandler() { super(); }

    public void initPeer(String host, int port) {
        peer = new Correspondent();
        peer.requestConnection(host, port);
    }

    protected String response(String msg) throws Exception {
        // forward msg to peer
        // return peer's response
        System.out.println("Forwarding " + msg);
        peer.send(msg);
        String receivedMsg = peer.receive();
        System.out.println("Returning " + receivedMsg);
        return receivedMsg;
    }

    protected void shutDown(){
        peer.send("quit");
        super.shutDown();
    }
}
