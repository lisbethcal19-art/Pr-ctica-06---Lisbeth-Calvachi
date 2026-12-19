package controller;

import model.Curso;
import view.view_principal;

public class HiloDocente extends Thread {
	private String nombre;
	private Curso curso = new Curso();
	private view_principal vp;
	private int[] contador = new int[3];
	private double promedioCurso;

	public HiloDocente(String nombre, view_principal vp) {
		this.nombre = nombre;
		this.vp = vp;
	}

	@Override
	public void run() {
		generarNotas();
		calcularResultados();
		mostrarTabla();
	}

	private void generarNotas() {
		double[][] est = curso.getEst();
		for (int e = 0; e < est.length; e++) {
			for (int n = 0; n < 10; n++) {
				double nota;
				do {
					nota = Math.random() * 10;
				} while (nota <= 2);
				est[e][n] = nota;
			}
		}
	}

	private void calcularResultados() {
		double[][] est = curso.getEst();
		double acumulado = 0;
		for (double[] fila : est) {
			double suma = 0;
			for (int n = 0; n < 10; n++) {
				suma += fila[n];
			}
			fila[10] = suma / 10 * 10;
			fila[11] = curso.estado(fila[10]);
			contador[(int) fila[11] - 1]++;
			acumulado += fila[10];
		}
		promedioCurso = acumulado / est.length;
	}

	private String porcentaje(int cantidad) {
		return Math.round(cantidad * 100.0 / curso.getEst().length) + "%";
	}

	private void mostrarTabla() {
		double[][] est = curso.getEst();
		String linea = "-".repeat(84) + "\n";
		String salida = "  " + nombre + "\n" + linea;
		salida += String.format("%-13s", "ALUMNO");
		for (int n = 1; n <= 10; n++) {
			salida += String.format("%5s", "N" + n);
		}
		salida += String.format("%10s  %s%n", "PROMEDIO", "ESTADO") + linea;

		for (int e = 0; e < est.length; e++) {
			salida += String.format("%-13s", "estudiante" + (e + 1));
			for (int n = 0; n < 10; n++) {
				salida += String.format("%5.1f", est[e][n]);
			}
			salida += String.format("%10.1f  %s%n", est[e][10], curso.textoEstado(est[e][11]));
		}

		salida += linea;
		salida += "Promedio total:   " + String.format("%.2f", promedioCurso) + "/100\n";
		salida += "% de Aprobados:   " + porcentaje(contador[0]) + "\n";
		salida += "% de Suspensos:   " + porcentaje(contador[1]) + "\n";
		salida += "% de Reprobados:  " + porcentaje(contador[2]) + "\n\n\n";

		vp.txt_resultado.append(salida);
	}
}
