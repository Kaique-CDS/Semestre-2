// Exercício 4 – Converter temperatura Celsius → Fahrenheit

function celsiusParaFahrenheit(celsius) {
    return (celsius * 9/5) + 32;
}

// Testes
console.log(celsiusParaFahrenheit(0));   // 32
console.log(celsiusParaFahrenheit(25));  // 77
console.log(celsiusParaFahrenheit(100)); // 212