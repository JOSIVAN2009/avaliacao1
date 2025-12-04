let notas = [];
let inputNotas = [];
let button;
let resultado = "";

function setup() {
  createCanvas(600, 400);
  background(220);
  textSize(16);
  textAlign(LEFT, TOP);
  text("Digite as 8 notas do aluno:", 20, 30);

  // Inputs
  for (let i = 0; i < 8; i++) {
    inputNotas[i] = createInput();
    inputNotas[i].position(20, 60 + i * 30);
    inputNotas[i].size(50);
  }

  // Botão
  button = createButton('Calcular Médias');
  button.position(100, 60 + 8 * 30);
  button.mousePressed(calcularMedias);
}

function calcularMedias() {
  resultado = "";

  for (let i = 0; i < 8; i++) {
    notas[i] = float(inputNotas[i].value());
  }

  let mediaBimestre1 = notas[0];
  let mediaBimestre2 = notas[1];
  let mediaBimestre3 = notas[2];
  let mediaBimestre4 = notas[3];

  let mediaSemestre1 = (mediaBimestre1 + mediaBimestre2) / 2;
  let mediaSemestre2 = (mediaBimestre3 + mediaBimestre4) / 2;

  let mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2;

  resultado += "===== RESULTADOS =====\n";
  resultado += "Médias Bimestrais:\n";
  resultado += "1º Bimestre: " + mediaBimestre1.toFixed(2) + "\n";
  resultado += "2º Bimestre: " + mediaBimestre2.toFixed(2) + "\n";
  resultado += "3º Bimestre: " + mediaBimestre3.toFixed(2) + "\n";
  resultado += "4º Bimestre: " + mediaBimestre4.toFixed(2) + "\n\n";

  resultado += "Médias Semestrais:\n";
  resultado += "1º Semestre: " + mediaSemestre1.toFixed(2) + "\n";
  resultado += "2º Semestre: " + mediaSemestre2.toFixed(2) + "\n\n";

  resultado += "Média Final: " + mediaFinal.toFixed(2);

  redraw();
}

function drawTextMultiline(txt, x, y, lineHeight) {
  let linhas = txt.split('\n');
  for (let i = 0; i < linhas.length; i++) {
    text(linhas[i], x, y + i * lineHeight);
  }
}

function draw() {
  background(220);
  textSize(16);
  textAlign(LEFT, TOP);
  text("Digite as 8 notas do aluno:", 20, 30);

  textSize(14);
  textAlign(RIGHT, TOP);  // Alinha pelo lado direito
  let margemDireita = 20;
  let xDireita = width - margemDireita;
  let yInicio = 40;

  drawTextMultiline(resultado, xDireita, yInicio, 20);

  noLoop();
}
