package fr.timeoms.Factory;

import fr.timeoms.Button.IButton;
import fr.timeoms.Button.WButton;
import fr.timeoms.Window.IWindow;
import fr.timeoms.Window.WWindow;

public class WOsFactory implements IOsFactory{
    @Override
    public IWindow createWindow() {
        return new WWindow();
    }
    @Override
    public IButton createButton() {
        return new WButton();
    }
}
