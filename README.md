# Messaging Orchestrator

## Contexto do problema

Esse projeto nasceu para resolver um problema bem comum em sistemas reais:  
executar jobs de forma assíncrona, controlada e auditável, sem criar acoplamento entre quem dispara o job e quem executa.

Em muitos sistemas, o fluxo costuma ser algo assim:

- uma requisição dispara um processamento pesado  
- o serviço fica preso esperando  
- se algo falha no meio, não fica claro em que estado o job ficou  
- não existe histórico confiável de tentativas, tempo ou resultado  

Com o tempo isso vira um caos:
- difícil escalar  
- difícil auditar  
- difícil debugar  
- difícil evoluir  

A ideia aqui foi construir uma solução simples, mas arquiteturalmente correta, usando mensageria e eventos do jeito certo.

---

## Ideia central da solução

A solução separa claramente três coisas:

1. Comando: alguém pede para um job ser executado  
2. Execução: o job roda de forma assíncrona  
3. Eventos: o sistema comunica o que aconteceu  

Cada uma dessas etapas usa a tecnologia mais adequada para o papel dela.

---

## Fluxo geral

### 1. Disparo do job

Um comando `ExecuteJobCommand` é enviado para o RabbitMQ.

RabbitMQ foi usado aqui porque:
- é ótimo para filas de comando  
- garante que só um consumidor processe a mensagem  
- evita execução duplicada  

Nesse momento, ninguém executa nada pesado. O sistema só recebe a intenção de executar o job.

---

### 2. Criação do estado inicial

Ao consumir o comando:

- o sistema cria um registro de `JobExecution` no banco  
- o status começa como `RUNNING`  
- a tentativa atual é registrada  

Isso garante que, mesmo que tudo quebre depois, o sistema saiba que o job existiu e em que ponto ele estava.

---

### 3. Publicação de evento de domínio

Depois de persistir o estado inicial, o sistema publica um evento:

`JobStartedEvent`

Esse evento é enviado para o Kafka.

A partir desse ponto, ninguém precisa saber quem vai reagir ao evento.  
O sistema apenas comunica: “o job começou”.

---

### 4. Consumo de eventos

O Kafka é usado para eventos porque:
- vários consumidores podem ouvir o mesmo evento  
- cada um pode ter sua própria responsabilidade  
- consumidores podem falhar sem afetar os outros  

Exemplos de consumidores no projeto:

- Audit Consumer  
  Apenas loga e registra eventos para auditoria.

- Worker Consumer  
  Simula a execução real do job.

- Completion Consumer  
  Responsável por marcar o job como concluído.

---

### 5. Delay controlado e conclusão

O job não é finalizado imediatamente.

Existe um delay proposital (1 minuto), simulando:
- processamento real  
- jobs long-running  
- integrações externas  

Depois desse tempo:
- um `JobCompletedEvent` é publicado  
- o status do job é atualizado para `SUCCESS`  

Isso deixa o fluxo mais realista e próximo de um cenário corporativo.

---

## Organização do código

O projeto segue uma separação clara inspirada em Clean Architecture.

### Domain
- entidades  
- eventos de domínio  
- nenhuma dependência de framework  

### Application
- comandos  
- handlers  
- portas (interfaces)  

### Infrastructure
- Kafka  
- RabbitMQ  
- ActiveMQ Artemis  
- JPA  
- configurações técnicas  

A regra é simples:  
o domínio não sabe que Kafka, RabbitMQ ou Spring existem.

---

## Decisões importantes

### Por que RabbitMQ para comandos?
Porque comando:
- deve ser consumido por apenas um consumidor  
- não precisa ser reprocessado várias vezes  
- precisa de semântica clara de fila  

RabbitMQ faz isso muito bem.

---

### Por que Kafka para eventos?
Evento:
- pode ter vários interessados  
- não deve conhecer quem o consome  
- pode ser reprocessado  

Kafka resolve exatamente esse cenário.

---

### Por que tópicos separados por tipo de evento?
Para evitar:
- erros de desserialização  
- consumidores recebendo eventos que não entendem  
- lógica baseada em `if instanceof`  

Exemplo:
- `job-started-events`  
- `job-completed-events`  

Cada consumidor escuta apenas o que faz sentido para ele.

---

## Persistência e auditoria

Cada job fica registrado com:
- id  
- nome  
- tentativa  
- status  
- timestamps  

Isso permite:
- auditoria real  
- análise de falhas  
- reprocessamento  
- métricas futuras  

Nada fica só em log.

---

## O que esse projeto demonstra

- uso correto de mensageria  
- event-driven de verdade  
- baixo acoplamento  
- código fácil de evoluir  
- decisões técnicas conscientes  

Não é um projeto grande, mas é bem estruturado, focado em mostrar qualidade de arquitetura, não quantidade de código.
