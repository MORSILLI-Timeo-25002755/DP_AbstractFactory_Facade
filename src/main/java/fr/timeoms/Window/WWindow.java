package fr.timeoms.Window;

public class WWindow implements IWindow{

    public WWindow() {
        System.out.println("Je suis Bill Gates et je crée une fenetre");

    }

    @Override
    public void closeWindow() {
        System.out.println("Je suis Bill Gates et je ferme une fenetre");
    }
}
