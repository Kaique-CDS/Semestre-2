// Exercício 6 – Somatório de números pares

function somaPares(n) {
    let soma = 0;
    for (let i = 2; i <= n; i += 2) {
        soma += i;
    }
    return soma;
}

// Testes
console.log(somaPares(10)); // 30 (2+4+6+8+10)
console.log(somaPares(7));  // 12 (2+4+6)