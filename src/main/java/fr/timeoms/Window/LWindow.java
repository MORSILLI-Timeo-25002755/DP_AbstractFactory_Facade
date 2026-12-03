package fr.timeoms.Window;

public class LWindow implements IWindow{

    public LWindow() {
        System.out.println("Je suis Linus et je crée une fenetre");
    }

    @Override
    public void closeWindow() {
        System.out.println("Je suis Linus et je ferme une fenetre");
    }
}
