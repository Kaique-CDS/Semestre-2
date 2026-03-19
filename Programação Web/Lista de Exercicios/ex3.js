// Exercício 3 – Calcular desconto em produto

function calcularDesconto(preco, desconto) {
    return preco - (preco * (desconto / 100));
}

// Testes
console.log(calcularDesconto(100, 10)); // 90
console.log(calcularDesconto(250, 25)); // 187.5