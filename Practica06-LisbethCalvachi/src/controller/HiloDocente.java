package controller;

import model.Curso;
import view.view_principal;

public class HiloDocente extends Thread {
	private String nombre;
	private Curso curso = new Curso();
	private view_principal vp;

	public HiloDocente(String nombre, view_principal vp) {
		this.nombre = nombre;
		this.vp = vp;
	}

	@Override
	public void run() {
		double[][] est = curso.getEst();

		for (int e = 0; e < est.length; e++) {
			for (int n = 0; n < 10; n++) {
				double nota = Math.random() * 10;
				while (nota <= 2) {
					nota = Math.random() * 10;
				}
				est[e][n] = nota;
			}
		}

		vp.txt_resultado.append(nombre + " termino de registrar las notas\n");
	}
}
