package echo;

public class SecurityProxyHandler extends ProxyHandler{
    private static SafeTable userTable = new SafeTable();
    private boolean loggedIn;
    private int loginAttempts = 3;
    @Override
    protected String response(String msg) throws Exception {
        // forward msg to peer
        // return peer's response
        try {
            String[] words = msg.split(" ");
            if (words[0].equals("new")) {
                userTable.put(words[1], words[2]);
                return "New account made. Please login.";
            } else if (words[0].equals("login")) {
                if(userTable.get(words[1])!=null && userTable.get(words[1]).equals(words[2])){
                    loggedIn=true;
                    return "Login successful";
                }
                loginAttempts--;
                if (loginAttempts <= 0) {
                    shutDown();
                    peer.close();
                    return "quit";
                }
                return "Login Failed. Attempts left: " + loginAttempts;
            } else {
                if(loggedIn==true){
                    System.out.println("Forwarding " + msg);
                    peer.send(msg);
                    String receivedMsg = peer.receive();
                    System.out.println("Returning " + receivedMsg);
                    return receivedMsg;
                }else {
                    //shutDown();
                    return "You must login first or create a new account";
                }
            }
        }catch (Exception e){
            System.out.println("Invalid input.");
        }
        return "Login Failed.  Please try again.";
    }

    @Override
    protected void shutDown() {
        super.shutDown();
        active = false;
    }
}
