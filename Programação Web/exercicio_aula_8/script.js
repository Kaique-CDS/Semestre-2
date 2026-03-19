function calcularIMC() {
    // Captura os valores dos campos usando document.getElementById
    var pesoStr = document.getElementById('peso').value;  // Peso em kg
    var alturaStr = document.getElementById('altura').value;  // Altura em metros
    
    // Converte os valores para números (float)
    var peso = parseFloat(pesoStr);
    var altura = parseFloat(alturaStr);
    
    // Validação: Verifica se os valores são números válidos e se a altura é maior que zero
    if (isNaN(peso) || isNaN(altura) || altura <= 0) {
        document.getElementById('resultado').innerHTML = 'Por favor, insira valores válidos para peso e altura.';
        return;  // Sai da função se inválido
    }
    
    // Cálculo do IMC: IMC = peso / (altura * altura)
    var imc = peso / (altura * altura);
    
    // Determinação da classificação com base no IMC
    var classificacao = '';
    if (imc < 18.5) {
        classificacao = 'Abaixo do peso';
    } else if (imc < 24.9) {
        classificacao = 'Peso normal';
    } else if (imc < 29.9) {
        classificacao = 'Sobrepeso';
    } else {
        classificacao = 'Obesidade';
    }
    
    // Exibe o resultado na div com id "resultado"
    document.getElementById('resultado').innerHTML = 
        'Seu IMC é ' + imc.toFixed(2) + ' - Classificação: ' + classificacao;
}