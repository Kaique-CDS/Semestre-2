// Exercício 7 – Número primo

function ehPrimo(num) {
    if (num <= 1) return false;
    for (let i = 2; i <= Math.sqrt(num); i++) {
        if (num % i === 0) return false;
    }
    return true;
}

// Testes
console.log(ehPrimo(2));  // true
console.log(ehPrimo(4));  // false
console.log(ehPrimo(17)); // true