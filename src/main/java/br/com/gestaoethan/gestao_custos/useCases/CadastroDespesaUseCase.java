package br.com.gestaoethan.gestao_custos.useCases;

import org.springframework.stereotype.Service;

import br.com.gestaoethan.gestao_custos.model.Despesa;

@Service
public class CadastroDespesaUseCase {
  public void execute(Despesa despesa) {
    System.out.println("Categoria: " + despesa.getCategoria());
  }
}
