/*
package Simple_rectangle_application;

import java.io.*;
import java.util.Scanner;

public class RectangleTest implements Serializable {
    public static void main(String[] args) {
        Rectangle[] rec = new Rectangle[5];
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("src/Simple_rectangle_application/RecObject.dat"))) {
            for (Rectangle r : rec) {
                r = (Rectangle) in.readObject();
                rec=sortRec(rec);

            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}*/
