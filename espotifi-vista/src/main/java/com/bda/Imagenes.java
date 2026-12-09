package com.bda;
import java.awt.Image;
import java.nio.file.*;
import javax.swing.ImageIcon;
import javax.imageio.ImageIO;
import java.util.UUID;

final class Imagenes {
    private Imagenes() {}
    static String guardar(String ruta) throws java.io.IOException {
        if(ruta==null||ruta.isBlank())return null;
        var imagen=ImageIO.read(Path.of(ruta).toFile());
        if(imagen==null)throw new java.io.IOException("Imagen no valida");
        Path carpeta=Path.of(System.getProperty("user.home"),".spotifi","imagenes"); Files.createDirectories(carpeta);
        Path destino=carpeta.resolve(UUID.randomUUID()+".png"); ImageIO.write(imagen,"png",destino.toFile());return destino.toString();
    }
    static ImageIcon icono(String ruta,String defecto,int w,int h) {
        ImageIcon i=null;
        if(ruta!=null&&!ruta.isBlank())try {
            var p=Path.of(ruta); if(Files.isRegularFile(p))i=new ImageIcon(p.toString());
            else {var url=Imagenes.class.getResource(ruta.startsWith("/")?ruta:"/"+ruta);if(url!=null)i=new ImageIcon(url);}
        }catch(Exception ignorada){}
        if(i==null||i.getIconWidth()<1){var url=Imagenes.class.getResource("/imagenes/"+defecto);if(url!=null)i=new ImageIcon(url);}
        if(i==null||i.getIconWidth()<1)return new ImageIcon();
        return new ImageIcon(i.getImage().getScaledInstance(Math.max(1,w),Math.max(1,h),Image.SCALE_SMOOTH));
    }
}
