package Microsoft_Easy;

public class DefangingIP {

    public static String defangingIPAddress(String ip){
        return ip.replace(".", "[.]");
    }
    public static void main(String[] args) {
        String ip = "1.1.1.1";
        System.out.println(defangingIPAddress(ip));
    }
}
