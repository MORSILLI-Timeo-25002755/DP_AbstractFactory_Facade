package fr.timeoms.Factory;

import fr.timeoms.Button.IButton;
import fr.timeoms.Button.MButton;
import fr.timeoms.Window.IWindow;
import fr.timeoms.Window.MWindow;

public class MOsFactory implements IOsFactory{
    @Override
    public IWindow createWindow() {
        return new MWindow();
    }

    @Override
    public IButton createButton() {
        return new MButton();
    }
}
