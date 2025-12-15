
package pantallpersonalizada;

import Formularios.frmMenu;
import LIB.FSGradientPanel;
import java.awt.Color;
import javax.swing.JLabel;


public class Animated {
    
    private void mostrarColor (FSGradientPanel paneX, FSGradientPanel paneZ, JLabel lblx){
        paneX.setFSStartColor(new Color(255,223,186));
        paneZ.setFSEndColor(new Color(218,165,32));
        lblx.setForeground(Color.black);  
    }
    
    
     private void EstableceColor (FSGradientPanel paneX, FSGradientPanel paneZ, JLabel lblx){
        paneX.setFSStartColor(new Color(0,0,0));
        paneZ.setFSEndColor(new Color(0,0,0));
        lblx.setForeground(Color.white); 
    }
     
       private void mostrarsalir (FSGradientPanel paneX, FSGradientPanel paneZ, JLabel lblx){
        paneX.setFSStartColor(new Color(252,252,252));
        paneZ.setFSEndColor(new Color(0,0,0));
        lblx.setForeground(Color.black);  
    }
       
        private void EstableceSalir (FSGradientPanel paneX, FSGradientPanel paneZ, JLabel lblx){
        paneX.setFSStartColor(new Color(0,0,0));
        paneZ.setFSEndColor(new Color(0,0,0));
        lblx.setForeground(Color.white); 
    }
     
     public void AnimattMenu(){
         mostrarColor(frmMenu.pnlMenu, frmMenu.pnlMenu, frmMenu.lblMenu);
         EstableceColor(frmMenu.pnlAcerca, frmMenu.pnlAcerca, frmMenu.lblAcerca);
         EstableceColor(frmMenu.pnlPedidos, frmMenu.pnlPedidos, frmMenu.lblPedidos);
         EstableceColor(frmMenu.pnlSalas, frmMenu.pnlSalas, frmMenu.lblSalas);
         EstableceColor(frmMenu.pnlUsuarios, frmMenu.pnlUsuarios, frmMenu.lblUsuarios);
     }
     
     public void AnimattAcerca(){
         mostrarColor(frmMenu.pnlAcerca, frmMenu.pnlAcerca, frmMenu.lblAcerca);
         EstableceColor(frmMenu.pnlMenu, frmMenu.pnlMenu, frmMenu.lblMenu);
         EstableceColor(frmMenu.pnlPedidos, frmMenu.pnlPedidos, frmMenu.lblPedidos);
         EstableceColor(frmMenu.pnlSalas, frmMenu.pnlSalas, frmMenu.lblSalas);
         EstableceColor(frmMenu.pnlUsuarios, frmMenu.pnlUsuarios, frmMenu.lblUsuarios);
     }
     public void AnimattPedidos(){
         mostrarColor(frmMenu.pnlPedidos, frmMenu.pnlPedidos, frmMenu.lblPedidos);
         EstableceColor(frmMenu.pnlAcerca, frmMenu.pnlAcerca, frmMenu.lblAcerca);
         EstableceColor(frmMenu.pnlMenu, frmMenu.pnlMenu, frmMenu.lblMenu);
         EstableceColor(frmMenu.pnlSalas, frmMenu.pnlSalas, frmMenu.lblSalas);
         EstableceColor(frmMenu.pnlUsuarios, frmMenu.pnlUsuarios, frmMenu.lblUsuarios);
     }
     public void AnimattSalas(){
         mostrarColor(frmMenu.pnlSalas, frmMenu.pnlSalas, frmMenu.lblSalas);
         EstableceColor(frmMenu.pnlAcerca, frmMenu.pnlAcerca, frmMenu.lblAcerca);
         EstableceColor(frmMenu.pnlPedidos, frmMenu.pnlPedidos, frmMenu.lblPedidos);
         EstableceColor(frmMenu.pnlMenu, frmMenu.pnlMenu, frmMenu.lblMenu);
         EstableceColor(frmMenu.pnlUsuarios, frmMenu.pnlUsuarios, frmMenu.lblUsuarios);
     }
     public void AnimattUsuarios(){
         mostrarColor(frmMenu.pnlUsuarios, frmMenu.pnlUsuarios, frmMenu.lblUsuarios);
         EstableceColor(frmMenu.pnlAcerca, frmMenu.pnlAcerca, frmMenu.lblAcerca);
         EstableceColor(frmMenu.pnlPedidos, frmMenu.pnlPedidos, frmMenu.lblPedidos);
         EstableceColor(frmMenu.pnlSalas, frmMenu.pnlSalas, frmMenu.lblSalas);
         EstableceColor(frmMenu.pnlMenu, frmMenu.pnlMenu, frmMenu.lblMenu);
     }
     
      public void AnimattInicio(){
         EstableceColor(frmMenu.pnlUsuarios, frmMenu.pnlUsuarios, frmMenu.lblUsuarios);
         EstableceColor(frmMenu.pnlAcerca, frmMenu.pnlAcerca, frmMenu.lblAcerca);
         EstableceColor(frmMenu.pnlPedidos, frmMenu.pnlPedidos, frmMenu.lblPedidos);
         EstableceColor(frmMenu.pnlSalas, frmMenu.pnlSalas, frmMenu.lblSalas);
         EstableceColor(frmMenu.pnlMenu, frmMenu.pnlMenu, frmMenu.lblMenu);
         
      }
      public void Animattsalir(){ 
          mostrarsalir(frmMenu.pnlSalir,frmMenu.pnlSalir,frmMenu.lblSalir);      
    }
      public void Animattsalir2(){
          EstableceSalir(frmMenu.pnlSalir,frmMenu.pnlSalir,frmMenu.lblSalir);
      }
}
