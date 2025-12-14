package br.com.jcsilva.services;

import br.com.jcsilva.dao.IProdutoDAO;
import br.com.jcsilva.domain.Produto;
import br.com.jcsilva.services.generic.GenericService;

public class ProdutoService extends GenericService<Produto, String> implements IProdutoService {

    public ProdutoService(IProdutoDAO dao) {
        super(dao);
    }

}