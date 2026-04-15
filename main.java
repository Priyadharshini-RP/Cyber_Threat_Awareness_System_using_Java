import java.util.Scanner; 
class Threat { 
private String type; 
private String message; 
Threat(String t, String m) { 
type = t; 
message = m; 
} 
public String getType() { 
return type; 
} 
    public String getMessage() { 
        return message; 
    } 
    public void show() { 
        System.out.println("Threat: " + type); 
        System.out.println("Message: " + message); 
    } 
} 
class User { 
    private String name; 
    private Threat[] list; 
    User(String n) { 
        name = n; 
        list = new Threat[2]; 
    } 
    public void add(Threat t, int i) { 
        list[i] = t; 
    } 
    public void display() { 
        System.out.println("--- Cyber Alerts ---"); 
        System.out.println("User: " + name); 
        for (int i = 0; i < 2; i++) { 
            list[i].show(); 
            System.out.println(); 
        } 
    } 
    public Threat[] getList() { 
        return list; 
    } 
} 
class Analyzer { 
    public void check(Threat t) { 
        if (t.getType().equals("Weak Password")) { 
            System.out.println("Suggestion: Use strong password"); 
        }  
        else if (t.getType().equals("Phishing")) { 
            System.out.println("Suggestion: Do not click unknown links"); 
        }  
        else { 
            System.out.println("Suggestion: Be careful"); 
        } 
    } 
} 
public class Main { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        System.out.print("Enter User Name: "); 
        String name = sc.nextLine(); 
        User u = new User(name); 
        for (int i = 0; i < 2; i++) { 
            System.out.println("Enter Threat " + (i + 1)); 
            System.out.print("Enter Type: "); 
            String type = sc.nextLine(); 
            System.out.print("Enter Message: "); 
            String msg = sc.nextLine(); 
            Threat t = new Threat(type, msg); 
            u.add(t, i); 
        } 
        u.display(); 
        Analyzer a = new Analyzer(); 
        System.out.println(" Suggestions "); 
        for (int i = 0; i < 2; i++) { 
            System.out.println("Checking: " + u.getList()[i].getType()); 
            a.check(u.getList()[i]); 
            System.out.println(); 
        } 
        System.out.println("System Safe"); 
        sc.close(); 
    } 
} 