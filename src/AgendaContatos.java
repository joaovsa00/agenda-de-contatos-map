import java.util.HashMap;
import java.util.Map;

public class AgendaContatos {
    private final Map<String, Integer> contatoMap;

    public AgendaContatos() {
        contatoMap = new HashMap<>();
    }

    public void adicionarContato(String nome, int telefone){
        contatoMap.put(nome, telefone);
    }

    public void removerContato(String nome){
        if (!contatoMap.isEmpty()) {
            contatoMap.remove(nome);
        }
    }

    public Map<String, Integer> exibirContatos(){
        return contatoMap;
    }

    public Contato pesquisarPorNome(String nome){
        Contato contato = null;
        if (!contatoMap.isEmpty()){
            contato = new Contato(nome,contatoMap.get(nome));
        }
        return contato;
    }
}