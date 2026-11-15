# Lista de Exercícios 06 - POO

Repositório destinado à resolução da lista de exercícios da disciplina de Programação Orientada a Objetos do curso de **Análise e Desenvolvimento de Sistemas (ADS)** do **Instituto Federal da Paraíba (IFPB) - Campus Cajazeiras**.

## Questão - 01

### Explique o que é o Java Collections Framework. Quais são seus principais benefícios em relação ao uso de arrays tradicionais?

O Java Collections Framework (JCF) é uma arquitetura padronizada composta por interfaces, classes de implementação e algoritmos criados para armazenar, gerenciar e manipular grupos de objetos de maneira altamente eficiente. Em comparação direta com os `"arrays"` tradicionais, que possuem um tamanho estático definido no momento da instanciação (`new int[10]`) e exigem a criação manual de novos `"arrays"` e cópias de dados quando a capacidade é esgotada, as coleções oferecem a vantagem do dimensionamento dinâmico, crescendo ou diminuindo automaticamente conforme a necessidade da aplicação. Além disso, enquanto os `"arrays"` oferecem apenas suporte rudimentar resumido ao atributo `.length`, o JCF disponibiliza um conjunto rico de métodos nativos voltados para busca, ordenação, filtragem e total integração com a API de `"Streams"`, eliminando a necessidade de programar estruturas de dados complexas do zero e garantindo maior segurança de tipos por meio do uso de `"Generics"`.

## Questão - 02

### Quais são as principais diferenças de comportamento entre as interfaces List, Set e Map? Dê exemplos práticos de quando cada uma deve ser utilizada.

As três principais interfaces do `"framework"` possuem comportamentos estruturais distintos que atendem a necessidades específicas de modelagem de dados. A `"List"` preserva rigorosamente a ordem em que os elementos são inseridos e permite a duplicação de valores, viabilizando o acesso direto aos itens por meio de índices numéricos; um exemplo clássico de sua aplicação é um `"Histórico de Mensagens de Chat"`, onde a ordem cronológica importa e mensagens idênticas podem reaparecer. O `"Set"`, por sua vez, reflete o conceito matemático de conjunto, rejeitando estritamente elementos duplicados e, na maioria das vezes, prescindindo do acesso por índice, sendo ideal para cenários como o `"Registro de E-mails de Usuários"`, onde cada cadastro deve ser único. Por fim, o `"Map"` organiza as informações em pares de chave-valor (`"Key-Value"`), onde as chaves funcionam de maneira exclusiva (comportando-se como um `"Set"`) e os valores associados podem se repetir; sua aplicação perfeita ocorre em `"Dicionários de Tradução"` ou em tabelas de configuração do sistema.

## Questão - 03

### Compare as implementações HashSet, LinkedHashSet e TreeSet em termos de:

#### a) Ordem dos elementos.

Em relação à ordem dos elementos, o `"HashSet"` não garante nenhuma ordenação específica, pois os dados são distribuídos internamente de acordo com o cálculo de seus códigos de `"hash"`. Já o `"LinkedHashSet"` preserva rigorosamente a ordem de inserção, mantendo a sequência exata em que os itens foram adicionados ao conjunto através de uma lista encadeada interna. Por fim, o `"TreeSet"` mantém os elementos estritamente ordenados de forma automática, organizando-os pela ordem natural dos dados ou por meio de um `"Comparator"` personalizado.

#### b) Complexidade de busca, inserção e remoção.

No que tange à complexidade de tempo para as operações de busca, inserção e remoção, tanto o `"HashSet"` quanto o `"LinkedHashSet"` oferecem um desempenho altamente eficiente de `O(1)` no caso médio, fundamentados no acesso direto proporcionado por suas tabelas `"hash"`. Em contraste, o `"TreeSet"` apresenta uma complexidade de `O(log N)` para essas mesmas operações, uma vez que precisa percorrer, comparar e reequilibrar os nós de uma árvore rubro-negra para localizar ou modificar os dados.

#### c) Complexidade de busca, inserção e remoção.

Quanto ao uso de memória, o `"HashSet"` consome uma quantidade moderada, limitada essencialmente à estrutura básica da tabela `"hash"` subjacente. O `"LinkedHashSet"` exige um consumo de memória mais elevado, visto que precisa armazenar ponteiros adicionais de uma lista duplamente encadeada que interliga todos os elementos para preservar a ordem de inserção. Da mesma forma, o `"TreeSet"` também apresenta um alto consumo de memória, pois cada elemento inserido representa um nó de árvore que armazena referências estruturais para o nó pai, os nós filhos e os metadados de balanceamento.
