package vista;
import conexion.JpaUtil;
import dao.orm.*;
import modelo.orm.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.math.BigDecimal;
public class VentanaPrincipalORM extends JFrame {
    private final SocioDAOOrm socios = new SocioDAOOrm();
    private final LibroDAOOrm libros = new LibroDAOOrm();
    private final JLabel estado = new JLabel("Pulsa Recargar cuando hayas implementado el DAO.");
    public VentanaPrincipalORM() {
        super("Librería El Marcapáginas — ORM");
        setSize(950,480); setLocationRelativeTo(null); setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        JTabbedPane tabs = new JTabbedPane(); tabs.addTab("Socios", panel(true)); tabs.addTab("Libros", panel(false));
        add(tabs); add(estado,BorderLayout.SOUTH);
        addWindowListener(new WindowAdapter(){public void windowClosed(WindowEvent e){JpaUtil.cerrar();}});
    }
    private JPanel panel(boolean socio) {
        JPanel panel = new JPanel(new BorderLayout()); JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT));
        DefaultTableModel m = new DefaultTableModel(socio ? new String[]{"ID","Nombre","Email","Activo"}:new String[]{"ID","Título","Autor","Precio","Stock"},0){public boolean isCellEditable(int r,int c){return false;}};
        JTable tabla = new JTable(m); panel.add(new JScrollPane(tabla)); panel.add(barra,BorderLayout.NORTH);
        Runnable cargar = () -> { if(socio) mostrarSocios(m,socios.listar()); else mostrarLibros(m,libros.listar()); };
        boton(barra,"Recargar",cargar);
        boton(barra,"Buscar ID",()->{int id=entero("ID"); if(socio){var x=socios.buscar(id); mostrarSocios(m,x==null?java.util.List.of():java.util.List.of(x));}else{var x=libros.buscar(id); mostrarLibros(m,x==null?java.util.List.of():java.util.List.of(x));}});
        boton(barra,"Filtrar",()->{if(socio) mostrarSocios(m,socios.filtrar(pedir("Nombre contiene"))); else mostrarLibros(m,libros.filtrar(entero("Stock inferior a")));});
        boton(barra,"Nuevo",()->{if(socio) socios.insertar(formSocio(null)); else libros.insertar(formLibro(null)); cargar.run();});
        boton(barra,"Editar",()->{int id=id(tabla); boolean ok=socio?socios.actualizar(formSocio(id)):libros.actualizar(formLibro(id)); if(!ok) throw new IllegalStateException("No existe"); cargar.run();});
        boton(barra,"Eliminar",()->{int id=id(tabla); if(JOptionPane.showConfirmDialog(this,"Eliminar ID "+id+"?","Confirmar",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION)return; boolean ok=socio?socios.eliminar(id):libros.eliminar(id); if(!ok)throw new IllegalStateException("No existe"); cargar.run();});
        if(!socio) boton(barra,"Traspasar stock",()->{libros.traspasarStock(entero("ID origen"),entero("ID destino"),entero("Cantidad")); cargar.run();});
        return panel;
    }
    private void boton(JPanel p,String texto,Runnable accion){JButton b=new JButton(texto);p.add(b);b.addActionListener(e->{try{accion.run();estado.setText("Operación completada");}catch(java.util.concurrent.CancellationException ex){estado.setText("Cancelado");}catch(RuntimeException ex){estado.setText("Error: "+ex.getMessage());JOptionPane.showMessageDialog(this,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);}});}
    private String pedir(String etiqueta){String s=JOptionPane.showInputDialog(this,etiqueta);if(s==null)throw new java.util.concurrent.CancellationException();if(s.isBlank())throw new IllegalArgumentException("Campo obligatorio");return s.trim();}
    private int entero(String etiqueta){return Integer.parseInt(pedir(etiqueta));}
    private int id(JTable t){int r=t.getSelectedRow();if(r<0)throw new IllegalArgumentException("Selecciona una fila");return (Integer)t.getValueAt(r,0);}
    private SocioEntidad formSocio(Integer id){String n=pedir("Nombre"),e=pedir("Email");if(!e.contains("@"))throw new IllegalArgumentException("Email inválido");String a=pedir("Activo (true/false)");if(!a.equalsIgnoreCase("true")&&!a.equalsIgnoreCase("false"))throw new IllegalArgumentException("Activo inválido");return new SocioEntidad(id,n,e,Boolean.parseBoolean(a));}
    private LibroEntidad formLibro(Integer id){String t=pedir("Título"),a=pedir("Autor");BigDecimal p=new BigDecimal(pedir("Precio (punto decimal)"));int s=entero("Stock");if(p.signum()<0||s<0)throw new IllegalArgumentException("Precio y stock no negativos");return new LibroEntidad(id,t,a,p,s);}
    private void mostrarSocios(DefaultTableModel m,java.util.List<SocioEntidad> xs){m.setRowCount(0);for(var x:xs)m.addRow(new Object[]{x.getId(),x.getNombre(),x.getEmail(),x.isActivo()});}
    private void mostrarLibros(DefaultTableModel m,java.util.List<LibroEntidad> xs){m.setRowCount(0);for(var x:xs)m.addRow(new Object[]{x.getId(),x.getTitulo(),x.getAutor(),x.getPrecio(),x.getStock()});}
}
