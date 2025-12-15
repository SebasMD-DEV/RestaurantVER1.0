package pantallpersonalizada;

import Formularios.Splash;
import Formularios.FrmLogin;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {

    public static void main(String[] args) {
             
             
        Runnable mRun = () -> {
            
            // JFrame que funge como splash
            Splash mSplash = new Splash();
            mSplash.setVisible(true);
            
            try {
                Thread.sleep(3000); // 5000 milisegundos equivale a 5 segundos.
            } catch (InterruptedException ex) {
                Logger.getLogger(Main.class.getName()).log(Level.SEVERE, null, ex);
            }
            
            mSplash.dispose();
            
           
            // JFrame que funge como pantalla principal
            FrmLogin mfrBienvenida = new FrmLogin();
            mfrBienvenida.setVisible(true);
            
            
        };
        
        
        Thread mHiloSplash = new Thread(mRun);
        mHiloSplash.start();
       
        
    }
    
}
