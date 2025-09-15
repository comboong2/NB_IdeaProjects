package Simple_rectangle_application;

import java.io.*;
import java.util.Scanner;

public class FileIO implements Serializable {
    public static void main(String[] args){
    		Rectangle[] rec = new Rectangle[5];
    		try(FileInputStream in = new FileInputStream("src/Simple_rectangle_application/Rectangle.dat")){
    			Scanner sc = new Scanner(in);

    			String k  = "";
    			while(sc.hasNextLine()){
    				k += sc.nextLine();
    			}
    			String[] s = k.split(":");
    			for(int i = 0; i < 5; i++){
    				Scanner scn = new Scanner(s[i]);
    				rec[i] = new Rectangle(scn.nextInt(), scn.nextInt(), scn.nextInt(), scn.nextInt());
    			}
    		}
    		catch(IOException e){
    			System.out.println(e.getMessage());
    		}

    		try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("RecObject.dat"))) {
    			for (Rectangle o : rec)
    				out.writeObject(o);
    		} catch (IOException e) {
    			System.out.println(e.getMessage());
    		}
    	}
    }
