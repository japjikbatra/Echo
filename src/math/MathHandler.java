package math;

import echo.Correspondent;
import echo.RequestHandler;
import echo.Server;

import java.net.Socket;
import java.util.Scanner;

public class MathHandler extends RequestHandler {
    protected boolean active; // response can set to false to terminate thread
    public MathHandler(Socket s) {
        super(s);
        active = true;
    }
    public MathHandler() {
        super();
        active = true;
    }

    // override in a subclass:
    protected String response(String msg) throws Exception {
        //WHAT IF YOU HAVE MORE NUMBERS????
        try {
            String s = msg.toLowerCase();
            String[] parts = s.split(" ");
            double result = Double.parseDouble(parts[1]);
            if(parts.length==2){
                throw new Exception();
            }
            for (int i = 2; i < parts.length; i++) {
                double num = Double.parseDouble(parts[i]);
                //double z = Double.parseDouble(parts[3]);
                if (parts[0].equals("add")) {
                    result = result + num;
                } else if (parts[0].equals("mul")) {
                    result = result * num;
                } else if (parts[0].equals("sub")) {
                    result = result - num;
                } else if (parts[0].equals("divide")) {
                    result = result / num;
                }
            }
            return Double.toString(result);
        }catch(Exception e){
            return "Invalid input.";
        }
    }
    // any housekeeping can be done by an override of this:
    protected void shutDown() {
        if (Server.DEBUG) System.out.println("handler shutting down");
        active = false;
    }
}
