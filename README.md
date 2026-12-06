# Lista de Exercícios 07 - POO

Repositório destinado à resolução da lista de exercícios da disciplina de Programação Orientada a Objetos do curso de **Análise e Desenvolvimento de Sistemas (ADS)** do **Instituto Federal da Paraíba (IFPB) - Campus Cajazeiras**.

## Questão - 01

### Explique a hierarquia das exceções em Java. Qual é a diferença entre Throwable, Exception, RuntimeException e Error

Em Java, todas as classes que podem ser lançadas (throw) ou capturadas (catch) herdam de java.lang.Throwable, que se divide em dois ramos principais: Error e Exception. Throwable é a superclasse base de toda a hierarquia; Error representa falhas graves da JVM ou do ambiente de execução (como OutOfMemoryError e StackOverflowError) que geralmente não devem ser tratadas pela aplicação; Exception representa condições excepcionais recuperáveis que a aplicação pode tratar (subdividindo-se nas checked exceptions, que exigem tratamento ou declaração explícita com try/catch ou throws, como IOException e SQLException); e RuntimeException é uma subclasse de Exception que agrupa as unchecked exceptions — erros de programação ou lógica verificados em tempo de execução (como NullPointerException e IndexOutOfBoundsException) que não obrigam tratamento em tempo de compilação.
 
## Questão - 02

### Explique o que é o bloco try-with-resources e quando ele deve ser usado. Quais interfaces são compatíveis com esse recurso?

É uma estrutura introduzida no Java 7 que fecha automaticamente os recursos declarados ao final do bloco try (mesmo se ocorrer exceção), evitando vazamento de recursos e substituindo o fechamento manual repetitivo no finally. Deve ser usado sempre que você manipular recursos externos ou de I/O que precisam ser liberados após o uso, como arquivos, fluxos de dados e conexões de rede ou banco de dados (ex.: BufferedReader, InputStream, Connection). São compatíveis as classes que implementam java.lang.AutoCloseable (incluindo sua subinterface java.io.Closeable).

## Questão - 03

### O que é o recurso de multi-catch introduzido no Java 7? Qual o principal cuidado que se deve ter ao utilizá-lo?

O multi-catch é um recurso introduzido no Java 7 que permite capturar múltiplos tipos de exceção em um mesmo bloco catch, separando-os pelo operador | (por exemplo, catch (IOException | SQLException ex)), o que evita a duplicação de código quando diferentes exceções exigem o mesmo tratamento. O principal cuidado ao utilizá-lo é garantir que as exceções listadas não possuam relação de herança direta entre si (como Exception | IOException), pois isso gera erro de compilação; além disso, a variável de exceção declarada no parâmetro é implicitamente final e não pode ser reatribuída dentro do bloco.
