import java.util.*;
public class leftright {
    public static void main(String[] args) {
        ArrayList<Integer>list=new ArrayList<>(Arrays.asList(10,20,30,40,50,60,70));
        int k = 2;
        Collections.rotate(list , -k);
        System.out.println("Left Rotation: " +list );
        Collections.rotate(list, k);
        System.out.println("Right Rotation: "+list);
    }}
    
