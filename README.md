# 🔄 Spring Boot - Demonstração do Princípio da Inversão de Dependência (DIP)

Este projeto demonstra como aplicar o **Princípio da Inversão de Dependência (DIP)** usando configuração externa para escolher implementações em tempo de execução.

## 📝 O que este exemplo demonstra

O projeto usa um sistema de notificações simples para mostrar como:
- Classes de alto nível dependem apenas de abstrações (interfaces)
- A escolha da implementação concreta é feita por configuração externa
- O código nunca precisa ser alterado para trocar implementações

## 🏗️ Estrutura do Projeto

```
src/main/java/
├── interfaces/
│   └── Notifier.java           # Interface (abstração)
├── notification/
│   ├── WhatsAppNotifier.java   # Implementação concreta
│   ├── SmsNotifier.java        # Implementação concreta
│   └── GmailNotifier.java      # Implementação concreta
├── config/
│   └── NotificationConfig.java # ⭐ Classe que decide a implementação
├── service/
│   └── NotificationService.java # Serviço que depende da abstração
├── controller/
│   └── NotificationController.java # Controller REST
└── SpringDependencyInversionApplication.java
```

## 🎯 Componentes Principais

### 1. **Interface Notifier** (Abstração)
```java
public interface Notifier {
    String send(String message);
}
```

### 2. **Implementações Concretas**
- `WhatsAppNotifier` - Simula envio via WhatsApp
- `SmsNotifier` - Simula envio via SMS
- `GmailNotifier` - Simula envio via Gmail

### 3. **NotificationConfig** (⭐ Chave do DIP)
Classe `@Configuration` que:
- Lê a propriedade `app.notifier.type` do `application.properties`
- Decide qual implementação instanciar em tempo de execução
- Registra a implementação no container Spring

### 4. **NotificationService** (Alto Nível)
Depende apenas da interface `Notifier`, nunca das implementações concretas.

## 🚀 Como Executar

1. **Iniciar a aplicação:**
```bash
./mvnw spring-boot:run
```

2. **Testar automaticamente:**
```bash
./teste_dip.sh
```

3. **Testar manualmente:**
```bash
# Ver informações
curl http://localhost:8080/info

# Enviar notificação (caracteres simples)
curl -X POST "http://localhost:8080/notify?message=Teste_DIP"

# Ou com caracteres especiais (usando --data-urlencode)
curl -X POST "http://localhost:8080/notify" --data-urlencode "message=Olá DIP! 🚀"
```

## ⚙️ Configuração Externa

No arquivo `application.properties`:

```properties
# Controla qual implementação será usada
app.notifier.type=whatsapp

# Valores possíveis:
# - whatsapp (padrão)
# - sms
# - gmail
```

## 🧪 Testando Diferentes Implementações

### Para testar SMS:
1. Pare a aplicação (Ctrl+C)
2. Edite `application.properties`: `app.notifier.type=sms`
3. Reinicie: `./mvnw spring-boot:run`
4. Teste: `curl -X POST "http://localhost:8080/notify?message=SMS_teste"`

### Para testar Gmail:
1. Pare a aplicação (Ctrl+C)
2. Edite `application.properties`: `app.notifier.type=gmail`
3. Reinicie: `./mvnw spring-boot:run`
4. Teste: `curl -X POST "http://localhost:8080/notify?message=Gmail_teste"`

## 💡 Como o DIP está sendo aplicado

### ✅ **CORRETO** (seguindo DIP):
- `NotificationController` → depende de `NotificationService` (abstração)
- `NotificationService` → depende de `Notifier` (interface/abstração)
- `NotificationConfig` → escolhe implementação via configuração externa
- Implementações concretas → implementam a interface `Notifier`

### ❌ **ERRADO** (violaria DIP):
- Service fazer `new WhatsAppNotifier()` diretamente
- Controller conhecer implementações específicas
- Lógica de escolha hardcoded no código
- Classes de alto nível dependendo de detalhes

## 🔄 Fluxo de Dependências

```
┌─────────────────────────────────────────────┐
│           ALTO NÍVEL (Políticas)            │
├─────────────────────────────────────────────┤
│  NotificationController                     │
│           ↓ (depende de)                    │
│  NotificationService                        │
│           ↓ (depende de)                    │
│  Notifier (interface)  ← ABSTRAÇÃO         │
├─────────────────────────────────────────────┤
│           BAIXO NÍVEL (Detalhes)            │
│           ↑ (implementam)                   │
│  WhatsAppNotifier | SmsNotifier | Gmail     │
└─────────────────────────────────────────────┘

✅ DIP: Módulos de alto nível NÃO dependem de baixo nível
✅ Ambos dependem de abstrações (interface Notifier)
✅ Configuração externa decide a implementação
```

## 📚 Conceitos Demonstrados

1. **Inversão de Dependência**: Módulos de alto nível não dependem de módulos de baixo nível
2. **Configuração Externa**: Escolha de implementação sem alterar código
3. **Injeção de Dependência**: Spring gerencia as dependências automaticamente
4. **Polimorfismo**: Mesmo código funciona com diferentes implementações

## ✅ Atendimento aos Requisitos

### 📋 **Requisitos Solicitados vs Implementação**

| Requisito | ✅ Implementado | Arquivo/Localização |
|-----------|----------------|---------------------|
| Interface `Notifier` com `send(String message)` | ✅ | `interfaces/Notifier.java:15` |
| Implementação `WhatsAppNotifier` | ✅ | `notification/WhatsAppNotifier.java` |
| Implementação `SmsNotifier` | ✅ | `notification/SmsNotifier.java` |
| Implementação `GmailNotifier` | ✅ | `notification/GmailNotifier.java` |
| Classe `@Configuration` | ✅ | `config/NotificationConfig.java` |
| Leitura de `app.notifier.type` | ✅ | `NotificationConfig.java:28` |
| Retorno dinâmico da implementação | ✅ | `NotificationConfig.java:32-42` |
| `NotificationService` dependendo só da interface | ✅ | `service/NotificationService.java:19` |
| Controller com endpoint `/notify` | ✅ | `controller/NotificationController.java:34` |
| Código mínimo e didático | ✅ | Todo o projeto |
| Comentários explicativos | ✅ | Em todos os arquivos |
| Apenas recursos básicos Spring Boot | ✅ | Sem dependências externas |

### 🎯 **Demonstração Específica do DIP**

- **Alto Nível** → `NotificationController` e `NotificationService` nunca importam classes concretas
- **Abstração** → Interface `Notifier` define o contrato
- **Baixo Nível** → `WhatsApp/SMS/Gmail` implementam a interface
- **Configuração Externa** → `app.notifier.type` decide implementação em runtime
- **Flexibilidade** → Trocar comportamento sem alterar uma linha de código

## 🎓 Para Estudar

- Observe como `NotificationConfig` é o único lugar que conhece as implementações concretas
- Note que o `NotificationService` nunca faz `import` das classes concretas
- Veja como a mudança na configuração altera o comportamento sem tocar no código
- Compare com uma implementação que viola DIP (usando `new` diretamente)

## 🧪 Exemplo Prático de Teste

```bash
# 1. Executar a aplicação
./mvnw spring-boot:run

# 2. Em outro terminal, testar WhatsApp (padrão)
curl -X POST "http://localhost:8080/notify?message=DIP_funcionando"
# Resposta: 📱 Mensagem enviada via WhatsApp: DIP_funcionando

# 3. Parar aplicação (Ctrl+C) e alterar para SMS
# Editar application.properties: app.notifier.type=sms
./mvnw spring-boot:run

# 4. Testar SMS (mesmo comando!)
curl -X POST "http://localhost:8080/notify?message=DIP_funcionando"
# Resposta: 📧 Mensagem enviada via SMS: DIP_funcionando

# 5. Alterar para Gmail
# Editar application.properties: app.notifier.type=gmail
./mvnw spring-boot:run

# 6. Testar Gmail (mesmo comando!)
curl -X POST "http://localhost:8080/notify?message=DIP_funcionando"
# Resposta: ✉️ Mensagem enviada via Gmail: DIP_funcionando
```

**🎯 Observe**: O endpoint e o código nunca mudaram! Apenas a configuração.

## 🔧 Troubleshooting

### Erro "URL rejected: Malformed input"
Se você encontrar este erro ao testar:
```bash
# ❌ Problemático (caracteres especiais)
curl -X POST "http://localhost:8080/notify?message=Olá DIP"

# ✅ Solução 1: Use caracteres simples
curl -X POST "http://localhost:8080/notify?message=Ola_DIP"

# ✅ Solução 2: Use --data-urlencode
curl -X POST "http://localhost:8080/notify" --data-urlencode "message=Olá DIP! 🚀"
```

### Verificar se a aplicação está rodando
```bash
curl http://localhost:8080/info
# Se retornar erro, execute: ./mvnw spring-boot:run
```

---

**Resumo**: Este exemplo mostra como o DIP permite flexibilidade e manutenibilidade através de configuração externa, mantendo o código desacoplado e seguindo princípios SOLID.