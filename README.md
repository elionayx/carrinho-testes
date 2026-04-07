# Projeto: Carrinho de Compras com Testes Unitários

## 📌 Descrição
Aplicação simples que simula um carrinho de compras com foco em testes unitários.

---

## ✅ Regras de Negócio Testadas

- Não permitir preço negativo
- Não permitir quantidade zero ou negativa
- Calcular total corretamente
- Aplicar desconto entre 0% e 100%
- Carrinho vazio deve retornar total 0

---

## 🧪 Testes

Foram criados testes para:

- Sucesso:
    - Adição de item
    - Cálculo de total
    - Aplicação de desconto

- Falha:
    - Preço inválido
    - Desconto inválido

---

## ▶️ Como executar

```bash
mvn clean test