package in.main.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.main.model.Menu;
import in.main.repo.MenuRepo;

@Service
public class MenuService implements MenuServiceInterface {
	
	@Autowired
	private MenuRepo repo; 

	@Override
	public Menu createProduct(Menu Prod) {
		Prod.setId(null);
		return repo.save(Prod);
	}

	@Override
	public List<Menu> showAllProdName() {
		return repo.findAll();
	}

	@Override
	public Menu showId(int id) {
		return repo.findById(id).orElse(null);
	}

	@Override
	public Menu updateId(int id, Menu Prod) {
		Menu done=repo.findById(id).orElse(null);
		
		done.setProductName(Prod.getProductName());
		done.setProductPrice(Prod.getProductPrice());
		done.setProductQuantity(Prod.getProductQuantity());
		return repo.save(done);
	}

	@Override
	public void deleteProd(int id) {
		repo.deleteById(id);
		
	}

}
