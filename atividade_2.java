let inputCelsius;
let button;
let resultado = "";

function setup() {
  createCanvas(400, 300);
  background(220);

  textSize(16);
  textAlign(LEFT, TOP);
  text("Digite a temperatura em Celsius (°C):", 20, 30);

  inputCelsius = createInput();
  inputCelsius.position(20, 60);
  inputCelsius.size(100);

  button = createButton('Converter');
  button.position(130, 60);
  button.mousePressed(converterTemperatura);
}

function converterTemperatura() {
  let celsius = float(inputCelsius.value());

  if (isNaN(celsius)) {
    resultado = "Por favor, digite um número válido!";
  } else {
    let fahrenheit = (celsius * 9 / 5) + 32;
    let kelvin = celsius + 273.15;

    resultado = "===== RESULTADOS =====\n";
    resultado += "Temperatura original em Celsius: " + celsius.toFixed(2) + " °C\n";
    resultado += "Temperatura convertida em Fahrenheit: " + fahrenheit.toFixed(2) + " °F\n";
    resultado += "Temperatura convertida em Kelvin: " + kelvin.toFixed(2) + " K";
  }
  redraw();
}

function draw() {
  background(220);
  textSize(16);
  textAlign(LEFT, TOP);
  text("Digite a temperatura em Celsius (°C):", 20, 30);
  
  textSize(14);
  drawTextMultiline(resultado, 20, 120, 20);
  
  noLoop();
}

function drawTextMultiline(txt, x, y, lineHeight) {
  let linhas = txt.split('\n');
  for (let i = 0; i < linhas.length; i++) {
    text(linhas[i], x, y + i * lineHeight);
  }
}
