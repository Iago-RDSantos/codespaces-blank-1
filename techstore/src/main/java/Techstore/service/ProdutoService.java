package Techstore.service;
 
import Techstore.model.Produto;
import org.springframework.stereotype.Service;
 
import java.util.ArrayList;
import java.util.List;
 
@Service
public class ProdutoService {
 
    private final List<Produto> produtos = new ArrayList<>();
    private Long proximoId = 1L;
 
    public List<Produto> listar() {
        return produtos;
    }
 
    public Produto cadastrar(Produto produto) {
        produto.setId(proximoId++);
        produtos.add(produto);
        return produto;
    }
 
    public Produto buscarPorId(Long id) {
        for (Produto produto : produtos) {
            if (produto.getId().equals(id)) {
                return produto;
            }
        }
        return null;
    }
 
    public Produto atualizar(Long id, Produto dadosAtualizados) {
        Produto produtoExistente = buscarPorId(id);
 
        if (produtoExistente == null) {
            return null;
        }
 
        produtoExistente.setNome(dadosAtualizados.getNome());
        produtoExistente.setDescricao(dadosAtualizados.getDescricao());
        produtoExistente.setPreco(dadosAtualizados.getPreco());
        produtoExistente.setQuantidade(dadosAtualizados.getQuantidade());
 
        return produtoExistente;
    }
 
    public boolean excluir(Long id) {
        Produto produto = buscarPorId(id);
 
        if (produto == null) {
            return false;
        }
 
        produtos.remove(produto);
        return true;
    }
}