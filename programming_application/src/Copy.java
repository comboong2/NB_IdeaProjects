import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Copy {
	public static void main(String[] args) throws IOException {

		try (FileInputStream in = new FileInputStream(new File(args[0]));
			 FileOutputStream out = new FileOutputStream(new File(args[1]), true))
			 {
 			int c;
			while ((c = in.read()) != -1)
				out.write(c);
		}
	}
}