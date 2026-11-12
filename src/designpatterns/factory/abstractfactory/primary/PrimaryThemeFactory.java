package designpatterns.factory.abstractfactory.primary;

import designpatterns.factory.abstractfactory.Button;
import designpatterns.factory.abstractfactory.Menu;
import designpatterns.factory.abstractfactory.ThemeComponentFactory;

public class PrimaryThemeFactory implements ThemeComponentFactory{

	@Override
	public Button createButton() {
		return new PrimaryButton();
	}

	@Override
	public Menu createMenu() {
		return new PrimaryMenu();
	}

}
