#!/bin/bash

# Script para testar o Princípio da Inversão de Dependência
BASE_URL="http://localhost:8080"

echo "🧪 Testando Demonstração DIP com Configuração Externa"
echo "===================================================="
echo

# Verificar se a aplicação está rodando
echo "📡 Verificando se a aplicação está online..."
if ! curl -s "$BASE_URL/info" > /dev/null; then
    echo "❌ Aplicação não está rodando!"
    echo "💡 Execute: ./mvnw spring-boot:run"
    exit 1
fi
echo "✅ Aplicação está online!"
echo

# Testar endpoint de informações
echo "📖 Informações sobre DIP:"
echo "curl $BASE_URL/info"
curl -s "$BASE_URL/info"
echo
echo

# Testar notificação com configuração atual
echo "🧪 Testando notificação com configuração atual:"
echo "curl -X POST \"$BASE_URL/notify?message=Teste DIP\""
curl -X POST "$BASE_URL/notify" --data-urlencode "message=Olá DIP! 🚀"
echo
echo

echo "✅ Teste concluído!"
echo
echo "Para testar outras implementações:"
echo "1. Pare a aplicação (Ctrl+C)"
echo "2. Edite application.properties:"
echo "   app.notifier.type=sms     # para SMS"
echo "   app.notifier.type=gmail   # para Gmail"
echo "3. Reinicie: ./mvnw spring-boot:run"
echo "4. Execute novamente este script"