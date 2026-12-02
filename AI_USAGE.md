# Uso de IA - Q4 (Logistica / Facade)

## Prompts utilizados

1. Prompt do usuario (original, em portugues):
   > "leia todas as instrucoes e faca apenas as tres ultimas questoes." + anexo
   > `Lista Avaliativa II.pdf` (questao **Logistica**).
2. Instrucao da lista: usar auxilio de IA pedindo **passo-a-passo**, documentar
   prompts e ajustes atraves de **commits** curtos que contam a historia.
3. Requisitos tecnicos extraidos da questao:
   - padrao **Facade**; simular **toda a logica de processamento de pedidos**;
   - servicos `ServicoEstoque`, `ServicoPagamento`, `ServicoRemessa` exatamente
     como dados;
   - classe `Produto` exatamente como dada;
   - ordem: estoque -> pagamento -> remessa;
   - classe de teste com `main()`; artefatos minimos.

## Passo-a-passo gerado (e commits correspondentes)

1. Criar classes base `Produto`, `ServicoEstoque`, `ServicoPagamento`,
   `ServicoRemessa`.
   -> commit `chore: classes base do dominio ... e servicos externos`.
2. Criar `LojaFacade` com `processarPedido(Produto)`.
   -> commit `feat: adicionar LojaFacade (padrao Facade)`.
3. Orquestrar estoque -> pagamento -> remessa; abortar se sem estoque ou
   pagamento recusado; retornar sucesso.
4. Criar `PedidoDemo` com `main()`.
   -> commit `test: classe de teste com main() ...`.
5. Compilar e executar; verificar saida.
6. Documentar uso de IA.
   -> commit `docs: ...`.

## O que a IA fez que nao serviu totalmente / ajustes aplicados

- **Ordem dos servicos**: garantir estoque antes de pagamento antes de remessa
  (evitar cobrar/enviar sem estoque). Um esqueleto que chamasse remessa antes
  seria incorreto.
- **Fluxo de falha**: `if (!isAvailable) return false;` e `if (!makePayment)
  return false;` antes de `shipProduct`, em vez de ignorar retornos.
- **Assinaturas exatas**: `ServicoEstoque.isAvailable(Produto)`,
  `ServicoPagamento.makePayment()`, `ServicoRemessa.shipProduct(Produto)`;
  `Produto` com campos publicos `productId`/`name` e os dois construtores.
- **Nao inventar subsistemas**: manter os tres servicos como dados, sem
  alterar seus metodos.
- **Padrao Facade vs logica inline**: extrair a orquestracao para
  `LojaFacade`, cliente so chama `processarPedido`.
- **Minimo**: sem classes extras, como a questao pede.

## Ajustes humanos sobre a saida da IA

Solucao produzida com auxilio de IA e verificada por execucao real
(`javac` + `java`). Nenhum ajuste adicional pendente.
