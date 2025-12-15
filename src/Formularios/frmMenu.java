
package Formularios;

import java.awt.Color;
import java.awt.Font;
import java.awt.HeadlessException;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JToggleButton;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;



import pantallpersonalizada.Animated;
import pantallpersonalizada.Conexion;




public final class frmMenu extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmMenu.class.getName());

    Animated ColorOp = new Animated();
    
    Conexion con = new Conexion();
    public static Connection cn;
    public static Statement st;
    public static ResultSet rs;
    DefaultTableModel modeloMenu;
    DefaultTableModel modeloReserva;
    DefaultTableModel modeloUsuario;
    DefaultTableModel modeloPedidos;
    DefaultTableModel modeloFinalizarPedido;
    
    
    int idEmp;
    static double total;
    double sub_total;
    double igv;
            
    
    public frmMenu() {
        initComponents();
        iconoFormulario();
        ColorOp.AnimattInicio();
        Pestañas.setSelectedIndex(6);
        total = 0;
        sub_total = 0.0;
        igv = 0.0;
        Cantidad.setText("1");
        //Imagenes
        ImagenMenu();
        ImagenUsuario();
        ImagenPedidos();
        ImagenSala();
        ImagenConfiguraciones();
        ImagenReserva();
        ImagenInicio();
        //
        botones();
        buscarMesasReservadas();
        //
        listarMenu();     
        id_autoincrementableMenu();
        inhabilitar_txtMenu();
        inhabilitar_btn();
        //
        listarReserva();
        id_autoincrementableReserva();
        //
        listarUsuario();
        id_autoincrementableUsuario();
        inhabilitar_txtUsuario();
        inhabilitar_btnUsuario();
        //
        listarPedido();
    }
    
   //Icono del formulario
   public void iconoFormulario(){
        URL url = getClass().getResource("/icons/cocinero.png");
        ImageIcon icono_formulario = new ImageIcon(url);
        setIconImage(icono_formulario.getImage());
        
    }
    
   //imagen Menu
   public void ImagenMenu (){
        ImageIcon menu;
        menu = new ImageIcon(getClass().getResource("/icons/chef.jpg"));
        Icon pngmenu = new ImageIcon(menu.getImage().getScaledInstance(1200, 620,Image.SCALE_DEFAULT));
        lblMenu2.setIcon(pngmenu);
   }
   
   //imagen Usuario
   public void ImagenUsuario (){
        ImageIcon usuario;
        usuario = new ImageIcon(getClass().getResource("/icons/usuarios.jpg"));
        Icon pngusuario = new ImageIcon(usuario.getImage().getScaledInstance(1200, 620,Image.SCALE_DEFAULT));
        lblUsuarios2.setIcon(pngusuario);
   }
   
   //imagen Pedidos
   public void ImagenPedidos (){
        ImageIcon pedidos;
        pedidos = new ImageIcon(getClass().getResource("/icons/pedidos.jpg"));
        Icon pngPedidos = new ImageIcon(pedidos.getImage().getScaledInstance(1200, 620,Image.SCALE_DEFAULT));
        lblPedidos2.setIcon(pngPedidos);
   }
   
   //imagen Sala
   public void ImagenSala (){
        ImageIcon sala;
        sala = new ImageIcon(getClass().getResource("/icons/sala.jpg"));
        Icon pngsala = new ImageIcon(sala.getImage().getScaledInstance(1200, 620,Image.SCALE_DEFAULT));
        lblSala2.setIcon(pngsala);
   }
    
   //imagen Configuraciones
   public void ImagenConfiguraciones (){
        ImageIcon Configuracion;
        Configuracion = new ImageIcon(getClass().getResource("/icons/configuraciones.jpg"));
        Icon pngconf = new ImageIcon(Configuracion.getImage().getScaledInstance(1200, 620,Image.SCALE_DEFAULT));
        lblConf2.setIcon(pngconf);
   }
   
   //imagen Configuraciones
   public void ImagenReserva (){
        ImageIcon reserva;
        reserva = new ImageIcon(getClass().getResource("/icons/reserva.jpg"));
        Icon pngReser = new ImageIcon(reserva.getImage().getScaledInstance(1200, 620,Image.SCALE_DEFAULT));
        lblReserva.setIcon(pngReser);
   }
   
   public void ImagenInicio (){
        ImageIcon inicio;
        inicio = new ImageIcon(getClass().getResource("/icons/inicio.jpg"));
        Icon pngInicio = new ImageIcon(inicio.getImage().getScaledInstance(1200, 620,Image.SCALE_DEFAULT));
        lblInicioI.setIcon(pngInicio);
   }
   
    public void busqueda_porMenu(){
        modeloMenu = (DefaultTableModel) tblMenuDelDia.getModel();
        TableRowSorter<DefaultTableModel> tabla = new TableRowSorter<>(modeloMenu);
        tblMenuDelDia.setRowSorter(tabla);
        tabla.setRowFilter(RowFilter.regexFilter(txtBuscar.getText()));
    }
    
    public void busqueda_porReserva(){
        modeloReserva = (DefaultTableModel) tblReserva.getModel();
        TableRowSorter<DefaultTableModel> tabla = new TableRowSorter<>(modeloReserva);
        tblReserva.setRowSorter(tabla);
        tabla.setRowFilter(RowFilter.regexFilter(txtBuscar.getText()));
    }
    
    public void busqueda_porUsuario(){
        modeloUsuario = (DefaultTableModel) tblUsuario.getModel();
        TableRowSorter<DefaultTableModel> tabla = new TableRowSorter<>(modeloUsuario);
        tblUsuario.setRowSorter(tabla);
        tabla.setRowFilter(RowFilter.regexFilter(txtBuscar.getText()));
    }
   
   //instanciar
   int filas = 3;
   int columnas = 4;
   int largoBoton = 140;
   int anchoBoton = 100;
   int ejeX = 100;
   int ejeY = 100;
   
   String [] Mensaje = {"SI","NO","MODIFICAR"};
   
    
   public JToggleButton[][] JTBotones = new JToggleButton[filas][columnas];
   
   public void botones (){
       
       int ContadorMesas = 1;
       Font fuenteLetra = new Font("arial",Font.BOLD,14);
       
       ImageIcon mesa;
       mesa = new ImageIcon(getClass().getResource("/icons/conferencia.png"));
       Icon pngmenu = new ImageIcon(mesa.getImage().getScaledInstance(70,70,Image.SCALE_DEFAULT)); 
       
       JTBotones = new JToggleButton[filas][columnas];
       
       for (int i = 0; i < filas; i++) {
           
           for (int j = 0; j < columnas; j++) {
               
               JTBotones[i][j] = new JToggleButton();
               JTBotones[i][j].setBounds(ejeX, ejeY, largoBoton, anchoBoton);
               JTBotones[i][j].setText("Mesa " + ContadorMesas);
               JTBotones[i][j].setFont(fuenteLetra);
               JTBotones[i][j].setBackground(new Color(14,196,98));
               JTBotones[i][j].setIcon(pngmenu);
               JTBotones[i][j].setHorizontalTextPosition(JTBotones[i][j].CENTER);
               JTBotones[i][j].setVerticalTextPosition(JTBotones[i][j].BOTTOM);     
               
               ActionBotones accion = new ActionBotones();
               JTBotones[i][j].addActionListener(accion);
               
               pnlSalasB.add( JTBotones[i][j]);
               
               ContadorMesas++;
               ejeX += 250;
           }
           ejeX = 100;
           ejeY += 120;
       }
   }  
   
   public void ReservarMesa(int numeroMesa){
       
       String sql = "UPDATE tblSalas SET reservado = 'si' WHERE id_mesa = " + numeroMesa;
       try {
            cn = con.establerConexion();
            st = cn.createStatement();
            st.executeUpdate(sql);
       
           
          
       } catch (HeadlessException | SQLException e) {
           System.out.println("error;" + e);
       }finally{
           con.cierreConexion();
       }
   }
   
   public void Quitarrserva(int numeroMesa){
       
       String sql = "UPDATE tblSalas SET reservado = 'no' WHERE id_mesa = " + numeroMesa;
       try {
            cn = con.establerConexion();
            st = cn.createStatement();
            int mensaje =st.executeUpdate(sql);
       
           if (mensaje > 0) {
               JOptionPane.showMessageDialog(null, "se ha quitado la reservacion");
           }else{
               JOptionPane.showMessageDialog(null, "Error al actualizar el estado de la mesa");
           }
          
       } catch (HeadlessException | SQLException e) {
           System.out.println("error;" + e);
       }finally{
           con.cierreConexion();
       }
   }
            
   public void buscarMesasReservadas (){
   
      try {
            cn = con.establerConexion();
            String sql = "SELECT id_mesa, reservado FROM tblSalas";          
            st = cn.createStatement();
            rs = st.executeQuery(sql);
            
            int numero;
            String reservado;
            
            while (rs.next()) {              
                numero = rs.getInt("id_mesa");
                reservado = rs.getString("reservado");
                
                for (int i = 0; i < filas; i++) {
                    for (int j = 0; j < columnas; j++) {
                        
                        if (JTBotones [i][j].getText().length()== 6) {
                            
                            String numeroLetra = JTBotones [i][j].getText().charAt(5)+ "";
                            int numeroN = Integer.parseInt(numeroLetra);
                            if ((numero == numeroN) && (reservado.equals("si"))) {
                                JTBotones [i][j].setBackground(Color.red);
                                JTBotones [i][j].setSelected(true);
                            }
                            
                        }else if(JTBotones [i][j].getText().length()== 7) {
                            
                            String numeroLetra = JTBotones [i][j].getText().charAt(5)+ "" + JTBotones [i][j].getText().charAt(6);
                            int numeroN = Integer.parseInt(numeroLetra);
                            if ((numero == numeroN) && (reservado.equals("si"))) {
                                JTBotones [i][j].setBackground(Color.red);
                                JTBotones [i][j].setSelected(true);
                            }
                        }
                    }
                }   
            }
            
      }catch(SQLException e){
          System.out.println("Error " + e);
      }
   }
   
   public class ActionBotones implements ActionListener{

   @Override
   public void actionPerformed(ActionEvent ae) {
            
            for (int i = 0; i < filas; i++) {
                for (int j = 0; j < columnas; j++) {
                    
                    if (ae.getSource().equals(JTBotones[i][j])) {
                        
                        if (JTBotones[i][j].isSelected()) {                       
                            int M = JOptionPane.showConfirmDialog(null,"Desea continuar");
                            
                            if (M == 0) {
                                String mostrar = JTBotones[i][j].getText();
                                txtMesa.setText(mostrar);
                                Pestañas.setSelectedIndex(5);
                                btnRegresar.setEnabled(false);
                                JTBotones[i][j].setBackground(Color.red);
                                
                            }else if(M == 1){
                                JTBotones[i][j].setSelected(false);
                            }
                            
                            
                        }else{
                             int N = JOptionPane.showOptionDialog(null,"¿Desea cancelar la reservacion?","",JOptionPane.YES_NO_CANCEL_OPTION,JOptionPane.INFORMATION_MESSAGE,null,Mensaje,Mensaje[0]);  
                            if (N == 0){
                                JTBotones[i][j].setBackground(new Color(14,196,98));
                            if (JTBotones[i][j].getText().length() == 6) {
                                String numeroLetra = JTBotones[i][j].getText().charAt(5)+ "";
                                int numero = Integer.parseInt(numeroLetra);
                                Quitarrserva(numero);
                            }else if(JTBotones[i][j].getText().length() == 7){
                                String numeroLetra = JTBotones[i][j].getText().charAt(5)+ "" + JTBotones[i][j].getText().charAt(6);
                                int numero = Integer.parseInt(numeroLetra);
                                Quitarrserva(numero);
                                }    
                             }else if (N == 1){
                                JTBotones[i][j].setSelected(true);
                             }else{
                             String mostrar = JTBotones[i][j].getText();
                             txtMesa.setText(mostrar);
                             Pestañas.setSelectedIndex(5);
                             JTBotones[i][j].setSelected(true);
                             }
                        }
                    }
                }
            }
        }
   
   }
   
   /////////////////Menu//////////////////////
   
   public final void listarMenu() {
        String sql = " SELECT * FROM tblMenu";
        try {
            cn = con.establerConexion();
            st = cn.createStatement();
            rs = st.executeQuery(sql);
            Object[] emp = new Object[3];
            modeloMenu = (DefaultTableModel) tblMenuDelDia.getModel();
            while (rs.next()) {
                emp[0] = rs.getString("id_nuevoPlato");
                emp[1] = rs.getString("nuevo_plato");
                emp[2] = rs.getString("precio");
                modeloMenu.addRow(emp);
            }
            tblMenuDelDia.setModel(modeloMenu);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error " + e.toString(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            con.cierreConexion();
        }
    }
   
   public void modificarMenu(){
        idEmp = Integer.parseInt(txtIdNuevoPlato.getText());
        String plato = txtNuevoPlato.getText();
        String precio = txtPrecioNuevoPlato.getText();
        
        
        if (plato.equals("") || precio.equals("")) {
            JOptionPane.showMessageDialog(null, "Seleccione el registro del Menu", "Advertencia", JOptionPane.WARNING_MESSAGE);
            limpiarTablaMenu(modeloMenu);
        }
        else{
            String sql = "UPDATE tblMenu SET nuevo_plato='"+plato+"',precio='"+precio+"' WHERE id_nuevoPlato= "+idEmp;
            try {
                cn = con.establerConexion();
                st = cn.createStatement();
                st.executeUpdate(sql);
                JOptionPane.showMessageDialog(null, "Menu actualizado", "Mensaje", JOptionPane.PLAIN_MESSAGE);
                limpiarTablaMenu(modeloMenu);
            } catch (HeadlessException | SQLException e) {
                JOptionPane.showMessageDialog(null, "Error " + e.toString(), "Error", JOptionPane.ERROR_MESSAGE);
                limpiarTablaMenu(modeloMenu);
            } finally {
                con.cierreConexion();
            }
        } 
    }
    
   public void registrarMenu() {
        try {

            int id = Integer.parseInt(txtIdNuevoPlato.getText());
            String plato = txtNuevoPlato.getText();
            String precio = txtPrecioNuevoPlato.getText();
  
            if (Integer.toString(id).equals("") || plato.equals("") || precio.equals("")) {
                JOptionPane.showMessageDialog(null, "Ingrese el registro del menu", "Advertencia", JOptionPane.WARNING_MESSAGE);
                limpiarTablaMenu(modeloMenu);
                txtIdNuevoPlato.requestFocus();
            } else {

                String sql = "INSERT INTO tblMenu (id_nuevoPlato,nuevo_plato,precio) "
                        + "VALUES('" + id + "','" + plato + "','" + precio + "')";
                cn = con.establerConexion();
                st = cn.createStatement();
                st.executeUpdate(sql);
                JOptionPane.showMessageDialog(null, "Menu registrado Exitosamente", "Mensaje", JOptionPane.PLAIN_MESSAGE);
                limpiarTablaMenu(modeloMenu);
                inhabilitar_txtMenu();
            }

        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Error " + e.toString(), "Error", JOptionPane.ERROR_MESSAGE);
            limpiarTablaMenu(modeloMenu);
        } finally{
            con.cierreConexion();
        }
    }
   
   public void eliminarMenu(){
        idEmp = Integer.parseInt(txtIdNuevoPlato.getText());
        String sql = "DELETE FROM tblMenu WHERE id_nuevoPlato ="+idEmp;
        int seleccionado = tblMenuDelDia.getSelectedRow();
        if(seleccionado == -1){
            JOptionPane.showMessageDialog(null, "Seleccione el registro del menu", "Advertencia", JOptionPane.WARNING_MESSAGE);
            limpiarTablaMenu(modeloMenu);
        }
        else{
            try {
                cn = con.establerConexion();
                st = cn.createStatement();
                st.executeUpdate(sql);
                JOptionPane.showMessageDialog(null, "¡Menu eliminado!","Mensaje",JOptionPane.PLAIN_MESSAGE);
                limpiarTablaMenu(modeloMenu);
            } catch (HeadlessException | SQLException e) {
                JOptionPane.showMessageDialog(null, "Error " + e.toString(), "Error", JOptionPane.ERROR_MESSAGE);
                limpiarTablaMenu(modeloMenu);
            } finally {
                con.cierreConexion();
            }
        }
    }
   
   public final void id_autoincrementableMenu(){
        try {
            String sql = "SELECT id_nuevoPlato FROM tblMenu ORDER BY id_nuevoPlato DESC";
            cn = con.establerConexion();
            st = cn.createStatement();
            rs = st.executeQuery(sql);
            if(rs.next()){
                int id = rs.getInt(1);
                int n = id+1;
                txtIdNuevoPlato.setText(Integer.toString(n));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error " + e.toString(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            con.cierreConexion();
        }
    }
   
   public void limpiarTablaMenu(DefaultTableModel model) {
        for (int i = 0; tblMenuDelDia.getRowCount() > i; i++) {
            modeloMenu.removeRow(i);
            i = i - 1;
        }
    }
    
   public final void inhabilitar_txtMenu(){
        txtNuevoPlato.setEditable(false);
        txtPrecioNuevoPlato.setEditable(false);
    }
   
   public void habilitar_txtMenu(){
        txtNuevoPlato.setEditable(true);
        txtPrecioNuevoPlato.setEditable(true);
    }
   
   public final void inhabilitar_btn(){
        btnConfirmarNuevoPlato.setEnabled(false);
        btnEliminarNuevoPlato.setEnabled(false);
        btnModificarNuevoPlato.setEnabled(false);
    }
    
   public void limpiar_txtMenu() {
        txtIdNuevoPlato.setText(null);
        txtNuevoPlato.setText(null);
        txtPrecioNuevoPlato.setText(null);
    }
   
  
   
   /////////////////Reserva/////////////////
   
   public final void listarReserva() {
        String sql = " SELECT * FROM tblReserva";
        try {
            cn = con.establerConexion();
            st = cn.createStatement();
            rs = st.executeQuery(sql);
            Object[] emp = new Object[5];
            modeloReserva = (DefaultTableModel) tblReserva.getModel();
            while (rs.next()) {
                emp[0] = rs.getString("id_reserva");
                emp[1] = rs.getString("id_mesa");
                emp[2] = rs.getString("nombre");
                emp[3] = rs.getString("apellido");
                emp[4] = rs.getString("telefono");
                modeloReserva.addRow(emp);
            }
            tblReserva.setModel(modeloReserva);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error " + e.toString(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            con.cierreConexion();
        }
    }
   
   public void registrarReserva() {
        try {

            int id = Integer.parseInt(txtIdR.getText());
            String mesa = txtMesa.getText();
            String nombre = txtNombreR.getText();
            String apellido = txtApellidoR.getText();
            String telefono = txtTelefonoR.getText();
  
            if (Integer.toString(id).equals("") || mesa.equals("") || nombre.equals("") || apellido.equals("") || telefono.equals("")) {
                JOptionPane.showMessageDialog(null, "Ingrese el registro de la reserva", "Advertencia", JOptionPane.WARNING_MESSAGE);
                limpiarTablaReserva(modeloReserva);
                txtIdR.requestFocus();
            } else {

                String sql = "INSERT INTO tblReserva (id_reserva,id_mesa,nombre,apellido,telefono) "
                        + "VALUES('" + id + "','" + mesa + "','" + nombre + "','" + apellido + "','" + telefono + "')";
                cn = con.establerConexion();
                st = cn.createStatement();
                st.executeUpdate(sql);
                JOptionPane.showMessageDialog(null, "Reserva registrada exitosamente", "Mensaje", JOptionPane.PLAIN_MESSAGE);
                limpiarTablaReserva(modeloReserva);
              
            }

        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Error " + e.toString(), "Error", JOptionPane.ERROR_MESSAGE);
            limpiarTablaReserva(modeloReserva);
        } finally{
            con.cierreConexion();
        }
    }
   
   public void modificarReserva(){
        idEmp = Integer.parseInt(txtIdR.getText());
       
        String nombre = txtNombreR.getText();
        String apellido = txtApellidoR.getText();
        String telefono = txtTelefonoR.getText();        
        
        if (nombre.equals("") || apellido.equals("") || telefono.equals("")) {
            JOptionPane.showMessageDialog(null, "Seleccione el registro de la Reserva", "Advertencia", JOptionPane.WARNING_MESSAGE);
            limpiarTablaReserva(modeloReserva);
        }
        else{
            String sql = "UPDATE tblReserva SET nombre='"+nombre+"',apellido='"+apellido+"',telefono='"+telefono+"' WHERE id_reserva= "+idEmp;
            try {
                cn = con.establerConexion();
                st = cn.createStatement();
                st.executeUpdate(sql);
                JOptionPane.showMessageDialog(null, "Reserva actualizado", "Mensaje", JOptionPane.PLAIN_MESSAGE);
                limpiarTablaReserva(modeloReserva);
            } catch (HeadlessException | SQLException e) {
                JOptionPane.showMessageDialog(null, "Error " + e.toString(), "Error", JOptionPane.ERROR_MESSAGE);
                limpiarTablaReserva(modeloReserva);
            } finally {
                con.cierreConexion();
            }
        } 
    }
   
   public final void id_autoincrementableReserva(){
        try {
            String sql = "SELECT id_reserva FROM tblReserva ORDER BY id_reserva DESC";
            cn = con.establerConexion();
            st = cn.createStatement();
            rs = st.executeQuery(sql);
            if(rs.next()){
                int id = rs.getInt(1);
                int n = id+1;
                txtIdR.setText(Integer.toString(n));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error " + e.toString(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            con.cierreConexion();
        }
    }
   
   public void limpiarTablaReserva(DefaultTableModel model) {
        for (int i = 0; tblReserva.getRowCount() > i; i++) {
            modeloReserva.removeRow(i);
            i = i - 1;
        }
    }
   
   public void habilitar_txtReserva(){
        txtNombreR.setEditable(true);
        txtApellidoR.setEditable(true);
        txtTelefonoR.setEditable(true);
    }
    
   public void inhabilitar_txtReserva(){
        txtNombreR.setEditable(false);
        txtApellidoR.setEditable(false);
        txtTelefonoR.setEditable(false);
    }
   
   public void limpiar_txtReserva() {
        txtNombreR.setText(null);
        txtApellidoR.setText(null);
        txtTelefonoR.setText(null);
    }
   
  /////////////////////Usuario/////////////////////////
   
   public final void listarUsuario() {
        String sql = " SELECT * FROM tblUsuarios";
        try {
            cn = con.establerConexion();
            st = cn.createStatement();
            rs = st.executeQuery(sql);
            Object[] emp = new Object[6];
            modeloUsuario = (DefaultTableModel) tblUsuario.getModel();
            while (rs.next()) {
                emp[0] = rs.getString("id_usuario");
                emp[1] = rs.getString("nombre");
                emp[2] = rs.getString("apellido");
                emp[3] = rs.getString("telefono");
                emp[4] = rs.getString("direccion");
                emp[5] = rs.getString("clave");
                modeloUsuario.addRow(emp);
            }
            tblUsuario.setModel(modeloUsuario);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error " + e.toString(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            con.cierreConexion();
        }
    }
   
   public void modificarUsuario(){
        idEmp = Integer.parseInt(txtIdNuevo.getText());
        String nombre = txtNuevoNombre.getText();
        String apellido = txtNuevoApellido.getText();
        String telefono = txtNuevoTelefono.getText();
        String direccion = txtNuevoDireccion.getText(); 
        String clave = txtNuevaContraseña.getText(); 
        
        if (nombre.equals("") || apellido.equals("") || telefono.equals("") || direccion.equals("") || clave.equals("")) {
            JOptionPane.showMessageDialog(null, "Seleccione el registro de los usuarios", "Advertencia", JOptionPane.WARNING_MESSAGE);
            limpiarTablaUsuario(modeloUsuario);
        }
        else{
            String sql = "UPDATE tblUsuarios SET nombre='"+nombre+"',apellido='"+apellido+"',telefono='"+telefono+"',direccion='"+direccion+"',clave='"+clave+"' WHERE id_usuario= "+idEmp;
            try {
                cn = con.establerConexion();
                st = cn.createStatement();
                st.executeUpdate(sql);
                JOptionPane.showMessageDialog(null, "Usuario actualizado", "Mensaje", JOptionPane.PLAIN_MESSAGE);
                limpiarTablaUsuario(modeloUsuario);
            } catch (HeadlessException | SQLException e) {
                JOptionPane.showMessageDialog(null, "Error " + e.toString(), "Error", JOptionPane.ERROR_MESSAGE);
                limpiarTablaUsuario(modeloUsuario);
            } finally {
                con.cierreConexion();
            }
        } 
    }
    
   public void registrarUsuario() {
        try {

           int id = Integer.parseInt(txtIdNuevo.getText());
           String nombre = txtNuevoNombre.getText();
           String apellido = txtNuevoApellido.getText();
           String telefono = txtNuevoTelefono.getText();
           String direccion = txtNuevoDireccion.getText(); 
           String clave = txtNuevaContraseña.getText();
  
            if (Integer.toString(id).equals("") || nombre.equals("") || apellido.equals("") || telefono.equals("") || direccion.equals("") || clave.equals("")) {
                JOptionPane.showMessageDialog(null, "Ingrese el registro", "Advertencia", JOptionPane.WARNING_MESSAGE);
                limpiarTablaUsuario(modeloUsuario);
                txtIdNuevo.requestFocus();
            } else {

                String sql = "INSERT INTO tblUsuarios (id_usuario,nombre,apellido,telefono,direccion,clave) "
                        + "VALUES('" + id + "','" + nombre + "','" + apellido + "','" + telefono + "','" + direccion + "','" + clave + "')";
                cn = con.establerConexion();
                st = cn.createStatement();
                st.executeUpdate(sql);
                JOptionPane.showMessageDialog(null, "Usuario registrado Exitosamente", "Mensaje", JOptionPane.PLAIN_MESSAGE);
                limpiarTablaUsuario(modeloUsuario);
                inhabilitar_txtUsuario();
            }

        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Error " + e.toString(), "Error", JOptionPane.ERROR_MESSAGE);
            limpiarTablaUsuario(modeloUsuario);
        } finally{
            con.cierreConexion();
        }
    }
   
   public void eliminarUsuario(){
        idEmp = Integer.parseInt(txtIdNuevo.getText());
        String sql = "DELETE FROM tblUsuarios WHERE id_usuario ="+idEmp;
        int seleccionado = tblUsuario.getSelectedRow();
        if(seleccionado == -1){
            JOptionPane.showMessageDialog(null, "Seleccione el registro", "Advertencia", JOptionPane.WARNING_MESSAGE);
            limpiarTablaUsuario(modeloUsuario);
        }
        else{
            try {
                cn = con.establerConexion();
                st = cn.createStatement();
                st.executeUpdate(sql);
                JOptionPane.showMessageDialog(null, "¡Usuario eliminado!","Mensaje",JOptionPane.PLAIN_MESSAGE);
                limpiarTablaUsuario(modeloUsuario);
            } catch (HeadlessException | SQLException e) {
                JOptionPane.showMessageDialog(null, "Error " + e.toString(), "Error", JOptionPane.ERROR_MESSAGE);
                limpiarTablaUsuario(modeloUsuario);
            } finally {
                con.cierreConexion();
            }
        }
    }
   
   public final void id_autoincrementableUsuario(){
        try {
            String sql = "SELECT id_usuario FROM tblUsuarios ORDER BY id_usuario DESC";
            cn = con.establerConexion();
            st = cn.createStatement();
            rs = st.executeQuery(sql);
            if(rs.next()){
                int id = rs.getInt(1);
                int n = id+1;
                txtIdNuevo.setText(Integer.toString(n));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error " + e.toString(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            con.cierreConexion();
        }
    }
   
   public void limpiarTablaUsuario(DefaultTableModel model) {
        for (int i = 0; tblUsuario.getRowCount() > i; i++) {
            modeloUsuario.removeRow(i);
            i = i - 1;
        }
    }
    
   public final void inhabilitar_txtUsuario(){
        txtNuevoNombre.setEditable(false);
        txtNuevoApellido.setEditable(false);
        txtNuevoTelefono.setEditable(false);
        txtNuevoDireccion.setEditable(false);  
        txtNuevaContraseña.setEditable(false);  
    }
   
   public void habilitar_txtUsuario(){
        txtNuevoNombre.setEditable(true);
        txtNuevoApellido.setEditable(true);
        txtNuevoTelefono.setEditable(true);
        txtNuevoDireccion.setEditable(true);  
        txtNuevaContraseña.setEditable(true); 
    }
   
   public final void inhabilitar_btnUsuario(){
        btnNuevoAgregar.setEnabled(false);
        btnNuevoEliminar.setEnabled(false);
        btnNuevoEditar.setEnabled(false);
    }
    
   public void limpiar_txtUsuario() {
        txtIdNuevo.setText(null);
        txtNuevoNombre.setText(null);
        txtNuevoApellido.setText(null);
        txtNuevoTelefono.setText(null);
        txtNuevoDireccion.setText(null);
        txtNuevaContraseña.setText(null);
    }
   
   
   
   ///////////////////Pedido/////////////////
   
   public final void listarPedido() {
        String sql = " SELECT * FROM tblMenu";
        try {
            cn = con.establerConexion();
            st = cn.createStatement();
            rs = st.executeQuery(sql);
            Object[] emp = new Object[3];
            modeloPedidos = (DefaultTableModel) tblPedido.getModel();
            while (rs.next()) {
                emp[0] = rs.getString("id_nuevoPlato");
                emp[1] = rs.getString("nuevo_plato");
                emp[2] = rs.getString("precio");
                modeloPedidos.addRow(emp);
            }
            tblPedido.setModel(modeloPedidos);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error " + e.toString(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            con.cierreConexion();
        }
    }
   
    public void limpiarTablaPedido(DefaultTableModel model) {
        for (int i = 0; tblPedido.getRowCount() > i; i++) {
            modeloPedidos.removeRow(i);
            i = i - 1;
        }
    }
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        Pestañas = new javax.swing.JTabbedPane();
        pnlMenu1 = new LIB.FSGradientPanel();
        jPanel9 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        btnConfirmarNuevoPlato = new javax.swing.JButton();
        btnEliminarNuevoPlato = new javax.swing.JButton();
        btnNuevoNuevoPlato = new javax.swing.JButton();
        btnModificarNuevoPlato = new javax.swing.JButton();
        txtNuevoPlato = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        txtIdNuevoPlato = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        txtPrecioNuevoPlato = new javax.swing.JTextField();
        jPanel10 = new javax.swing.JPanel();
        jScrollPane7 = new javax.swing.JScrollPane();
        tblMenuDelDia = new javax.swing.JTable();
        lblMenu2 = new javax.swing.JLabel();
        pnlSala1 = new LIB.FSGradientPanel();
        pnlSalasB = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        panelRound3 = new pantallpersonalizada.PanelRound();
        panelRound4 = new pantallpersonalizada.PanelRound();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        lblSala2 = new javax.swing.JLabel();
        pnlPedidos1 = new LIB.FSGradientPanel();
        jPanel13 = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblFinalizarPedido = new javax.swing.JTable();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jPanel15 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        lblSub_total = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        lblIva = new javax.swing.JLabel();
        btnFinalizarEliminar = new javax.swing.JButton();
        jPanel14 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblPedido = new javax.swing.JTable();
        Cantidad = new javax.swing.JTextField();
        btnAñadir = new javax.swing.JButton();
        jLabel24 = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        txtComentario = new javax.swing.JTextArea();
        jLabel13 = new javax.swing.JLabel();
        lblPedidos2 = new javax.swing.JLabel();
        pnlUsuario1 = new LIB.FSGradientPanel();
        jPanel16 = new javax.swing.JPanel();
        jPanel18 = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        txtNuevoNombre = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        txtNuevoApellido = new javax.swing.JTextField();
        jLabel20 = new javax.swing.JLabel();
        txtNuevoTelefono = new javax.swing.JTextField();
        jLabel21 = new javax.swing.JLabel();
        txtNuevoDireccion = new javax.swing.JTextField();
        jLabel22 = new javax.swing.JLabel();
        txtNuevaContraseña = new javax.swing.JTextField();
        btnNuevoAgregar = new javax.swing.JButton();
        btnNuevoEditar = new javax.swing.JButton();
        btnNuevoEliminar = new javax.swing.JButton();
        btnNuevoU = new javax.swing.JButton();
        txtIdNuevo = new javax.swing.JTextField();
        jLabel23 = new javax.swing.JLabel();
        jPanel17 = new javax.swing.JPanel();
        jScrollPane6 = new javax.swing.JScrollPane();
        tblUsuario = new javax.swing.JTable();
        lblUsuarios2 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel20 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        lblConf2 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblReserva = new javax.swing.JTable();
        jPanel7 = new javax.swing.JPanel();
        btnConfirmarR = new javax.swing.JButton();
        txtMesa = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtNombreR = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtApellidoR = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtTelefonoR = new javax.swing.JTextField();
        btnModificarR = new javax.swing.JButton();
        jPanel8 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        btnRegresar = new javax.swing.JButton();
        txtIdR = new javax.swing.JTextField();
        lblReserva = new javax.swing.JLabel();
        pnlAcerca2 = new LIB.FSGradientPanel();
        lblInicioI = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        panelRound2 = new pantallpersonalizada.PanelRound();
        pnlMenu = new LIB.FSGradientPanel();
        lblMenu = new javax.swing.JLabel();
        pnlSalas = new LIB.FSGradientPanel();
        lblSalas = new javax.swing.JLabel();
        pnlPedidos = new LIB.FSGradientPanel();
        lblPedidos = new javax.swing.JLabel();
        pnlUsuarios = new LIB.FSGradientPanel();
        lblUsuarios = new javax.swing.JLabel();
        pnlAcerca = new LIB.FSGradientPanel();
        lblAcerca = new javax.swing.JLabel();
        pnlSalir = new LIB.FSGradientPanel();
        lblSalir = new javax.swing.JLabel();
        pnlInicio = new pantallpersonalizada.PanelRound();
        lblInicio = new javax.swing.JLabel();
        panelRound1 = new pantallpersonalizada.PanelRound();
        btnBuscar = new javax.swing.JButton();
        txtBuscar = new javax.swing.JTextField();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel7 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(51, 51, 51));
        setExtendedState(3);
        setUndecorated(true);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(51, 51, 51));

        Pestañas.setBackground(new java.awt.Color(0, 0, 0));
        Pestañas.setTabLayoutPolicy(javax.swing.JTabbedPane.SCROLL_TAB_LAYOUT);
        Pestañas.setTabPlacement(javax.swing.JTabbedPane.RIGHT);

        pnlMenu1.setFSEndColor(new java.awt.Color(255, 0, 0));
        pnlMenu1.setFSStartColor(new java.awt.Color(0, 0, 0));
        pnlMenu1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));

        jPanel11.setBackground(new java.awt.Color(0, 0, 0));

        jLabel10.setFont(new java.awt.Font("Microsoft Himalaya", 3, 36)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("MENU DEL DIA");

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGap(57, 57, 57)
                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel11Layout.createSequentialGroup()
                .addContainerGap(12, Short.MAX_VALUE)
                .addComponent(jLabel10)
                .addContainerGap())
        );

        jPanel12.setBackground(new java.awt.Color(0, 0, 0));

        btnConfirmarNuevoPlato.setText("CONFIRMAR");
        btnConfirmarNuevoPlato.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmarNuevoPlatoActionPerformed(evt);
            }
        });

        btnEliminarNuevoPlato.setText("ELIMINAR");
        btnEliminarNuevoPlato.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarNuevoPlatoActionPerformed(evt);
            }
        });

        btnNuevoNuevoPlato.setText("NUEVO");
        btnNuevoNuevoPlato.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoNuevoPlatoActionPerformed(evt);
            }
        });

        btnModificarNuevoPlato.setText("MODIFICAR");
        btnModificarNuevoPlato.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarNuevoPlatoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnConfirmarNuevoPlato, javax.swing.GroupLayout.DEFAULT_SIZE, 106, Short.MAX_VALUE)
                    .addComponent(btnModificarNuevoPlato, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(30, 30, 30)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnEliminarNuevoPlato, javax.swing.GroupLayout.DEFAULT_SIZE, 105, Short.MAX_VALUE)
                    .addComponent(btnNuevoNuevoPlato, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnConfirmarNuevoPlato, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnEliminarNuevoPlato, javax.swing.GroupLayout.DEFAULT_SIZE, 29, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnNuevoNuevoPlato)
                    .addComponent(btnModificarNuevoPlato))
                .addContainerGap(17, Short.MAX_VALUE))
        );

        jLabel11.setText("Nuevo plato :");

        jLabel12.setText("ID:");

        txtIdNuevoPlato.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdNuevoPlatoActionPerformed(evt);
            }
        });

        jLabel15.setText("Precio:");

        txtPrecioNuevoPlato.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPrecioNuevoPlatoActionPerformed(evt);
            }
        });
        txtPrecioNuevoPlato.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtPrecioNuevoPlatoKeyTyped(evt);
            }
        });

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addGap(57, 57, 57)
                        .addComponent(jLabel12))
                    .addComponent(jLabel15, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGap(18, 18, 18)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtNuevoPlato)
                    .addComponent(txtIdNuevoPlato)
                    .addComponent(txtPrecioNuevoPlato, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(41, Short.MAX_VALUE))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(txtIdNuevoPlato, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(txtNuevoPlato, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel15)
                    .addComponent(txtPrecioNuevoPlato, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 38, Short.MAX_VALUE)
                .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pnlMenu1.add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 50, 310, 340));

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));
        jPanel10.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255), 2), "Tabla Menu", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(255, 255, 255))); // NOI18N
        jPanel10.setOpaque(false);

        tblMenuDelDia.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "id", "Plato", "Precio"
            }
        ));
        tblMenuDelDia.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblMenuDelDiaMouseClicked(evt);
            }
        });
        jScrollPane7.setViewportView(tblMenuDelDia);
        if (tblMenuDelDia.getColumnModel().getColumnCount() > 0) {
            tblMenuDelDia.getColumnModel().getColumn(0).setResizable(false);
            tblMenuDelDia.getColumnModel().getColumn(1).setResizable(false);
            tblMenuDelDia.getColumnModel().getColumn(2).setResizable(false);
        }

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(29, Short.MAX_VALUE))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                .addGap(0, 9, Short.MAX_VALUE)
                .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pnlMenu1.add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 50, 520, 460));
        pnlMenu1.add(lblMenu2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1190, 550));

        Pestañas.addTab("", pnlMenu1);

        pnlSala1.setFSEndColor(new java.awt.Color(255, 0, 204));
        pnlSala1.setFSStartColor(new java.awt.Color(0, 0, 0));
        pnlSala1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlSalasB.setBackground(new java.awt.Color(255, 255, 255));

        jPanel4.setBackground(new java.awt.Color(0, 0, 0));

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Microsoft Himalaya", 3, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("RESERVACIONES");

        panelRound3.setBackground(new java.awt.Color(0, 204, 0));
        panelRound3.setRoundBottomLeft(100);
        panelRound3.setRoundBottomRight(100);
        panelRound3.setRoundTopLeft(100);
        panelRound3.setRoundTopRight(100);

        javax.swing.GroupLayout panelRound3Layout = new javax.swing.GroupLayout(panelRound3);
        panelRound3.setLayout(panelRound3Layout);
        panelRound3Layout.setHorizontalGroup(
            panelRound3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 37, Short.MAX_VALUE)
        );
        panelRound3Layout.setVerticalGroup(
            panelRound3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 32, Short.MAX_VALUE)
        );

        panelRound4.setBackground(new java.awt.Color(255, 0, 0));
        panelRound4.setRoundBottomLeft(100);
        panelRound4.setRoundBottomRight(100);
        panelRound4.setRoundTopLeft(100);
        panelRound4.setRoundTopRight(100);

        javax.swing.GroupLayout panelRound4Layout = new javax.swing.GroupLayout(panelRound4);
        panelRound4.setLayout(panelRound4Layout);
        panelRound4Layout.setHorizontalGroup(
            panelRound4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 38, Short.MAX_VALUE)
        );
        panelRound4Layout.setVerticalGroup(
            panelRound4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 32, Short.MAX_VALUE)
        );

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Microsoft Himalaya", 3, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("RESERVADO");

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setFont(new java.awt.Font("Microsoft Himalaya", 3, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("LIBRE");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(panelRound3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(150, 150, 150)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 304, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 220, Short.MAX_VALUE)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelRound4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(11, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel1)
                        .addComponent(jLabel2)
                        .addComponent(jLabel3))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addComponent(panelRound3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                        .addComponent(panelRound4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(9, 9, 9)))
                .addContainerGap())
        );

        javax.swing.GroupLayout pnlSalasBLayout = new javax.swing.GroupLayout(pnlSalasB);
        pnlSalasB.setLayout(pnlSalasBLayout);
        pnlSalasBLayout.setHorizontalGroup(
            pnlSalasBLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnlSalasBLayout.setVerticalGroup(
            pnlSalasBLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSalasBLayout.createSequentialGroup()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(394, Short.MAX_VALUE))
        );

        pnlSala1.add(pnlSalasB, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 50, 1080, 460));
        pnlSala1.add(lblSala2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1190, 560));

        Pestañas.addTab("", pnlSala1);

        pnlPedidos1.setFSEndColor(new java.awt.Color(255, 51, 51));
        pnlPedidos1.setFSStartColor(new java.awt.Color(0, 0, 0));
        pnlPedidos1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));

        tblFinalizarPedido.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Cantidad ", "Nombre", "Precio", "Total", "comentario"
            }
        ));
        jScrollPane4.setViewportView(tblFinalizarPedido);

        jButton2.setText("Pagar");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setText("Imprimir");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jPanel15.setBackground(new java.awt.Color(0, 0, 0));

        jLabel16.setFont(new java.awt.Font("Microsoft Himalaya", 3, 36)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("FINALIZAR PEDIDO");

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addGap(104, 104, 104)
                .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel16)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        jLabel25.setText("SUB_TOTAL");

        jLabel26.setText("IVA");

        jLabel27.setText("TOTAL");

        btnFinalizarEliminar.setText("X");
        btnFinalizarEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFinalizarEliminarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton2))
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel13Layout.createSequentialGroup()
                                .addComponent(jLabel25, javax.swing.GroupLayout.DEFAULT_SIZE, 72, Short.MAX_VALUE)
                                .addGap(35, 35, 35))
                            .addGroup(jPanel13Layout.createSequentialGroup()
                                .addComponent(lblSub_total, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(23, 23, 23)))
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel26, javax.swing.GroupLayout.DEFAULT_SIZE, 72, Short.MAX_VALUE)
                            .addComponent(lblIva, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(26, 26, 26)
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel27, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 422, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnFinalizarEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(13, Short.MAX_VALUE))
            .addComponent(jPanel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addComponent(jPanel15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFinalizarEliminar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel25)
                    .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel26)
                        .addComponent(jLabel27)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblIva, javax.swing.GroupLayout.DEFAULT_SIZE, 16, Short.MAX_VALUE)
                    .addComponent(lblTotal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblSub_total, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 82, Short.MAX_VALUE)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton2)
                    .addComponent(jButton3))
                .addGap(15, 15, 15))
        );

        pnlPedidos1.add(jPanel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 30, 520, 500));

        jPanel14.setBackground(new java.awt.Color(255, 255, 255));

        tblPedido.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Menu", "Precio"
            }
        ));
        jScrollPane3.setViewportView(tblPedido);

        Cantidad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CantidadActionPerformed(evt);
            }
        });

        btnAñadir.setText("Añadir");
        btnAñadir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAñadirActionPerformed(evt);
            }
        });

        jLabel24.setText("Cantidad");

        txtComentario.setColumns(20);
        txtComentario.setRows(5);
        jScrollPane5.setViewportView(txtComentario);

        jLabel13.setText("Comentario");

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 388, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel14Layout.createSequentialGroup()
                        .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Cantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnAñadir)))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel14Layout.createSequentialGroup()
                .addContainerGap(21, Short.MAX_VALUE)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(9, 9, 9)
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Cantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel24)
                    .addComponent(btnAñadir))
                .addGap(20, 20, 20))
        );

        pnlPedidos1.add(jPanel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 40, 420, 440));
        pnlPedidos1.add(lblPedidos2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1190, 560));

        Pestañas.addTab("", pnlPedidos1);

        pnlUsuario1.setFSEndColor(new java.awt.Color(0, 0, 204));
        pnlUsuario1.setFSStartColor(new java.awt.Color(0, 0, 0));
        pnlUsuario1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel16.setBackground(new java.awt.Color(255, 255, 255));

        jPanel18.setBackground(new java.awt.Color(0, 0, 0));

        jLabel17.setFont(new java.awt.Font("Microsoft Himalaya", 3, 36)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 255, 255));
        jLabel17.setText("NUEVO USUARIO");

        javax.swing.GroupLayout jPanel18Layout = new javax.swing.GroupLayout(jPanel18);
        jPanel18.setLayout(jPanel18Layout);
        jPanel18Layout.setHorizontalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel18Layout.createSequentialGroup()
                .addContainerGap(77, Short.MAX_VALUE)
                .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(71, 71, 71))
        );
        jPanel18Layout.setVerticalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel18Layout.createSequentialGroup()
                .addContainerGap(26, Short.MAX_VALUE)
                .addComponent(jLabel17)
                .addGap(18, 18, 18))
        );

        jLabel18.setText("Usuario");

        jLabel19.setText("Apellido");

        jLabel20.setText("Telefono");

        jLabel21.setText("Direccion");

        jLabel22.setText("Contraseña");

        btnNuevoAgregar.setText("Agregar");
        btnNuevoAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoAgregarActionPerformed(evt);
            }
        });

        btnNuevoEditar.setText("Editar");
        btnNuevoEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoEditarActionPerformed(evt);
            }
        });

        btnNuevoEliminar.setText("Eliminar");
        btnNuevoEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoEliminarActionPerformed(evt);
            }
        });

        btnNuevoU.setText("Nuevo");
        btnNuevoU.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoUActionPerformed(evt);
            }
        });

        txtIdNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdNuevoActionPerformed(evt);
            }
        });

        jLabel23.setText("ID");

        javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
        jPanel16.setLayout(jPanel16Layout);
        jPanel16Layout.setHorizontalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel16Layout.createSequentialGroup()
                            .addGap(26, 26, 26)
                            .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel19)
                                    .addComponent(txtNuevoNombre)
                                    .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtNuevoApellido)
                                    .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtNuevoTelefono)
                                    .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtNuevoDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel16Layout.createSequentialGroup()
                            .addGap(25, 25, 25)
                            .addComponent(txtNuevaContraseña, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel16Layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(jLabel23)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtIdNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnNuevoAgregar)
                    .addComponent(btnNuevoEditar)
                    .addComponent(btnNuevoEliminar)
                    .addComponent(btnNuevoU))
                .addGap(28, 28, 28))
        );
        jPanel16Layout.setVerticalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addComponent(jPanel18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel16Layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addComponent(btnNuevoAgregar)
                        .addGap(40, 40, 40)
                        .addComponent(btnNuevoEditar)
                        .addGap(40, 40, 40)
                        .addComponent(btnNuevoEliminar)
                        .addGap(40, 40, 40)
                        .addComponent(btnNuevoU)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel16Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 14, Short.MAX_VALUE)
                        .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel23)
                            .addComponent(txtIdNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(jLabel18)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNuevoNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel19)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNuevoApellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel20)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNuevoTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel21)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNuevoDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel22)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNuevaContraseña, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(33, 33, 33))))
        );

        pnlUsuario1.add(jPanel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 50, 370, 460));

        jPanel17.setBackground(new java.awt.Color(255, 255, 255));

        tblUsuario.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "id", "Usuario", "Apellido", "Telefono", "Direccion", "Clave"
            }
        ));
        tblUsuario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblUsuarioMouseClicked(evt);
            }
        });
        jScrollPane6.setViewportView(tblUsuario);

        javax.swing.GroupLayout jPanel17Layout = new javax.swing.GroupLayout(jPanel17);
        jPanel17.setLayout(jPanel17Layout);
        jPanel17Layout.setHorizontalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel17Layout.createSequentialGroup()
                .addContainerGap(21, Short.MAX_VALUE)
                .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 579, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );
        jPanel17Layout.setVerticalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel17Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 419, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(21, Short.MAX_VALUE))
        );

        pnlUsuario1.add(jPanel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 50, 620, 460));
        pnlUsuario1.add(lblUsuarios2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1190, 550));

        Pestañas.addTab("", pnlUsuario1);

        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel20.setBackground(new java.awt.Color(255, 255, 255));
        jPanel20.setBorder(javax.swing.BorderFactory.createTitledBorder("LE JARDIN SECRET"));

        jLabel14.setText("Direccion : CINQUIÈME AVENUE , RUE 7e (Paris frencia)");

        jLabel28.setText("Telefono : +33 6588754");

        jLabel29.setText("Sebastian Medrano");

        jLabel30.setText("Geralding Suarez");

        jLabel31.setText("Naimer Diaz");

        jLabel32.setText("Martin Gimenez");

        jLabel33.setText("Anuar Fontalvo");

        jLabel34.setText("Nombre de los trabajadores");

        jLabel35.setText("Para cualquier tipo de informacion o cancelacion de pedidos ");

        javax.swing.GroupLayout jPanel20Layout = new javax.swing.GroupLayout(jPanel20);
        jPanel20.setLayout(jPanel20Layout);
        jPanel20Layout.setHorizontalGroup(
            jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel20Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel35)
                    .addComponent(jLabel34)
                    .addComponent(jLabel33)
                    .addComponent(jLabel32)
                    .addComponent(jLabel31)
                    .addComponent(jLabel30)
                    .addComponent(jLabel29)
                    .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 335, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(81, Short.MAX_VALUE))
        );
        jPanel20Layout.setVerticalGroup(
            jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel20Layout.createSequentialGroup()
                .addGap(62, 62, 62)
                .addComponent(jLabel14)
                .addGap(18, 18, 18)
                .addComponent(jLabel28)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel35)
                .addGap(19, 19, 19)
                .addComponent(jLabel34)
                .addGap(18, 18, 18)
                .addComponent(jLabel29)
                .addGap(18, 18, 18)
                .addComponent(jLabel30)
                .addGap(18, 18, 18)
                .addComponent(jLabel31)
                .addGap(18, 18, 18)
                .addComponent(jLabel32)
                .addGap(18, 18, 18)
                .addComponent(jLabel33)
                .addContainerGap(82, Short.MAX_VALUE))
        );

        jPanel3.add(jPanel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 30, 460, 450));
        jPanel3.add(lblConf2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1190, 560));

        Pestañas.addTab("", jPanel3);

        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel6.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255), 2), "Tabla Reservas", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(255, 255, 255))); // NOI18N
        jPanel6.setOpaque(false);

        tblReserva.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Mesa", "Nombre", "Apellido", "Telefono"
            }
        ));
        tblReserva.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblReservaMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblReserva);

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 536, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(10, Short.MAX_VALUE))
        );

        jPanel5.add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 30, 560, 490));

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));

        btnConfirmarR.setText("Confirmar");
        btnConfirmarR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmarRActionPerformed(evt);
            }
        });

        txtMesa.setEnabled(false);
        txtMesa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMesaActionPerformed(evt);
            }
        });

        jLabel4.setText("ID MESA");

        jLabel5.setText("NOMBRE");

        jLabel6.setText("APELLIDO");

        jLabel8.setText("TELEFONO");

        txtTelefonoR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTelefonoRActionPerformed(evt);
            }
        });

        btnModificarR.setText("Modificar");
        btnModificarR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarRActionPerformed(evt);
            }
        });

        jPanel8.setBackground(new java.awt.Color(0, 0, 0));

        jLabel9.setFont(new java.awt.Font("Microsoft Himalaya", 3, 36)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Reserva");

        btnRegresar.setText("Regresar");
        btnRegresar.setEnabled(false);
        btnRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegresarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 120, Short.MAX_VALUE)
                .addComponent(btnRegresar)
                .addGap(33, 33, 33))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(btnRegresar))
                .addGap(14, 14, 14))
        );

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtMesa, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(txtApellidoR, javax.swing.GroupLayout.DEFAULT_SIZE, 235, Short.MAX_VALUE)
                                .addComponent(txtNombreR)))
                        .addContainerGap(172, Short.MAX_VALUE))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addComponent(btnConfirmarR)
                                .addGap(28, 28, 28)
                                .addComponent(btnModificarR, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTelefonoR, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtIdR, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addComponent(txtIdR, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtMesa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNombreR, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtApellidoR, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTelefonoR, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnConfirmarR)
                    .addComponent(btnModificarR))
                .addContainerGap(66, Short.MAX_VALUE))
        );

        jPanel5.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 30, 450, 490));
        jPanel5.add(lblReserva, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1180, 550));

        Pestañas.addTab("", jPanel5);

        pnlAcerca2.setFSEndColor(new java.awt.Color(255, 102, 0));
        pnlAcerca2.setFSStartColor(new java.awt.Color(0, 0, 0));
        pnlAcerca2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        pnlAcerca2.add(lblInicioI, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1190, 560));

        Pestañas.addTab("", pnlAcerca2);

        jPanel2.setOpaque(false);

        panelRound2.setBackground(new java.awt.Color(0, 0, 0));
        panelRound2.setRoundBottomLeft(15);
        panelRound2.setRoundBottomRight(15);
        panelRound2.setRoundTopLeft(15);
        panelRound2.setRoundTopRight(15);

        pnlMenu.setFSEndColor(new java.awt.Color(0, 0, 0));
        pnlMenu.setFSGradientFocus(300);
        pnlMenu.setFSStartColor(new java.awt.Color(0, 0, 0));
        pnlMenu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                pnlMenuMousePressed(evt);
            }
        });

        lblMenu.setBackground(new java.awt.Color(255, 255, 255));
        lblMenu.setForeground(new java.awt.Color(255, 255, 255));
        lblMenu.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblMenu.setText("Menu");
        lblMenu.setAlignmentX(0.5F);
        lblMenu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                lblMenuMousePressed(evt);
            }
        });

        javax.swing.GroupLayout pnlMenuLayout = new javax.swing.GroupLayout(pnlMenu);
        pnlMenu.setLayout(pnlMenuLayout);
        pnlMenuLayout.setHorizontalGroup(
            pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblMenu, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnlMenuLayout.setVerticalGroup(
            pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlMenuLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(lblMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pnlSalas.setFSEndColor(new java.awt.Color(0, 0, 0));
        pnlSalas.setFSGradientFocus(300);
        pnlSalas.setFSStartColor(new java.awt.Color(0, 0, 0));
        pnlSalas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                pnlSalasMousePressed(evt);
            }
        });

        lblSalas.setForeground(new java.awt.Color(255, 255, 255));
        lblSalas.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSalas.setText("Salas");
        lblSalas.setAlignmentX(0.5F);
        lblSalas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                lblSalasMousePressed(evt);
            }
        });

        javax.swing.GroupLayout pnlSalasLayout = new javax.swing.GroupLayout(pnlSalas);
        pnlSalas.setLayout(pnlSalasLayout);
        pnlSalasLayout.setHorizontalGroup(
            pnlSalasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblSalas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnlSalasLayout.setVerticalGroup(
            pnlSalasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblSalas, javax.swing.GroupLayout.DEFAULT_SIZE, 43, Short.MAX_VALUE)
        );

        pnlPedidos.setFSEndColor(new java.awt.Color(0, 0, 0));
        pnlPedidos.setFSGradientFocus(300);
        pnlPedidos.setFSStartColor(new java.awt.Color(0, 0, 0));
        pnlPedidos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                pnlPedidosMousePressed(evt);
            }
        });

        lblPedidos.setForeground(new java.awt.Color(255, 255, 255));
        lblPedidos.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPedidos.setText("Pedidos");
        lblPedidos.setAlignmentX(0.5F);
        lblPedidos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                lblPedidosMousePressed(evt);
            }
        });

        javax.swing.GroupLayout pnlPedidosLayout = new javax.swing.GroupLayout(pnlPedidos);
        pnlPedidos.setLayout(pnlPedidosLayout);
        pnlPedidosLayout.setHorizontalGroup(
            pnlPedidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblPedidos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnlPedidosLayout.setVerticalGroup(
            pnlPedidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblPedidos, javax.swing.GroupLayout.DEFAULT_SIZE, 43, Short.MAX_VALUE)
        );

        pnlUsuarios.setFSEndColor(new java.awt.Color(0, 0, 0));
        pnlUsuarios.setFSGradientFocus(300);
        pnlUsuarios.setFSStartColor(new java.awt.Color(0, 0, 0));
        pnlUsuarios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                pnlUsuariosMousePressed(evt);
            }
        });

        lblUsuarios.setForeground(new java.awt.Color(255, 255, 255));
        lblUsuarios.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblUsuarios.setText("Usuarios");
        lblUsuarios.setAlignmentX(0.5F);
        lblUsuarios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                lblUsuariosMousePressed(evt);
            }
        });

        javax.swing.GroupLayout pnlUsuariosLayout = new javax.swing.GroupLayout(pnlUsuarios);
        pnlUsuarios.setLayout(pnlUsuariosLayout);
        pnlUsuariosLayout.setHorizontalGroup(
            pnlUsuariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblUsuarios, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnlUsuariosLayout.setVerticalGroup(
            pnlUsuariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblUsuarios, javax.swing.GroupLayout.DEFAULT_SIZE, 43, Short.MAX_VALUE)
        );

        pnlAcerca.setFSEndColor(new java.awt.Color(0, 0, 0));
        pnlAcerca.setFSGradientFocus(300);
        pnlAcerca.setFSStartColor(new java.awt.Color(0, 0, 0));
        pnlAcerca.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                pnlAcercaMousePressed(evt);
            }
        });

        lblAcerca.setForeground(new java.awt.Color(255, 255, 255));
        lblAcerca.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAcerca.setText("Acerca de nosotros");
        lblAcerca.setAlignmentX(0.5F);
        lblAcerca.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                lblAcercaMousePressed(evt);
            }
        });

        javax.swing.GroupLayout pnlAcercaLayout = new javax.swing.GroupLayout(pnlAcerca);
        pnlAcerca.setLayout(pnlAcercaLayout);
        pnlAcercaLayout.setHorizontalGroup(
            pnlAcercaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblAcerca, javax.swing.GroupLayout.DEFAULT_SIZE, 152, Short.MAX_VALUE)
        );
        pnlAcercaLayout.setVerticalGroup(
            pnlAcercaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblAcerca, javax.swing.GroupLayout.DEFAULT_SIZE, 43, Short.MAX_VALUE)
        );

        pnlSalir.setBackground(new java.awt.Color(255, 255, 255));
        pnlSalir.setFSEndColor(new java.awt.Color(0, 0, 0));
        pnlSalir.setFSStartColor(new java.awt.Color(0, 0, 0));
        pnlSalir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                pnlSalirMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pnlSalirMouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                pnlSalirMousePressed(evt);
            }
        });

        lblSalir.setForeground(new java.awt.Color(255, 255, 255));
        lblSalir.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSalir.setText("Salir");
        lblSalir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblSalirMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblSalirMouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                lblSalirMousePressed(evt);
            }
        });

        javax.swing.GroupLayout pnlSalirLayout = new javax.swing.GroupLayout(pnlSalir);
        pnlSalir.setLayout(pnlSalirLayout);
        pnlSalirLayout.setHorizontalGroup(
            pnlSalirLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblSalir, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnlSalirLayout.setVerticalGroup(
            pnlSalirLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblSalir, javax.swing.GroupLayout.DEFAULT_SIZE, 36, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout panelRound2Layout = new javax.swing.GroupLayout(panelRound2);
        panelRound2.setLayout(panelRound2Layout);
        panelRound2Layout.setHorizontalGroup(
            panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRound2Layout.createSequentialGroup()
                .addGroup(panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRound2Layout.createSequentialGroup()
                        .addGap(5, 5, 5)
                        .addGroup(panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(pnlMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(pnlSalas, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(pnlPedidos, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(pnlUsuarios, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(pnlAcerca, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(panelRound2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(pnlSalir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        panelRound2Layout.setVerticalGroup(
            panelRound2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRound2Layout.createSequentialGroup()
                .addGap(63, 63, 63)
                .addComponent(pnlMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(pnlSalas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(pnlPedidos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(pnlUsuarios, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(pnlAcerca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 115, Short.MAX_VALUE)
                .addComponent(pnlSalir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        pnlInicio.setBackground(new java.awt.Color(0, 0, 0));
        pnlInicio.setRoundBottomLeft(15);
        pnlInicio.setRoundBottomRight(15);
        pnlInicio.setRoundTopLeft(15);
        pnlInicio.setRoundTopRight(15);
        pnlInicio.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                pnlInicioMousePressed(evt);
            }
        });

        lblInicio.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblInicio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/cocinero.png"))); // NOI18N
        lblInicio.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                lblInicioMousePressed(evt);
            }
        });

        javax.swing.GroupLayout pnlInicioLayout = new javax.swing.GroupLayout(pnlInicio);
        pnlInicio.setLayout(pnlInicioLayout);
        pnlInicioLayout.setHorizontalGroup(
            pnlInicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlInicioLayout.createSequentialGroup()
                .addComponent(lblInicio, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnlInicioLayout.setVerticalGroup(
            pnlInicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlInicioLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblInicio, javax.swing.GroupLayout.DEFAULT_SIZE, 97, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlInicio, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelRound2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlInicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panelRound2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        panelRound1.setBackground(new java.awt.Color(0, 0, 0));
        panelRound1.setRoundBottomLeft(15);
        panelRound1.setRoundBottomRight(15);
        panelRound1.setRoundTopLeft(15);
        panelRound1.setRoundTopRight(15);

        btnBuscar.setBackground(new java.awt.Color(0, 0, 0));
        btnBuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/busqueda-de-lupa.png"))); // NOI18N
        btnBuscar.setBorder(null);
        btnBuscar.setBorderPainted(false);
        btnBuscar.setContentAreaFilled(false);

        txtBuscar.setBackground(new java.awt.Color(0, 0, 0));
        txtBuscar.setForeground(new java.awt.Color(255, 255, 255));
        txtBuscar.setBorder(null);
        txtBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBuscarActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Times New Roman", 3, 36)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText(" LE JARDIN SECRET");

        javax.swing.GroupLayout panelRound1Layout = new javax.swing.GroupLayout(panelRound1);
        panelRound1.setLayout(panelRound1Layout);
        panelRound1Layout.setHorizontalGroup(
            panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRound1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 423, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 228, Short.MAX_VALUE)
                .addGroup(panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jSeparator3)
                    .addComponent(txtBuscar, javax.swing.GroupLayout.DEFAULT_SIZE, 422, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );
        panelRound1Layout.setVerticalGroup(
            panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRound1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelRound1Layout.createSequentialGroup()
                        .addGroup(panelRound1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7))
                        .addGap(1, 1, 1)
                        .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(22, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(panelRound1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 27, Short.MAX_VALUE))
                    .addComponent(Pestañas, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(panelRound1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(Pestañas, javax.swing.GroupLayout.PREFERRED_SIZE, 543, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 19, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void lblMenuMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblMenuMousePressed
        ColorOp.AnimattMenu();
        Pestañas.setSelectedIndex(0);
    }//GEN-LAST:event_lblMenuMousePressed

    private void pnlMenuMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlMenuMousePressed
        ColorOp.AnimattMenu();
        Pestañas.setSelectedIndex(0);
    }//GEN-LAST:event_pnlMenuMousePressed

    private void lblSalasMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblSalasMousePressed
        ColorOp.AnimattSalas();
        Pestañas.setSelectedIndex(1);
    }//GEN-LAST:event_lblSalasMousePressed

    private void pnlSalasMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlSalasMousePressed
        ColorOp.AnimattSalas();
        Pestañas.setSelectedIndex(1);
    }//GEN-LAST:event_pnlSalasMousePressed

    private void lblPedidosMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblPedidosMousePressed
        ColorOp.AnimattPedidos();
        Pestañas.setSelectedIndex(2);
    }//GEN-LAST:event_lblPedidosMousePressed

    private void pnlPedidosMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlPedidosMousePressed
        ColorOp.AnimattPedidos();
        Pestañas.setSelectedIndex(2);
    }//GEN-LAST:event_pnlPedidosMousePressed

    private void lblUsuariosMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblUsuariosMousePressed
        ColorOp.AnimattUsuarios();
        Pestañas.setSelectedIndex(3);
    }//GEN-LAST:event_lblUsuariosMousePressed

    private void pnlUsuariosMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlUsuariosMousePressed
        ColorOp.AnimattUsuarios();
        Pestañas.setSelectedIndex(3); 
    }//GEN-LAST:event_pnlUsuariosMousePressed

    private void lblAcercaMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblAcercaMousePressed
        ColorOp.AnimattAcerca();
        Pestañas.setSelectedIndex(4); 
    }//GEN-LAST:event_lblAcercaMousePressed

    private void pnlAcercaMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlAcercaMousePressed
        ColorOp.AnimattAcerca();
        Pestañas.setSelectedIndex(4); 
    }//GEN-LAST:event_pnlAcercaMousePressed

    private void lblSalirMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblSalirMouseEntered
        ColorOp.Animattsalir();
    }//GEN-LAST:event_lblSalirMouseEntered

    private void lblSalirMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblSalirMouseExited
        ColorOp.Animattsalir2();
    }//GEN-LAST:event_lblSalirMouseExited

    
    private void lblInicioMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblInicioMousePressed
        Pestañas.setSelectedIndex(6); 
        ColorOp.AnimattInicio();
    }//GEN-LAST:event_lblInicioMousePressed

    private void pnlInicioMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlInicioMousePressed
        Pestañas.setSelectedIndex(6); 
         ColorOp.AnimattInicio();
    }//GEN-LAST:event_pnlInicioMousePressed

    private void pnlSalirMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlSalirMouseExited
         ColorOp.Animattsalir2();
    }//GEN-LAST:event_pnlSalirMouseExited

    private void pnlSalirMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlSalirMouseEntered
        ColorOp.Animattsalir();
    }//GEN-LAST:event_pnlSalirMouseEntered

    private void pnlSalirMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlSalirMousePressed
        System.exit(0);
    }//GEN-LAST:event_pnlSalirMousePressed

    private void lblSalirMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblSalirMousePressed
        System.exit(0);
    }//GEN-LAST:event_lblSalirMousePressed

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
        Pestañas.setSelectedIndex(1);

    }//GEN-LAST:event_btnRegresarActionPerformed

    private void txtTelefonoRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTelefonoRActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTelefonoRActionPerformed

    private void txtMesaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMesaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMesaActionPerformed

    private void btnConfirmarRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarRActionPerformed
        boolean algunamesa = false;
    
        registrarReserva();
        listarReserva();
        limpiar_txtReserva();
        id_autoincrementableReserva();
        
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {

                if(JTBotones[i][j].isSelected()){
                    
                    

                    if (JTBotones[i][j].getText().length() == 6) {
                        String numeroLetra = JTBotones[i][j].getText().charAt(5)+ "";
                        int numero = Integer.parseInt(numeroLetra);
                        ReservarMesa(numero);
                        algunamesa = true;

                    }else if(JTBotones[i][j].getText().length() == 7){
                        String numeroLetra = JTBotones[i][j].getText().charAt(5)+ "" + JTBotones[i][j].getText().charAt(6);
                        int numero = Integer.parseInt(numeroLetra);
                        ReservarMesa(numero);
                        algunamesa = true;

                    }
                }
            }
        }

        if (algunamesa){
            JOptionPane.showMessageDialog(null, "¡Reserva realizada con exito!","Exito", JOptionPane.INFORMATION_MESSAGE);

        }else{
            JOptionPane.showMessageDialog(null, "¡Fallo al reservar la mesa!","Advertencia", JOptionPane.WARNING_MESSAGE);
        }

       
        btnRegresar.setEnabled(true);
        
       
    }//GEN-LAST:event_btnConfirmarRActionPerformed

    private void btnEliminarNuevoPlatoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarNuevoPlatoActionPerformed
        eliminarMenu();
        listarMenu();
        limpiarTablaPedido(modeloPedidos);
        listarPedido();   
        limpiar_txtMenu();
        inhabilitar_txtMenu();
        inhabilitar_btn();
        id_autoincrementableMenu();
    }//GEN-LAST:event_btnEliminarNuevoPlatoActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void txtIdNuevoPlatoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdNuevoPlatoActionPerformed
       
    }//GEN-LAST:event_txtIdNuevoPlatoActionPerformed

    private void btnConfirmarNuevoPlatoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarNuevoPlatoActionPerformed
        registrarMenu();
        listarMenu();  
        limpiarTablaPedido(modeloPedidos);
        listarPedido();    
        limpiar_txtMenu();
        id_autoincrementableMenu();
    }//GEN-LAST:event_btnConfirmarNuevoPlatoActionPerformed

    private void txtPrecioNuevoPlatoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPrecioNuevoPlatoKeyTyped
       int key = evt.getKeyChar();
       
       boolean numero = key >= 48 && key <= 57;
       
       if(!numero){
           evt.consume();
       }
       
       if(txtPrecioNuevoPlato.getText().trim().length() == 6){
           evt.consume();
       }
    }//GEN-LAST:event_txtPrecioNuevoPlatoKeyTyped

    private void txtPrecioNuevoPlatoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPrecioNuevoPlatoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPrecioNuevoPlatoActionPerformed

    private void btnModificarNuevoPlatoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarNuevoPlatoActionPerformed
      modificarMenu(); 
      listarMenu();
      limpiarTablaPedido(modeloPedidos);
      listarPedido();    
      limpiar_txtMenu();
      inhabilitar_txtMenu();
      inhabilitar_btn();
      id_autoincrementableMenu();
    }//GEN-LAST:event_btnModificarNuevoPlatoActionPerformed

    private void btnNuevoNuevoPlatoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoNuevoPlatoActionPerformed
      habilitar_txtMenu();
      btnConfirmarNuevoPlato.setEnabled(true);
      btnModificarNuevoPlato.setEnabled(false);
      btnEliminarNuevoPlato.setEnabled(false);
    }//GEN-LAST:event_btnNuevoNuevoPlatoActionPerformed

    private void tblMenuDelDiaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblMenuDelDiaMouseClicked
         int fila = tblMenuDelDia.getSelectedRow();
        if(fila == -1){
            JOptionPane.showMessageDialog(null, "Debe seleccionar el registro", "Advertencia",JOptionPane.WARNING_MESSAGE);
        }
        else{
            String id = tblMenuDelDia.getValueAt(fila, 0).toString();
            String NuevoPlato = tblMenuDelDia.getValueAt(fila, 1).toString();
            String Precio = tblMenuDelDia.getValueAt(fila, 2).toString();
            
            txtIdNuevoPlato.setText(id);
            txtNuevoPlato.setText(NuevoPlato);
            txtPrecioNuevoPlato.setText(Precio);  
            habilitar_txtMenu();
            btnModificarNuevoPlato.setEnabled(true);
            btnEliminarNuevoPlato.setEnabled(true);
        }
    }//GEN-LAST:event_tblMenuDelDiaMouseClicked

    private void btnModificarRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarRActionPerformed
       modificarReserva();
       listarReserva();
       limpiar_txtReserva();
       id_autoincrementableReserva();
    }//GEN-LAST:event_btnModificarRActionPerformed

    private void tblReservaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblReservaMouseClicked
    int fila = tblReserva.getSelectedRow();
        if(fila == -1){
            JOptionPane.showMessageDialog(null, "Debe seleccionar el registro", "Advertencia",JOptionPane.WARNING_MESSAGE);
        }
        else{
            String id = tblReserva.getValueAt(fila, 0).toString();
            String Mesa = tblReserva.getValueAt(fila, 1).toString();
            String Nombre = tblReserva.getValueAt(fila, 2).toString();
            String Apellido = tblReserva.getValueAt(fila, 3).toString();
            String Telefono = tblReserva.getValueAt(fila, 4).toString();
            
            
            txtIdR.setText(id);
            txtMesa.setText(Mesa);
            txtNombreR.setText(Nombre); 
            txtApellidoR.setText(Apellido);
            txtTelefonoR.setText(Telefono);
            btnModificarNuevoPlato.setEnabled(true);
          
        }        
    }//GEN-LAST:event_tblReservaMouseClicked

    private void txtIdNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdNuevoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdNuevoActionPerformed

    private void btnNuevoEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoEliminarActionPerformed
        eliminarUsuario();
        listarUsuario();
        limpiar_txtUsuario();
        inhabilitar_txtUsuario();
        inhabilitar_btnUsuario();
        id_autoincrementableUsuario();
    }//GEN-LAST:event_btnNuevoEliminarActionPerformed

    private void btnNuevoAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoAgregarActionPerformed
        registrarUsuario();
        listarUsuario();     
        limpiar_txtUsuario();
        id_autoincrementableUsuario();
    }//GEN-LAST:event_btnNuevoAgregarActionPerformed

    private void btnNuevoEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoEditarActionPerformed
       modificarUsuario(); 
       listarUsuario();
       limpiar_txtUsuario();
       inhabilitar_txtUsuario();
       inhabilitar_btnUsuario();
       id_autoincrementableUsuario();
    }//GEN-LAST:event_btnNuevoEditarActionPerformed

    private void btnNuevoUActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoUActionPerformed
       habilitar_txtUsuario();
       btnNuevoAgregar.setEnabled(true);
       btnNuevoEditar.setEnabled(false);
       btnNuevoEliminar.setEnabled(false);
    }//GEN-LAST:event_btnNuevoUActionPerformed

    private void tblUsuarioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblUsuarioMouseClicked
       int fila = tblUsuario.getSelectedRow();
        if(fila == -1){
            JOptionPane.showMessageDialog(null, "Debe seleccionar el registro", "Advertencia",JOptionPane.WARNING_MESSAGE);
        }
        else{
            String id = tblUsuario.getValueAt(fila, 0).toString();
            String Nombre = tblUsuario.getValueAt(fila, 1).toString();
            String Apellido = tblUsuario.getValueAt(fila, 2).toString();
            String Telefono = tblUsuario.getValueAt(fila, 3).toString();
            String Direccion = tblUsuario.getValueAt(fila, 4).toString();
            String Clave = tblUsuario.getValueAt(fila, 5).toString();
            
            txtIdNuevo.setText(id);
            txtNuevoNombre.setText(Nombre);
            txtNuevoApellido.setText(Apellido);  
            txtNuevoTelefono.setText(Telefono);
            txtNuevoDireccion.setText(Direccion);
            txtNuevaContraseña.setText(Clave);
            habilitar_txtUsuario();
            btnNuevoEditar.setEnabled(true);
            btnNuevoEliminar.setEnabled(true);
        }
    }//GEN-LAST:event_tblUsuarioMouseClicked

    private void txtBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBuscarActionPerformed
      busqueda_porMenu();
      busqueda_porReserva();
      busqueda_porUsuario();
    }//GEN-LAST:event_txtBuscarActionPerformed

    private void btnAñadirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAñadirActionPerformed
       
        int fsel = tblPedido.getSelectedRow();
      
        
        try {
            String id ,menu ,precio ,cant ,importe ;
            double calcula = 0.0, x = 0.0, igvs =0.0;
            int canti = 0;
            String coment = txtComentario.getText();
            
            if (fsel ==-1 || coment.equals("")) {
                JOptionPane.showMessageDialog(null,"Debe seleccionar un registro","Advertencia",JOptionPane.WARNING_MESSAGE);
            }else{
                modeloPedidos = (DefaultTableModel) tblPedido.getModel();
                id = tblPedido.getValueAt(fsel, 0).toString();
                menu = tblPedido.getValueAt(fsel, 1).toString();
                precio= tblPedido.getValueAt(fsel, 2).toString();
                cant = Cantidad.getText();
                coment = txtComentario.getText();
                
                x = (Double.parseDouble(precio)* Integer.parseInt(cant));
                importe = String.valueOf(x);
                
                modeloFinalizarPedido = (DefaultTableModel) tblFinalizarPedido.getModel();
                String filaelemento [] = {cant,menu,precio,importe,coment};
                modeloFinalizarPedido.addRow(filaelemento);
                
                calcula = (Double.parseDouble(importe));
                
                total = total + calcula;
                igvs = total * 0.19;
                igv = igvs;
                sub_total = total - igvs;
                
                lblSub_total.setText(""+sub_total);
                lblIva.setText(""+igv);
                lblTotal.setText(""+total);


            }
            
            
        } catch (HeadlessException | NumberFormatException e) {
            JOptionPane.showMessageDialog(null,"Debe seleccionar un registro","Error",JOptionPane.ERROR_MESSAGE);

        }
        txtComentario.setText("");
        Cantidad.setText("1");   
    }//GEN-LAST:event_btnAñadirActionPerformed

    private void CantidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CantidadActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CantidadActionPerformed

    private void btnFinalizarEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalizarEliminarActionPerformed
       
        double x=0.0,precioactual=0.0, igvactual=0.0, subtotalactual=0.0,importe =0.0;
        
        int fsel;
        int resp;
        int fil;
        
        try {
            fsel = tblFinalizarPedido.getSelectedRow();
            if (fsel==-1) {
                  JOptionPane.showMessageDialog(null, "debe seleccionar el menu eliminar","Advertencia",JOptionPane.WARNING_MESSAGE);
            }else{
                importe = Double.parseDouble(tblFinalizarPedido.getValueAt(fsel,3).toString());
                precioactual = Double.parseDouble(lblTotal.getText())- importe;
                total = precioactual;
                lblTotal.setText(""+total);
                igvactual = total * 0.18;
                lblIva.setText(""+igvactual);
                subtotalactual = precioactual - igvactual;
                lblSub_total.setText(""+subtotalactual);
                modeloFinalizarPedido = (DefaultTableModel)tblFinalizarPedido.getModel();
                modeloFinalizarPedido.removeRow(fsel);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"No se realizo la eliminacion del menu,Verifique","Error",JOptionPane.ERROR_MESSAGE);
        }
        
        
        
    }//GEN-LAST:event_btnFinalizarEliminarActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new frmMenu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField Cantidad;
    public javax.swing.JTabbedPane Pestañas;
    private javax.swing.JButton btnAñadir;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnConfirmarNuevoPlato;
    private javax.swing.JButton btnConfirmarR;
    private javax.swing.JButton btnEliminarNuevoPlato;
    private javax.swing.JButton btnFinalizarEliminar;
    private javax.swing.JButton btnModificarNuevoPlato;
    private javax.swing.JButton btnModificarR;
    private javax.swing.JButton btnNuevoAgregar;
    private javax.swing.JButton btnNuevoEditar;
    private javax.swing.JButton btnNuevoEliminar;
    private javax.swing.JButton btnNuevoNuevoPlato;
    private javax.swing.JButton btnNuevoU;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JSeparator jSeparator3;
    public static javax.swing.JLabel lblAcerca;
    private javax.swing.JLabel lblConf2;
    private javax.swing.JLabel lblInicio;
    private javax.swing.JLabel lblInicioI;
    private javax.swing.JLabel lblIva;
    public static javax.swing.JLabel lblMenu;
    private javax.swing.JLabel lblMenu2;
    public static javax.swing.JLabel lblPedidos;
    private javax.swing.JLabel lblPedidos2;
    private javax.swing.JLabel lblReserva;
    private javax.swing.JLabel lblSala2;
    public static javax.swing.JLabel lblSalas;
    public static javax.swing.JLabel lblSalir;
    private javax.swing.JLabel lblSub_total;
    private javax.swing.JLabel lblTotal;
    public static javax.swing.JLabel lblUsuarios;
    private javax.swing.JLabel lblUsuarios2;
    private pantallpersonalizada.PanelRound panelRound1;
    private pantallpersonalizada.PanelRound panelRound2;
    private pantallpersonalizada.PanelRound panelRound3;
    private pantallpersonalizada.PanelRound panelRound4;
    public static LIB.FSGradientPanel pnlAcerca;
    public LIB.FSGradientPanel pnlAcerca2;
    private pantallpersonalizada.PanelRound pnlInicio;
    public static LIB.FSGradientPanel pnlMenu;
    public LIB.FSGradientPanel pnlMenu1;
    public static LIB.FSGradientPanel pnlPedidos;
    public LIB.FSGradientPanel pnlPedidos1;
    public LIB.FSGradientPanel pnlSala1;
    public static LIB.FSGradientPanel pnlSalas;
    public static javax.swing.JPanel pnlSalasB;
    public static LIB.FSGradientPanel pnlSalir;
    public LIB.FSGradientPanel pnlUsuario1;
    public static LIB.FSGradientPanel pnlUsuarios;
    private javax.swing.JTable tblFinalizarPedido;
    private javax.swing.JTable tblMenuDelDia;
    private javax.swing.JTable tblPedido;
    private javax.swing.JTable tblReserva;
    private javax.swing.JTable tblUsuario;
    private javax.swing.JTextField txtApellidoR;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.JTextArea txtComentario;
    private javax.swing.JTextField txtIdNuevo;
    private javax.swing.JTextField txtIdNuevoPlato;
    private javax.swing.JTextField txtIdR;
    private javax.swing.JTextField txtMesa;
    private javax.swing.JTextField txtNombreR;
    private javax.swing.JTextField txtNuevaContraseña;
    private javax.swing.JTextField txtNuevoApellido;
    private javax.swing.JTextField txtNuevoDireccion;
    private javax.swing.JTextField txtNuevoNombre;
    private javax.swing.JTextField txtNuevoPlato;
    private javax.swing.JTextField txtNuevoTelefono;
    private javax.swing.JTextField txtPrecioNuevoPlato;
    private javax.swing.JTextField txtTelefonoR;
    // End of variables declaration//GEN-END:variables
    
}
