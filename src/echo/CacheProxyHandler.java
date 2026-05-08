package echo;

public class CacheProxyHandler extends ProxyHandler{
    private static SafeTable cache = new SafeTable();

    @Override
    protected String response(String msg) throws Exception {
        // forward msg to peer
        // return peer's response
        if(cache.get(msg)==null) {
            System.out.println("Response not found in cache.  Forwarding " + msg);
            peer.send(msg);
            String receivedMsg = peer.receive();
            System.out.println("Received: " + receivedMsg);
            cache.put(msg, receivedMsg);
            System.out.println("Putting message into cache");
            return receivedMsg;
        }else{
            System.out.println("Response found in cache: " + cache.get(msg));
            return cache.get(msg);
        }
    }
    @Override
    public void initPeer(String host, int port) {
        super.initPeer(host, port);
    }
}
