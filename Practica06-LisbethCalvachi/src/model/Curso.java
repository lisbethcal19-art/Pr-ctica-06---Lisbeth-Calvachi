package model;

public class Curso {
	private double[][] est = new double[30][12];

	public double[][] getEst() {
		return est;
	}

	public double estado(double promedio) {
		if (promedio >= 70) {
			return 1;
		}
		if (promedio >= 65) {
			return 2;
		}
		return 3;
	}

	public String textoEstado(double estado) {
		switch ((int) estado) {
		case 1:
			return "APROBADO";
		case 2:
			return "SUSPENSO";
		default:
			return "REPROBADO";
		}
	}
}
