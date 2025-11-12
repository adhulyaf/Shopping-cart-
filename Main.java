import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Adhulya Mini Mart!");
        System.out.println("Available items:");
        HashMap<String,Integer>item=new LinkedHashMap<>();
        item.put("pie",30);
        item.put("bread",25);   
        item.put("milk",20);
        item.put("cheese",150);
        item.put("juice",40);
        item.put("butter",45);
        item.put("cake",70);
                         
        for (String key:item.keySet()){
            System.out.println(key + ": $" + item.get(key));
        }

        Scanner scanner = new Scanner(System.in);
        System.out.print("what would you like to buy today?");
        String item1=scanner.nextLine().toLowerCase();
        
        if(!item.containsKey(item1)){
            System.out.println("Sorry, we do not have that item.");
        }else{
        System.out.println(item1+ " is available for $"+item.get(item1));
        System.out.print("how many "+item1+" would you like to buy?");
        int quantity=scanner.nextInt();
        System.out.println("$" +quantity*item.get(item1)+" is your total amount");
        System.out.println("Thank you for shopping at Adhulya Mini Mart! ");
        }
        
    }

}