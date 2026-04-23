package com.example.Zomato_Backend.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Zomato_Backend.controllers.AddCartItemRequest;
import com.example.Zomato_Backend.models.Cart;
import com.example.Zomato_Backend.models.CartItem;
import com.example.Zomato_Backend.models.Food;
import com.example.Zomato_Backend.models.User;
import com.example.Zomato_Backend.repository.CartItemRepository;
import com.example.Zomato_Backend.repository.CartRepository;
import com.example.Zomato_Backend.repository.FoodRepository;
import com.example.Zomato_Backend.repository.UserRepository;
@Service
public class CartServiceImplementation implements CartService{
	
	@Autowired
	private CartRepository cartRepository;
	@Autowired
	private UserService userService;
	@Autowired
	private CartItemRepository cartItemRepository;
	@Autowired
	private FoodService foodService;
	

	@Override
	public CartItem addItemToCart(AddCartItemRequest req, String jwt) throws Exception {
		
		User user=userService.findUserByJwtToken(jwt);
		
		Food food=foodService.findFoodById(req.getFoodId());
		
		Cart cart=cartRepository.findByCustomerId(user.getId());
		
		for(CartItem cartItem : cart.getItems()) {
			if(cartItem.getFood().equals(food)) {
				int newQuantity=cartItem.getQuantity()+req.getQuantity();
				return updateCartItemQuantity(cartItem.getId(), newQuantity);
			}
		}
		
		CartItem newCartItem=new CartItem();
		newCartItem.setFood(food);
		newCartItem.setCart(cart);
		newCartItem.setQuantity(req.getQuantity());
		newCartItem.setIngredients(req.getIngredients());
		newCartItem.setTotalPrice(req.getQuantity()*food.getPrice());
		
		CartItem savedCartItem=cartItemRepository.save(newCartItem);
		
		cart.getItems().add(savedCartItem);
		return savedCartItem;
		
	}

	@Override
	public CartItem updateCartItemQuantity(int cartItemId, int quantity) throws Exception {
	    Optional<CartItem> cartItemOptional = cartItemRepository.findById(cartItemId);
	    if(cartItemOptional.isEmpty()){
	        throw new Exception("cart item not fount");
	    }
	    CartItem item = cartItemOptional.get();
	    item.setQuantity(quantity);

	    // 5*100=500
	    item.setTotalPrice(item.getFood().getPrice()*quantity);

	    return cartItemRepository.save(item);
	}


	@Override
	public Cart removeItemFromCart(int cartItemId, String jwt) throws Exception {
	User user= userService.findUserByJwtToken(jwt);
	Cart cart= cartRepository.findByCustomerId(user.getId());
	Optional<CartItem>cartItemOptional=cartItemRepository.findById(cartItemId);
	if(cartItemOptional.isEmpty()) {
		throw new Exception("Cart Item Not Found");
	}
		return cartRepository.save(cart);
	}

	@Override
	public Long calculateCartTotals(Cart cart) throws Exception {
		long total=0l;
		for(CartItem cartItem: cart.getItems()) {
			total+=cartItem.getFood().getPrice()*cartItem.getQuantity();
		}
		// TODO Auto-generated method stub
		return total;
	}

	public Cart findCartById(int id) throws Exception {
	    Optional<Cart> optionalCart = cartRepository.findById(id);
	    if(optionalCart.isEmpty()){
	        throw new Exception("cart not found with id " + id);
	    }
	    return optionalCart.get();
	}

	@Override
	public Cart findCartByUserId(int userId) throws Exception {
//		User user=userService.findUserByJwtToken(userId);
	    Cart cart=cartRepository.findByCustomerId(userId);
	    cart.setTotal(calculateCartTotals(cart));
	    return cart;
	}

	@Override
	public Cart clearCart(int userId) throws Exception {
//		User user=userService.findUserByJwtToken(userId);
	    Cart cart = findCartByUserId(userId);
	    cart.getItems().clear();
	    return cartRepository.save(cart);
	}
	

}
