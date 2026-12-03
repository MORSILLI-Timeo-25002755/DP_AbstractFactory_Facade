package fr.timeoms.Factory;

import fr.timeoms.Button.IButton;
import fr.timeoms.Button.LButton;
import fr.timeoms.Window.IWindow;
import fr.timeoms.Window.LWindow;

public class LOsFactory implements IOsFactory{
    @Override
    public IWindow createWindow() {
        return new LWindow();
    }

    @Override
    public IButton createButton() {
        return new LButton();
    }
}
