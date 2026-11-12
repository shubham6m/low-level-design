package designpatterns.factory.abstractfactory;

// step 1 : create a parent class
public abstract class Theme {
		private String name;
		private String primaryColor;
		private String authorName;
		
		// step 4 : add factory method
		// factory of factories 
		public abstract ThemeComponentFactory createComponentFactory();
}
