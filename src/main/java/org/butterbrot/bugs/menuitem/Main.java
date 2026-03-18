package org.butterbrot.bugs.menuitem;

import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import java.awt.Color;
import java.awt.HeadlessException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class Main extends JFrame implements MouseListener, ActionListener {
	private JPopupMenu popupMenu;
	private final JComponent component;
	public static void main(String[] args) throws UnsupportedLookAndFeelException, ClassNotFoundException, InstantiationException, IllegalAccessException {
		UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		Main main = new Main();
		main.setDefaultCloseOperation(EXIT_ON_CLOSE);
		main.setVisible(true);
	}

	public Main() throws HeadlessException {
		setSize(400, 400);
		component = new JPanel();
		component.setSize(400, 400);
		component.addMouseListener(this);
		add(component);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		popupMenu.setVisible(false);
		popupMenu = null;
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		popupMenu = new JPopupMenu();
		JMenuItem menuItem = new JMenuItem("Icon", new ColorIcon(20, 20, Color.BLACK));
		menuItem.setMnemonic(KeyEvent.VK_I);
		menuItem.addActionListener(this);
		menuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_I, 0));
		menuItem.setHorizontalAlignment(SwingConstants.LEFT);
		menuItem.setHorizontalTextPosition(SwingConstants.RIGHT);
		menuItem.setIconTextGap(4);

		popupMenu.add(menuItem);
		popupMenu.show(component, e.getX(), e.getY());
		popupMenu.setVisible(true);

	}

	@Override
	public void mousePressed(MouseEvent e) {

	}

	@Override
	public void mouseReleased(MouseEvent e) {

	}

	@Override
	public void mouseEntered(MouseEvent e) {

	}

	@Override
	public void mouseExited(MouseEvent e) {

	}
}
