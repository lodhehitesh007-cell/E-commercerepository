package com.example.demo.controler;

import java.security.Principal;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.global.GlobalData;
import com.example.demo.model.Cart;
import com.example.demo.model.Product;
import com.example.demo.service.productservice;

@Controller
public class CartController {

    @Autowired
    private productservice productService;

    @Autowired
    private UserDetailsService userDetailService;

    // Add to cart - check login before adding
    /*@GetMapping("/addToCart/{id}")
    public String addToCart(@PathVariable int id, Principal principal, RedirectAttributes redirectAttributes) {
        if (principal == null) {
            // User not logged in - redirect to login page with message
            redirectAttributes.addFlashAttribute("message", "Please login to add products to cart.");
            return "redirect:/users/login";
        }

           Product productOpt = productService.getproductdetail(id);
        if (productOpt!=null) {
            Product product = productOpt.get();
            boolean found = false;

            for (Cart p : GlobalData.cart) {
                if (p.getProduct_id() == product.getProduct_id()) {
                    p.setQuantity(p.getQuantity() + 1);
                    found = true;
                    break;
                }
            }

            if (!found) {
                Cart cartItem = new Cart();
                cartItem.setProduct_id(product.getProduct_id());
                cartItem.setName(product.getName());
                cartItem.setPrice(product.getPrice());
                cartItem.setImgName(product.getImgName());
                cartItem.setCategory(product.getCategory());
                cartItem.setQuantity(1);
                GlobalData.cart.add(cartItem);
            }
        }
        return "redirect:/cart";
    }

    // Show cart page
    @RequestMapping("/cart")
    public String cartGet(Model model, Principal principal) {
        if (principal == null) {
            return "redirect:/users/login?redirected=true";
        }
        UserDetails userDetail = userDetailService.loadUserByUsername(principal.getName());
        model.addAttribute("user", userDetail);
        model.addAttribute("cart_list", GlobalData.cart);
        model.addAttribute("cartCount", GlobalData.cart.size());
        model.addAttribute("total", GlobalData.cart.stream()
                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum());
        model.addAttribute("cart", GlobalData.cart);
        return "cart";
    }

    // Remove item from cart
    @RequestMapping("/cart/removeItem/{index}")
    public String removeItem(@PathVariable int index) {
        if (index >= 0 && index < GlobalData.cart.size()) {
            GlobalData.cart.remove(index);
        }
        return "redirect:/cart";
    }

    // Update quantity in cart
    @RequestMapping("/cart/updateQuantity")
    public String updateQuantity(@RequestParam String type, @RequestParam int id) {
        if (id >= 0 && id < GlobalData.cart.size()) {
            Cart item = GlobalData.cart.get(id);
            if ("inc".equals(type)) {
                item.setQuantity(item.getQuantity() + 1);
            } else if ("dec".equals(type) && item.getQuantity() > 1) {
                item.setQuantity(item.getQuantity() - 1);
            }
        }
        return "redirect:/cart";
    }

    // Checkout page
    @RequestMapping("/checkout")
    public String checkOut(Model model, Principal principal) {
        if (principal == null)
 
   }*/ 
    
}
    
   