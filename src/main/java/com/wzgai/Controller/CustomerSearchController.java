package com.wzgai.Controller;
 
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
 
import com.wzgai.Service.MenuItemService;
 
@RestController
@RequestMapping("/Search")
public class CustomerSearchController {
 
	@Autowired
	private MenuItemService itemService;
	
	@GetMapping("/Food")
	public ResponseEntity<?>searchFood(@RequestParam String keyword){
		
		return ResponseEntity.ok(itemService.getSearchedFoodItems(keyword));
	}
}
 
 