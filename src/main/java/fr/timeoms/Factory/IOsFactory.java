package fr.timeoms.Factory;

import fr.timeoms.Button.IButton;
import fr.timeoms.Window.IWindow;

public interface IOsFactory {
    IWindow createWindow();
    IButton createButton();
}
