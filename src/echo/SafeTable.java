package echo;

import java.util.HashMap;

public class SafeTable extends HashMap<String, String> {
    SafeTable(){
        super();
    }

    //@Override
    synchronized public String get(String request){
        if(this.get((Object)request)!=null){
            //System.out.println("Response in cache");
            return this.get((Object)request);
        }else{
            //System.out.println("Response not in cache");
            return null;
        }
    }

    @Override
    synchronized public String put(String request, String response){
        return this.putIfAbsent(request, response);
    }

}
