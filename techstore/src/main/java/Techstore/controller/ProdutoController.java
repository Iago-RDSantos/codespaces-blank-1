package Techstore.controller;
 
import Techstore.model.Produto;
import Techstore.service.ProdutoService;
 
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
 
@RestController
@RequestMapping("/produtos")
public class ProdutoController {
 
    private final ProdutoService produtoService;
 
    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }
 
    @GetMapping
    public List<Produto> listar() {
        return produtoService.listar();
    }
 
    @PostMapping
    public ResponseEntity<Produto> cadastrar(@RequestBody Produto produto) {
        Produto novoProduto = produtoService.cadastrar(produto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoProduto);
    }
 
    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {
        Produto produto = produtoService.buscarPorId(id);
 
        if (produto == null) {
            return ResponseEntity.notFound().build();
        }
 
        return ResponseEntity.ok(produto);
    }
 
    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizar(
            @PathVariable Long id,
            @RequestBody Produto dadosAtualizados) {
 
        Produto produto = produtoService.atualizar(id, dadosAtualizados);
 
        if (produto == null) {
            return ResponseEntity.notFound().build();
        }
 
        return ResponseEntity.ok(produto);
    }
 
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        boolean excluido = produtoService.excluir(id);
 
        if (!excluido) {
            return ResponseEntity.notFound().build();
        }
 
        return ResponseEntity.noContent().build();
    }
}