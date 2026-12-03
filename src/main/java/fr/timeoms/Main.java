package fr.timeoms;

import fr.timeoms.Button.IButton;
import fr.timeoms.Window.IWindow;
import fr.timeoms.Factory.IOsFactory;
import fr.timeoms.Factory.LOsFactory;
import fr.timeoms.Factory.MOsFactory;
import fr.timeoms.Factory.WOsFactory;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Quel OS ? ");

        IOsFactory factory = switch (scanner.next()) {
            case "W" -> new WOsFactory();
            case "M" -> new MOsFactory();
            default -> new LOsFactory();
        };

        scanner.close();

        IWindow window = factory.createWindow();

        window.closeWindow();

        IButton button = factory.createButton();

        button.click();
    }
}
