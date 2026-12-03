package fr.timeoms.Window;

public class MWindow implements IWindow{

    public MWindow() {
        System.out.println("Je suis Steve Jobs et je crée une fenetre");
    }

    @Override
    public void closeWindow() {
        System.out.println("Je suis Steve Jobs et je ferme une fenetre");
    }
}
