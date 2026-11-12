package designpatterns.factory.abstractfactory.dark;

import designpatterns.factory.abstractfactory.Button;
import designpatterns.factory.abstractfactory.Menu;
import designpatterns.factory.abstractfactory.ThemeComponentFactory;

public class DarkThemeFactory implements ThemeComponentFactory{

	@Override
	public Button createButton() {
		return new DarkButton();
	}

	@Override
	public Menu createMenu() {
		return new DarkMenu();
	}
	
}
