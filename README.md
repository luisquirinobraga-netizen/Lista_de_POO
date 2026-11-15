# Lista de Exercícios 06 - POO

Repositório destinado à resolução da lista de exercícios da disciplina de Programação Orientada a Objetos do curso de **Análise e Desenvolvimento de Sistemas (ADS)** do **Instituto Federal da Paraíba (IFPB) - Campus Cajazeiras**.

## Questão - 01

### Explique o que é o Java Collections Framework. Quais são seus principais benefícios em relação ao uso de arrays tradicionais?

O Java Collections Framework (JCF) é uma arquitetura padronizada composta por interfaces, classes de implementação e algoritmos criados para armazenar, gerenciar e manipular grupos de objetos de maneira altamente eficiente. Em comparação direta com os arrays tradicionais, que possuem um tamanho estático definido no momento da instanciação (new int[10]) e exigem a criação manual de novos arrays e cópias de dados quando a capacidade é esgotada, as coleções oferecem a vantagem do dimensionamento dinâmico, crescendo ou diminuindo automaticamente conforme a necessidade da aplicação. Além disso, enquanto os arrays oferecem apenas suporte rudimentar resumido ao atributo .length, o JCF disponibiliza um conjunto rico de métodos nativos voltados para busca, ordenação, filtragem e total integração com a API de Streams, eliminando a necessidade de programar estruturas de dados complexas do zero e garantindo maior segurança de tipos por meio do uso de Generics.

## Questão - 02

### Quais são as principais diferenças de comportamento entre as interfaces List, Set e Map? Dê exemplos práticos de quando cada uma deve ser utilizada.

As três principais interfaces do framework possuem comportamentos estruturais distintos que atendem a necessidades específicas de modelagem de dados. A List preserva rigorosamente a ordem em que os elementos são inseridos e permite a duplicação de valores, viabilizando o acesso direto aos itens por meio de índices numéricos; um exemplo clássico de sua aplicação é um Histórico de Mensagens de Chat, onde a ordem cronológica importa e mensagens idênticas podem reaparecer. O Set, por sua vez, reflete o conceito matemático de conjunto, rejeitando estritamente elementos duplicados e, na maioria das vezes, prescindindo do acesso por índice; ele é ideal para cenários como o Registro de E-mails de Usuários, onde cada cadastro deve ser único. Por fim, o Map organiza as informações em pares de chave-valor, onde as chaves funcionam de maneira exclusiva (comportando-se como um conjunto) e os valores associados podem se repetir; sua aplicação perfeita ocorre em Dicionários de Tradução ou em tabelas de configuração do sistema.

## Questão - 03

### Compare as implementações HashSet, LinkedHashSet e TreeSet em termos de:

#### a) Ordem dos elementos.
#### b) Complexidade de busca, inserção e remoção.
#### c) Complexidade de busca, inserção e remoção.

Embora todas implementem a interface Set para garantir a unicidade dos elementos, as classes HashSet, LinkedHashSet e TreeSet diferem profundamente em termos de ordenação, desempenho e uso de memória. O HashSet opera por meio de uma tabela hash, entregando complexidade média de "O(1)" para operações de busca, inserção e remoção, com um consumo de memória moderado, embora não garanta nenhuma ordem específica para os elementos. O LinkedHashSet mantém a mesma complexidade de "O(1)" no caso médio e preserva a ordem exata de inserção dos dados através de uma lista encadeada interna, o que eleva o consumo de memória. Por fim, o TreeSet estrutura-se em uma árvore rubro-negra para manter os elementos automaticamente ordenados (seja pela ordem natural ou por um comparador personalizado), operando com uma complexidade de "O(\log N)" para as principais operações e exigindo também um uso elevado de memória devido à manutenção dos ponteiros de nós da árvore.
