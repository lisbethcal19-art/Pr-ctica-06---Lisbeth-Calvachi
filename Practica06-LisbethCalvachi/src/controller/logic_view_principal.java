package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import view.view_principal;

public class logic_view_principal implements ActionListener {
	private view_principal vp;

	public logic_view_principal(view_principal vp_) {
		this.vp = vp_;
		this.vp.btn_generar.addActionListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == vp.btn_generar) {
			vp.txt_resultado.setText("");
			vp.btn_generar.setEnabled(false);
			Thread proceso = new Thread(() -> ejecutarDocentes());
			proceso.start();
		}
	}

	private void ejecutarDocentes() {
		HiloDocente[] docentes = new HiloDocente[5];
		for (int i = 0; i < docentes.length; i++) {
			docentes[i] = new HiloDocente("DOCENTE " + (i + 1), vp);
		}
		try {
			for (HiloDocente docente : docentes) {
				docente.start();
				docente.join();
			}
		} catch (InterruptedException ex) {
			ex.printStackTrace();
		}
		vp.btn_generar.setEnabled(true);
	}
}
