O padrão Composite é um padrão de projeto estrutural que permite que você componha objetos em estruturas de árvores e trabalhe com essas estruturas como se fossem objetos individuais.

Em termos simples: ele permite que você trate da mesma forma um item individual (folha) e uma coleção de itens (container).

### Resumo do Uso ###
O Composite é ideal quando o seu modelo de dados pode ser representado como uma hierarquia de árvore.

# Quando usar?
Quando você quer que o código cliente ignore a diferença entre composições de objetos e objetos individuais.

Em estruturas de menus, sistemas de arquivos, ou interfaces gráficas (onde um botão é um elemento e um painel é um container de botões).

# Vantagens
Polimorfismo: Você chama o mesmo método e o objeto decide como se comportar (se imprime seu próprio nome ou se delega para seus filhos).

Flexibilidade: É fácil adicionar novos tipos de componentes sem quebrar o código existente.

# Desvantagem
Pode ser difícil restringir quais componentes podem ser adicionados a uma pasta (por exemplo, se você quisesse que uma "PastaDeMusica" aceitasse apenas "ArquivosMP3").