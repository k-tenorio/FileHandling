package fileHandling;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class FileManager {
	public static void main(String[] args) {

		Scanner scannerChoice = new Scanner(System.in);
		File file = new File("NAMES.txt");

		while (true) {
			System.out.println("MENU: ");
			System.out.println("1. ADD NAME");
			System.out.println("2. READ NAME");
			System.out.println("3. DELETE FILE");
			System.out.println("4. EXIT");
			System.out.print("Enter your choice: ");
			int choice = scannerChoice.nextInt();
			scannerChoice.nextLine();

			switch (choice) {
			case 1:
				try {
					if (!file.exists()) {
						file.createNewFile();
					}

					int numbering = 0;
					Scanner scannerCount = new Scanner(file);
					while (scannerCount.hasNextLine()) {
						scannerCount.nextLine();
						numbering++;
					}
					scannerCount.close();

					Scanner scannerName = new Scanner(System.in);
					FileWriter writer = new FileWriter(file, true);
					System.out.print("Enter a name: ");
					String name = scannerName.nextLine();
					writer.write(numbering + 1 + ". " + name + "\n");
					writer.close();
					numbering++;
				} catch (IOException e) {
					JFrame frame = new JFrame();
					frame.setAlwaysOnTop(true);
					JOptionPane.showMessageDialog(frame, "AN ERROR OCCURED!", "ERROR", JOptionPane.ERROR_MESSAGE);
				}
				break;
			case 2:
				try {
					Scanner scannerRead = new Scanner(file);
					while (scannerRead.hasNextLine()) {
						String readData = scannerRead.nextLine();
						System.out.println(readData);
					}
					scannerRead.close();
				} catch (FileNotFoundException e) {
					JFrame frame = new JFrame();
					frame.setAlwaysOnTop(true);
					JOptionPane.showMessageDialog(frame, "FILE NOT FOUND!", "ERROR", JOptionPane.ERROR_MESSAGE);
				}
				break;
			case 3:
				if (file.exists()) {
					file.delete();
					System.out.println("FILE DELETED: " + file.getName());
				} else {
					System.out.println("FILE NOT FOUND!");
				}
				break;
			case 4:
				JFrame frame = new JFrame();
				frame.setAlwaysOnTop(true);
				JOptionPane.showMessageDialog(frame, "GOODBYE!");
				System.exit(0);
				break;
			default:
				JOptionPane.showMessageDialog(null, "INVALID CHOICE! PLEASE ENTER 1, 2, 3!");
				break;
			}
		}
	}

}
