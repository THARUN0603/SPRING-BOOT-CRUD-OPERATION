package in.main.service;

import java.util.List;
import in.main.model.Menu;

public interface MenuServiceInterface {

	Menu createProduct(Menu Prod);
	
	List<Menu> showAllProdName();
	
	Menu showId(int id);
	
	Menu updateId(int id,Menu Prod);
	
	void deleteProd(int id);
}
