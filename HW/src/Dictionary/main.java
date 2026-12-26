package Dictionary;


import Dictionary.ArrayRealisation.MapArrayRealImpl;
import Dictionary.Exeptions.KeyNotFoundException;

public class main {
    public static void main(String[] args) {
        try {
            MapArrayRealImpl map = new MapArrayRealImpl();
            map.put(3, "Apple");
            map.put(5, "Aboba");
            map.put(10, "Fish");
            System.out.println(map);
            map.put(3, "Something");
            System.out.println(map.get(5));
            System.out.println(map.get(3));

            for(int el: map.keys()) {
                System.out.println(el);
            }





        } catch (KeyNotFoundException e) {
            System.out.println(e.getMessage());
        }



    }
}
