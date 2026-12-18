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
			new Thread(new Runnable() {
				public void run() {
					try {
						HiloDocente docente1 = new HiloDocente("DOCENTE 1", vp);
						docente1.start();
						docente1.join();
					} catch (InterruptedException ex) {
						ex.printStackTrace();
					}
				}
			}).start();
		}
	}
}
