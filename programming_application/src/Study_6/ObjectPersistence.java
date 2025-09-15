package Study_6;

import java.io.*;

class Order implements Serializable {
	private String title;
	private int price;
	private int unit;

	public Order(String t, int p, int u) {
		title=t;
		price=p;
		unit=u;
	}

	public String 	getTitle() {
		return title;
	}
	public int 	getPrice() {
		return price;
	}
	public int 	getUnit() {
		return unit;
	}
}


public class ObjectPersistence {
	public static void main(String[] args) {
		Order[] orders = {
			new Order("10분의 기적", 10000, 100),
			new Order("소크라테스에서 포스트모드니즘까지", 30000, 10),
			new Order("괴테와의 대화", 20000, 5)
		};

		try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("orders.dat"))) {
			for (Order o : orders)
				out.writeObject(o);
		} catch (IOException e) {
			System.out.println(e.getMessage());
		}


		int total=0;
		try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("orders.dat"))) {
			for (Order o : orders) {
				o = (Order)in.readObject();
				System.out.format("You ordered %5d unit of %s(%d원)%n", o.getUnit(), o.getTitle(), o.getPrice());
				total += o.getUnit() * o.getPrice();
			}
			System.out.format("Total: %d원", total);
		} catch (IOException e) {
			System.out.println(e.getMessage());
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
}
