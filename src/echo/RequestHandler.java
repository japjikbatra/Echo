package echo;

import java.net.Socket;

public class RequestHandler extends Correspondent implements Runnable {
    protected boolean active; // response can set to false to terminate thread
    //private String request;

    public RequestHandler(Socket s) {
        super(s);
        active = true;
    }
    public RequestHandler() {
        super();
        active = true;
    }
    // override in a subclass:
    protected String response(String msg) throws Exception {
        return "echo: " + msg;
    }
    // any housekeeping can be done by an override of this:
    protected void shutDown() {
        if (Server.DEBUG) System.out.println("handler shutting down");
        active = false;
    }
    public void run() {
        while(active) {
            try {
                String request = receive();
                System.out.println("received: " + request);
                // receive request
                if(request.equals("quit")) {
                    //send("bye");
                    shutDown();
                    break;
                }
                //response(request);
                String msg = response(request);
                send(msg);
                System.out.println("sending: " + msg);
                Thread.sleep(100);
                // send response
                // sleep
            } catch(Exception e) {
                send(e.getMessage() + "... ending session");
                break;
            }
        }
        //  close
    }
}