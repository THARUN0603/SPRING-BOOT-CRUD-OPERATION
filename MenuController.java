package in.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.main.model.Menu;
import in.main.service.MenuService;

@RestController
@RequestMapping("/avenger")
public class MenuController {
	
	@Autowired
	private MenuService sevc;
	
//	1.CREATE PRODUCT
	@PostMapping("/pos")
	public Menu AddProduct(@RequestBody Menu Prod) {
		return sevc.createProduct(Prod);
	}
	
//	2.READ PRODUCT
	@GetMapping("/get")
	public List<Menu> displayProduct(){
		return sevc.showAllProdName();
	}
	
//	3.UPDATE PRODUCT
	@PutMapping("/upda/{id}")
	public Menu updateProduct(@PathVariable int id,@RequestBody Menu Prod) {
		return sevc.updateId(id,Prod);	
	}
	
//	4.DELETE PRODUCT
	@DeleteMapping("/del/{id}")
	public String removeProduct(@PathVariable int id) {
		sevc.deleteProd(id);
		
		return "YOUR PRODUCT WILL BE SEND ";
	}

}
