package Techstore.controller;
 
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
 
@RestController
public class OlaController {
 
    @GetMapping("/inicio")
    public String inicio() {
        return "Bem-vindo à TechStore API!";
    }
}