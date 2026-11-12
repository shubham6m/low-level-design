package designpatterns.factory.abstractfactory;
// step 3 : create component factory
public interface ThemeComponentFactory {
		Button createButton();
		Menu createMenu();
}
