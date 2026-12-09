package com.bda;
import java.awt.Color;
import java.awt.CardLayout;
import java.util.*;
import java.time.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import com.bda.domain.*;
import com.bda.dto.*;
import com.bda.enums.*;
import com.bda.service.*;
import com.formdev.flatlaf.FlatDarkLaf;
import javax.swing.UIManager;

public class PantallaPrincipal extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PantallaPrincipal.class.getName());

    private void cambiarColor(javax.swing.JButton boton) {
    JbtnInicio.setBackground(new Color(42, 42, 42));
    JbtnArtistas.setBackground(new Color(42, 42, 42));
    JbtnAlbums.setBackground(new Color(42, 42, 42));
    JbtnFavoritos.setBackground(new Color(42, 42, 42));
    JbtnPerfil.setBackground(new Color(42, 42, 42));
    JbtnGeneroRestringido.setBackground(new Color(42, 42, 42));
    JbtnCerrarSesion.setBackground(new Color(42, 42, 42));
    JbtnCanciones.setBackground(new Color(42, 42, 42));
    boton.setBackground(new Color(124, 58, 237));
}

    private void efectoMouse(javax.swing.JButton boton) {
    boton.putClientProperty(
        "FlatLaf.style",
        "hoverBackground: #5825A3; pressedBackground: #451A80"
    );

    boton.setCursor(new java.awt.Cursor(
        java.awt.Cursor.HAND_CURSOR
    ));
}

    public PantallaPrincipal() { this(null); }

    public PantallaPrincipal(UsuarioDTO usuario) {
        this.usuario = usuario;
        initComponents();
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setTitle("Spotifi");
        setLocationRelativeTo(null);
        efectoMouse(JbtnInicio);
        efectoMouse(JbtnArtistas);
        efectoMouse(JbtnAlbums);
        efectoMouse(JbtnFavoritos);
        efectoMouse(JbtnPerfil);
        efectoMouse(JbtnGeneroRestringido);
        efectoMouse(JbtnCerrarSesion);
        efectoMouse(JbtnCanciones);
        cambiarColor(JbtnInicio);
        JtxtfBuscador.putClientProperty(
        "JTextField.placeholderText",
        "Buscar artistas, albums o canciones..."
    );
        JtxtfBuscador.putClientProperty(
        "JTextField.leadingIcon",
        new javax.swing.ImageIcon(
        getClass().getResource("/imagenes/lupa.png")
    )
    );
        JtblCanciones.getTableHeader().setBackground(
        new Color(48, 48, 55)
    );

        JtblCanciones.getTableHeader().setForeground(
            new Color(199, 125, 255)
    );

        JtblCanciones.getTableHeader().setFont(
            new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13)
    );

        JtblCanciones.getTableHeader().setReorderingAllowed(false);
        JtxtBuscadorCancionesMenuPrincipal.putClientProperty(
        "JTextField.leadingIcon",
        new javax.swing.ImageIcon(
            getClass().getResource("/imagenes/lupa.png")
        )
    );

        JtxtBuscadorCancionesMenuPrincipal.putClientProperty(
        "JTextField.placeholderText",
        "Buscar cancion..."
    );
        JtxtBuscadorArtistaMenuPrincipal.putClientProperty(
        "JTextField.leadingIcon",
        new javax.swing.ImageIcon(
        getClass().getResource("/imagenes/lupa.png")
    )
    );

        JtxtBuscadorArtistaMenuPrincipal.putClientProperty(
        "JTextField.placeholderText",
        "Buscar artista..."
    );
        JtblArtistasMenuPrincipal.getTableHeader().setBackground(new Color(48, 48, 55));
        JtblArtistasMenuPrincipal.getTableHeader().setForeground(new Color(199, 125, 255));
        JtblArtistasMenuPrincipal.getTableHeader().setFont(new java.awt.Font("Segoe UI", 1, 13));
        JtblArtistasMenuPrincipal.getTableHeader().setReorderingAllowed(false);

       JtblArtistasMenuPrincipal.setSelectionMode(
        javax.swing.ListSelectionModel.SINGLE_SELECTION
);
       JtblAlbums.setSelectionMode(
        javax.swing.ListSelectionModel.SINGLE_SELECTION
);
        JtblAlbums.getTableHeader().setBackground(new Color(48, 48, 55));
        JtblAlbums.getTableHeader().setForeground(new Color(199, 125, 255));
        JtblAlbums.getTableHeader().setFont(new java.awt.Font("Segoe UI", 1, 13));
        JtblAlbums.getTableHeader().setReorderingAllowed(false);

        JtxtBuscadorAlbumsMenuPrincipal.putClientProperty(
        "JTextField.leadingIcon",
        new javax.swing.ImageIcon(
            getClass().getResource("/imagenes/lupa.png")
        )
    );

        JtxtBuscadorAlbumsMenuPrincipal.putClientProperty(
        "JTextField.placeholderText",
        "Buscar album..."
    );
        JtblFavoritosMenuPrincipal.getTableHeader().setBackground(new Color(48, 48, 55));
        JtblFavoritosMenuPrincipal.getTableHeader().setForeground(new Color(199, 125, 255));
        JtblFavoritosMenuPrincipal.getTableHeader().setFont(new java.awt.Font("Segoe UI", 1, 13));
        JtblFavoritosMenuPrincipal.getTableHeader().setReorderingAllowed(false);

        JtblGenerosRestringidos.setSelectionMode(
        javax.swing.ListSelectionModel.SINGLE_SELECTION
);
        JtblGenerosRestringidos.getTableHeader().setBackground(new Color(48, 48, 55));
        JtblGenerosRestringidos.getTableHeader().setForeground(new Color(199, 125, 255));
        JtblGenerosRestringidos.getTableHeader().setFont(new java.awt.Font("Segoe UI", 1, 13));
        JtblGenerosRestringidos.getTableHeader().setReorderingAllowed(false);

        JtblGenerosRestringidos.getColumnModel().getColumn(0).setMaxWidth(45);
        JtblAlbumsDelArtista.getTableHeader().setForeground(new Color(199, 125, 255));
        JtblAlbumsDelArtista.getTableHeader().setFont(new java.awt.Font("Segoe UI", 1, 13));
        JtblAlbumsDelArtista.getTableHeader().setReorderingAllowed(false);

        JtblAlbumsDelArtista.getColumnModel().getColumn(0).setMaxWidth(45);
        JtblAlbumsDelArtista.getColumnModel().getColumn(1).setMaxWidth(90);

        JtblIntegrantesBanda.getTableHeader().setBackground(new Color(48, 48, 55));
        JtblIntegrantesBanda.getTableHeader().setForeground(new Color(199, 125, 255));
        JtblIntegrantesBanda.getTableHeader().setFont(new java.awt.Font("Segoe UI", 1, 13));
        JtblIntegrantesBanda.getTableHeader().setReorderingAllowed(false);

        JtblIntegrantesBanda.getTableHeader().setBackground(new Color(48, 48, 55));
        JtblIntegrantesBanda.getTableHeader().setForeground(new Color(199, 125, 255));
        JtblIntegrantesBanda.getTableHeader().setFont(new java.awt.Font("Segoe UI", 1, 13));
        JtblIntegrantesBanda.getTableHeader().setReorderingAllowed(false);

        JtblIntegrantesBanda.getColumnModel().getColumn(0).setMaxWidth(45);
        JtblIntegrantesBanda.getColumnModel().getColumn(1).setMaxWidth(90);

        JtblCancionesDelAlbum.getTableHeader().setBackground(new Color(48, 48, 55));
        JtblCancionesDelAlbum.getTableHeader().setForeground(new Color(199, 125, 255));
        JtblCancionesDelAlbum.getTableHeader().setFont(new java.awt.Font("Segoe UI", 1, 13));
        JtblCancionesDelAlbum.getTableHeader().setReorderingAllowed(false);

        JtblCancionesDelAlbum.getColumnModel().getColumn(0).setMaxWidth(45);
        JtblCancionesDelAlbum.getColumnModel().getColumn(2).setMaxWidth(120);

        JtblResultadosArtistas.getTableHeader().setBackground(new Color(48,48,55));
        JtblResultadosArtistas.getTableHeader().setForeground(new Color(199,125,255));
        JtblResultadosArtistas.getTableHeader().setFont(new java.awt.Font("Segoe UI",1,13));
        JtblResultadosArtistas.getTableHeader().setReorderingAllowed(false);

        JtblResultadosAlbums.getTableHeader().setBackground(new Color(48,48,55));
        JtblResultadosAlbums.getTableHeader().setForeground(new Color(199,125,255));
        JtblResultadosAlbums.getTableHeader().setFont(new java.awt.Font("Segoe UI",1,13));
        JtblResultadosAlbums.getTableHeader().setReorderingAllowed(false);

        JtblResultadosCanciones.getTableHeader().setBackground(new Color(48,48,55));
        JtblResultadosCanciones.getTableHeader().setForeground(new Color(199,125,255));
        JtblResultadosCanciones.getTableHeader().setFont(new java.awt.Font("Segoe UI",1,13));
        JtblResultadosCanciones.getTableHeader().setReorderingAllowed(false);

        JtblResultadosArtistas.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        JtblResultadosAlbums.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        JtblResultadosCanciones.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        if (usuario != null) {
            configurarInterfaz();
            usuarios = new UsuarioService(); artistas = new ArtistaService(); albums = new AlbumService();
            favoritos = new FavoritoService(); generos = new GeneroService(); busqueda = new BusquedaService();
            conectarEventos(); cargarInicio();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        JpnlMenuPantallaPrincipal = new javax.swing.JPanel();
        JbtnInicio = new javax.swing.JButton();
        JbtnArtistas = new javax.swing.JButton();
        JbtnAlbums = new javax.swing.JButton();
        JbtnFavoritos = new javax.swing.JButton();
        JbtnPerfil = new javax.swing.JButton();
        JbtnGeneroRestringido = new javax.swing.JButton();
        JbtnCerrarSesion = new javax.swing.JButton();
        JbtnCanciones = new javax.swing.JButton();
        JlblTituloMenuPrincipal = new javax.swing.JLabel();
        JpnleContenedorDeLimites = new javax.swing.JPanel();
        JpnlContenido = new javax.swing.JPanel();
        JScrllpMenuPrincipal = new javax.swing.JScrollPane();
        JpnlInicioMenuPrincipal = new javax.swing.JPanel();
        JlblTituloInicioMenuPrincipal = new javax.swing.JLabel();
        JlblTextoInicioMenuPrincipal = new javax.swing.JLabel();
        JlblSubTituloInicioMenuPrincipal = new javax.swing.JLabel();
        JlblArtistasDIncioMenuPrincipal = new javax.swing.JLabel();
        JlblVerTodosArtistasInicioMenuPrincipal = new javax.swing.JLabel();
        JlblAlbumsDInicioMenuPrincipal = new javax.swing.JLabel();
        JlblTodoAlbumsInicioMenuPrincipal = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        JpnlAlbumsInicioMenuPrincipal = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

                g2.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
            }
        };
        JbtnExplorarAlbumsInicioMenuPrincipal = new javax.swing.JButton();
        JlblTextoAlbumsMenuPrincipal = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        JpnlCancionesInicioMenuPrincipal = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

                g2.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
            }
        };
        JbtnExplorarCancionesInicioMenuPrincipal = new javax.swing.JButton();
        JlblTextoCancionesMenuPrincipal = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        JpnlArtistasInicioMenuPrincipal = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

                g2.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
            }
        };
        JlblInicioTextoArtistaMenuPrincipal = new javax.swing.JLabel();
        JbtnExplorarArtistasInicioMenuPrincipal = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jPanel11 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

                g2.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
            }
        };
        jLabel1 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

                g2.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
            }
        };
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

                g2.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
            }
        };
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

                g2.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
            }
        };
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

                g2.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
            }
        };
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

                g2.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
            }
        };
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

                g2.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
            }
        };
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

                g2.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
            }
        };
        jLabel2 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        JlblAlbumsDInicioMenuPrincipal1 = new javax.swing.JLabel();
        JlblTodoAlbumsInicioMenuPrincipal1 = new javax.swing.JLabel();
        jPanel13 = new javax.swing.JPanel();
        jPanel14 = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

                g2.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
            }
        };
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();
        jPanel15 = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

                g2.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
            }
        };
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jLabel42 = new javax.swing.JLabel();
        jPanel16 = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

                g2.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
            }
        };
        jLabel35 = new javax.swing.JLabel();
        jLabel36 = new javax.swing.JLabel();
        jLabel37 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        jPanel17 = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

                g2.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
            }
        };
        jLabel3 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        jLabel40 = new javax.swing.JLabel();
        JpnlCancionesMenuPrincipal = new javax.swing.JPanel();
        JlblTituloCancionesMenuPrincipal = new javax.swing.JLabel();
        JlblTxtCancionesMenuPrincipal = new javax.swing.JLabel();
        JtxtBuscadorCancionesMenuPrincipal = new javax.swing.JTextField();
        JcmbxFiltroCancionesMenuPrincipal = new javax.swing.JComboBox<>();
        JbtnFiltrarCancionesMenuPrincipal = new javax.swing.JButton();
        JscrllpCancionesMenuPrincipal = new javax.swing.JScrollPane();
        JtblCanciones = new javax.swing.JTable();
        JlblTxxCancionesMenuPrincipal = new javax.swing.JLabel();
        JlblTotalCancionesMenuPrincipal = new javax.swing.JLabel();
        JbtnAgregarCancionesFavoritas = new javax.swing.JButton();
        JpnlArtistasMenuPrincipal = new javax.swing.JPanel();
        JlblTituloCancionesMenuPrincipal1 = new javax.swing.JLabel();
        JlblTxtCancionesMenuPrincipal1 = new javax.swing.JLabel();
        JtxtBuscadorArtistaMenuPrincipal = new javax.swing.JTextField();
        JcmbxGeneroArtistaMenuPrincipal = new javax.swing.JComboBox<>();
        JcmbxTipoArtistaMenuPrincipal = new javax.swing.JComboBox<>();
        JbtnFiltrarArtistasMenuPrincipal = new javax.swing.JButton();
        JscrllpArtistasMenuPrincipal = new javax.swing.JScrollPane();
        JtblArtistasMenuPrincipal = new javax.swing.JTable();
        JbtnAgregarArtistasFavoritos = new javax.swing.JButton();
        JlblTxxArtistasMenuPrincipal1 = new javax.swing.JLabel();
        JlblTotalArtistasMenuPrincipal1 = new javax.swing.JLabel();
        JbtnVerDetallesArtistas = new javax.swing.JButton();
        JpanlAlbumsMenuPrincipal = new javax.swing.JPanel();
        JscrllpCancionesMenuPrincipal1 = new javax.swing.JScrollPane();
        JtblAlbums = new javax.swing.JTable();
        JlblTituloAlbumsMenuPrincipal = new javax.swing.JLabel();
        JtxtBuscadorAlbumsMenuPrincipal = new javax.swing.JTextField();
        JcmbxFiltroAlbumsMenuPrincipal = new javax.swing.JComboBox<>();
        JbtnFiltrarAlbumsMenuPrincipal = new javax.swing.JButton();
        jftxfFiltrarFechaAlbumsMenuPrincipal = new javax.swing.JFormattedTextField();
        JlblTxtAlbumsMenuPrincipal2 = new javax.swing.JLabel();
        JlblTxxAlbumsMenuPrincipal = new javax.swing.JLabel();
        JlblTotalAlbumsMenuPrincipal = new javax.swing.JLabel();
        JbtnVerDetallesAlbums = new javax.swing.JButton();
        JbtnAgregarAlbumsFavoritos = new javax.swing.JButton();
        JpnlFavoritosMenuPrincipal = new javax.swing.JPanel();
        JlblTitutloFavoritosMenuPrincipal = new javax.swing.JLabel();
        JlblTextoFavoritosMenuPrincipal = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        JpnlAlbumsFavoritos = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

                g2.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
            }
        };
        JlblTextoAlbumsFavoritos = new javax.swing.JLabel();
        jLabel45 = new javax.swing.JLabel();
        JlblTotalAlbumsFavoritos = new javax.swing.JLabel();
        JpnlCancionesFavoritos = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

                g2.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
            }
        };
        JlblTextoCancionesFavoritos = new javax.swing.JLabel();
        jLabel46 = new javax.swing.JLabel();
        JlblTotalCancionesFavoritas = new javax.swing.JLabel();
        JpnlArtistasFavoritos = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

                g2.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
            }
        };
        JlblInicioTextoArtistaFavoritos = new javax.swing.JLabel();
        jLabel47 = new javax.swing.JLabel();
        JlblTotalArtistasFavoritos = new javax.swing.JLabel();
        JcmbxTiposFavorito = new javax.swing.JComboBox<>();
        JcmbxGeneroFavorito = new javax.swing.JComboBox<>();
        JtxtfPeriodoFavorito = new javax.swing.JFormattedTextField();
        JbtnFiltrarFavoritos = new javax.swing.JButton();
        JscrllpFavoritoMenuPrincipal = new javax.swing.JScrollPane();
        JtblFavoritosMenuPrincipal = new javax.swing.JTable();
        JbtnQuitarDFavoritosFavorito = new javax.swing.JButton();
        JbtnVerDetallesFavorito = new javax.swing.JButton();
        JlblTotalFavoritosFavorito = new javax.swing.JLabel();
        jLabel48 = new javax.swing.JLabel();
        JScrllpMiPerfilMenuPrincipal = new javax.swing.JScrollPane();
        JpnlPerfilMenuPrincipal = new javax.swing.JPanel();
        JlblTitutloFavoritosMenuPrincipal1 = new javax.swing.JLabel();
        JlblTextoFavoritosMenuPrincipal1 = new javax.swing.JLabel();
        JlblBibliotecaMiPerfil = new javax.swing.JLabel();
        JpnaleContenedorBilbiotecaMiPerfil = new javax.swing.JPanel();
        JpnlAlbumsFavoritos1 = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

                g2.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
            }
        };
        JlblTextoAlbumsFavoritos1 = new javax.swing.JLabel();
        jLabel49 = new javax.swing.JLabel();
        JbtnConsultarFavoritosMiPerfil = new javax.swing.JButton();
        JpnlCancionesFavoritos1 = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

                g2.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
            }
        };
        JlblTextoCancionesFavoritos1 = new javax.swing.JLabel();
        jLabel50 = new javax.swing.JLabel();
        JbtnConsultarGenerosRestrigidosMiPerfil = new javax.swing.JButton();
        JpnlContenedorInformacionMiPerfil = new javax.swing.JPanel();
        JpnlDescripciondeMiPerfil = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

                g2.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);

                g2.dispose();
            }
        };
        JlblFotoPerfilMiPerfil = new javax.swing.JLabel();
        JlblNombrePerfilMiPerfil = new javax.swing.JLabel();
        JlblCorreoPerfilMiPerfil = new javax.swing.JLabel();
        JbtnEditarPerfilMiPerfil = new javax.swing.JButton();
        JlblTxInformacionCuentaMiPerfil = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        JlblNombreUsuarioMiPerfil = new javax.swing.JLabel();
        JtxtfNombreUsuarioMiPerfil = new javax.swing.JTextField();
        JlblCorreoUsuarioMiPerfil = new javax.swing.JLabel();
        JtxtfCorreoMiPerfil = new javax.swing.JTextField();
        JlblContraseñaMiPerifil = new javax.swing.JLabel();
        JpswfContraseñaMiPerfil = new javax.swing.JPasswordField();
        JpnlGenerosRestringidos = new javax.swing.JPanel();
        JlblTituloGenerosRestringidos = new javax.swing.JLabel();
        jLabel51 = new javax.swing.JLabel();
        jPanel18 = new javax.swing.JPanel();
        jLabel52 = new javax.swing.JLabel();
        jLabel53 = new javax.swing.JLabel();
        JcmbxGenerosGeneroRestringido = new javax.swing.JComboBox<>();
        JbtnRestringirGeneroGenerosRestringidos = new javax.swing.JButton();
        jLabel54 = new javax.swing.JLabel();
        JscrllpCancionesMenuPrincipal2 = new javax.swing.JScrollPane();
        JtblGenerosRestringidos = new javax.swing.JTable();
        jLabel55 = new javax.swing.JLabel();
        JlblTotalGeneroRestringidos = new javax.swing.JLabel();
        JbtnQuitarRestriccionGeneroRestringido = new javax.swing.JButton();
        JscrlpEditarMiPerfil = new javax.swing.JScrollPane();
        JpnlEditarMiPerfil = new javax.swing.JPanel();
        JlblTitutloFavoritosMenuPrincipal2 = new javax.swing.JLabel();
        JlblTextoFavoritosMenuPrincipal2 = new javax.swing.JLabel();
        jPanel19 = new javax.swing.JPanel();
        JpnlDescripciondeMiPerfil1 = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

                g2.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);

                g2.dispose();
            }
        };
        JlblFotoPerfilEditarMiPerfil = new javax.swing.JLabel();
        JbtnCambiarImagenEditarPerfilMiPerfil = new javax.swing.JButton();
        JlblTxInformacionCuentaMiPerfil1 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        JlblNombreUsuarioMiPerfil1 = new javax.swing.JLabel();
        JtxtfNombreUsuarioEditarMiPerfil = new javax.swing.JTextField();
        JlblCorreoUsuarioEditarMiPerfil = new javax.swing.JLabel();
        JtxtfCorreoEditarMiPerfil = new javax.swing.JTextField();
        JlblContraseñaActualEditarMiPerifil = new javax.swing.JLabel();
        JpswfContraseñaActualEditarMiPerfil = new javax.swing.JPasswordField();
        jSeparator3 = new javax.swing.JSeparator();
        JlblSubtituloEditarMiPerfil = new javax.swing.JLabel();
        JlblAvisarEditarMiPerfil = new javax.swing.JLabel();
        JlblContraseñaNuevaEditarMiPerifil = new javax.swing.JLabel();
        JpswfContraseñaNuevaEditarMiPerfil = new javax.swing.JPasswordField();
        JlblConfirmarContraseñaEditarMiPerifil = new javax.swing.JLabel();
        JpswfConfirmarContraseñaEditarMiPerfil = new javax.swing.JPasswordField();
        JbtnCancelarEditarMiPerfil = new javax.swing.JButton();
        JbtnGuardarCambiosEditarMiPerfil = new javax.swing.JButton();
        JscrllpDetallesArtista = new javax.swing.JScrollPane();
        JpnlDetallesArtista = new javax.swing.JPanel();
        JlblVolverAtrasDetallesArtista = new javax.swing.JLabel();
        JlblTituloDetallesArtista = new javax.swing.JLabel();
        JpnlContedorDatosDetallesArtista = new javax.swing.JPanel();
        JpnlDatosDelArtistaDetallesArtista = new javax.swing.JPanel();
        JlblFotoDelArtistaDetallesArtista = new javax.swing.JLabel();
        JlblNombreDelAritstaDetallesArtista = new javax.swing.JLabel();
        JlblGeneroDetallesArtista = new javax.swing.JLabel();
        JlblGenerosDelArtistaDetalleArtista = new javax.swing.JLabel();
        JlblAlbumsDetallesArtista = new javax.swing.JLabel();
        JlblTotalDeAlbumDelArtistaDetallesArtista = new javax.swing.JLabel();
        JbtnAgregarAFavoritosDetallesArtista = new javax.swing.JButton();
        JlblSubtituloDetallesArtista = new javax.swing.JLabel();
        JscrllpCancionesMenuPrincipal3 = new javax.swing.JScrollPane();
        JtblAlbumsDelArtista = new javax.swing.JTable();
        JbtnVerAlbumDetallesArtista = new javax.swing.JButton();
        JscrllpDetallesBanda = new javax.swing.JScrollPane();
        JpnlDetallesBanda = new javax.swing.JPanel();
        JlblVolverAtrasDetallesBanda = new javax.swing.JLabel();
        JlblTituloDetallesBanda = new javax.swing.JLabel();
        JpnlContedorDatosDetallesBanda = new javax.swing.JPanel();
        JpnlDatosDeLaBandaDetallesBanda = new javax.swing.JPanel();
        JlblFotoDeBandaDetallesBanda = new javax.swing.JLabel();
        JlblNombreDeBandaDetallesBanda = new javax.swing.JLabel();
        JlblGeneroBandaDetallesBanda = new javax.swing.JLabel();
        JlblGenerosDeLaBandaDetalleBanda = new javax.swing.JLabel();
        JbtnAgregarAFavoritosDetallesBanda = new javax.swing.JButton();
        JlblSubtituloDetallesBanda = new javax.swing.JLabel();
        JscrllpCancionesMenuPrincipal4 = new javax.swing.JScrollPane();
        JtblIntegrantesBanda = new javax.swing.JTable();
        JbtnVerAlbumDetallesBanda = new javax.swing.JButton();
        JcmbxEstadoDeIntegrantesAlbumBandaDetallesBanda = new javax.swing.JComboBox<>();
        JscrllpCancionesMenuPrincipal5 = new javax.swing.JScrollPane();
        JtblAlbumsDeLaBanda = new javax.swing.JTable();
        JlblSubtituloDetallesBanda1 = new javax.swing.JLabel();
        JscrllpDetallesAlbum = new javax.swing.JScrollPane();
        JpnlDetallesAlbum = new javax.swing.JPanel();
        JlblVolverAtrasDetallesAlbum = new javax.swing.JLabel();
        JlblTituloDetallesAlbum = new javax.swing.JLabel();
        JlblSubtituloDetallesAlbum = new javax.swing.JLabel();
        JscrllpCancionesMenuPrincipal6 = new javax.swing.JScrollPane();
        JtblCancionesDelAlbum = new javax.swing.JTable();
        JbtnAgregarCancionFavoritosDetallesAlbum = new javax.swing.JButton();
        jPanel20 = new javax.swing.JPanel();
        JpnlDatosDelArtistaDetallesArtista1 = new javax.swing.JPanel();
        JlblFotoDelAlbumDetallesAlbum = new javax.swing.JLabel();
        JlblNombreDelAlbumDetallesAlbum = new javax.swing.JLabel();
        JlblGeneroDetallesArtista1 = new javax.swing.JLabel();
        JlblGeneroAlbumDetallesAlbum = new javax.swing.JLabel();
        JlblLanzamientoAlbumDetallesAlbum = new javax.swing.JLabel();
        JlblGenerosDelAlbumDetallesAlbum = new javax.swing.JLabel();
        JbtnAgregarAlbumFavoritosDetalleAlbum = new javax.swing.JButton();
        JlblFechaDeLanzamientoDelAlbumDetallesAlbum = new javax.swing.JLabel();
        JscrlPantallaDeBusquedaMenuPrincipal = new javax.swing.JScrollPane();
        JpnlPantallaDeBusquedaMenuPrincipal = new javax.swing.JPanel();
        JscrllpArtistasMenuPrincipal1 = new javax.swing.JScrollPane();
        JtblResultadosCanciones = new javax.swing.JTable();
        JscrllpArtistasMenuPrincipal2 = new javax.swing.JScrollPane();
        JtblResultadosArtistas = new javax.swing.JTable();
        JscrllpArtistasMenuPrincipal3 = new javax.swing.JScrollPane();
        JtblResultadosAlbums = new javax.swing.JTable();
        JlblTituloResultadosDeBusqueda = new javax.swing.JLabel();
        JlblTextoResultadoBusqueda = new javax.swing.JLabel();
        JlblTituloResultadosDeBusqueda1 = new javax.swing.JLabel();
        JlblTituloResultadosDeBusqueda2 = new javax.swing.JLabel();
        JlblTituloResultadosDeBusqueda3 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        JpnlBuscadorPantallaPrincipal = new javax.swing.JPanel();
        JtxtfBuscador = new javax.swing.JTextField();
        JlblFotoPerfil = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        JcmbxFiltroBuscadorMenuPrincipal = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        JpnlMenuPantallaPrincipal.setBackground(new java.awt.Color(16, 16, 20));

        JbtnInicio.setBackground(new java.awt.Color(42, 42, 42));
        JbtnInicio.setForeground(new java.awt.Color(255, 255, 255));
        JbtnInicio.setText("Inicio");
        JbtnInicio.setFocusPainted(false);
        JbtnInicio.addActionListener(this::JbtnInicioActionPerformed);

        JbtnArtistas.setBackground(new java.awt.Color(42, 42, 42));
        JbtnArtistas.setForeground(new java.awt.Color(255, 255, 255));
        JbtnArtistas.setText("Artistas");
        JbtnArtistas.setFocusPainted(false);
        JbtnArtistas.setPreferredSize(new java.awt.Dimension(72, 32));
        JbtnArtistas.addActionListener(this::JbtnArtistasActionPerformed);

        JbtnAlbums.setBackground(new java.awt.Color(42, 42, 42));
        JbtnAlbums.setForeground(new java.awt.Color(255, 255, 255));
        JbtnAlbums.setText("Albums");
        JbtnAlbums.setFocusPainted(false);
        JbtnAlbums.setPreferredSize(new java.awt.Dimension(72, 32));
        JbtnAlbums.addActionListener(this::JbtnAlbumsActionPerformed);

        JbtnFavoritos.setBackground(new java.awt.Color(42, 42, 42));
        JbtnFavoritos.setForeground(new java.awt.Color(255, 255, 255));
        JbtnFavoritos.setText("Favoritos");
        JbtnFavoritos.setFocusPainted(false);
        JbtnFavoritos.setPreferredSize(new java.awt.Dimension(78, 32));
        JbtnFavoritos.addActionListener(this::JbtnFavoritosActionPerformed);

        JbtnPerfil.setBackground(new java.awt.Color(42, 42, 42));
        JbtnPerfil.setForeground(new java.awt.Color(255, 255, 255));
        JbtnPerfil.setText("Perfil");
        JbtnPerfil.setFocusPainted(false);
        JbtnPerfil.setPreferredSize(new java.awt.Dimension(72, 32));
        JbtnPerfil.addActionListener(this::JbtnPerfilActionPerformed);

        JbtnGeneroRestringido.setBackground(new java.awt.Color(42, 42, 42));
        JbtnGeneroRestringido.setForeground(new java.awt.Color(255, 255, 255));
        JbtnGeneroRestringido.setText("Genero Restringido");
        JbtnGeneroRestringido.setFocusPainted(false);
        JbtnGeneroRestringido.setPreferredSize(new java.awt.Dimension(131, 32));
        JbtnGeneroRestringido.addActionListener(this::JbtnGeneroRestringidoActionPerformed);

        JbtnCerrarSesion.setBackground(new java.awt.Color(42, 42, 42));
        JbtnCerrarSesion.setForeground(new java.awt.Color(255, 255, 255));
        JbtnCerrarSesion.setText("Cerrar Sesion");
        JbtnCerrarSesion.setFocusPainted(false);
        JbtnCerrarSesion.setPreferredSize(new java.awt.Dimension(99, 32));
        JbtnCerrarSesion.addActionListener(this::JbtnCerrarSesionActionPerformed);

        JbtnCanciones.setBackground(new java.awt.Color(42, 42, 42));
        JbtnCanciones.setForeground(new java.awt.Color(255, 255, 255));
        JbtnCanciones.setText("Canciones");
        JbtnCanciones.setFocusPainted(false);
        JbtnCanciones.addActionListener(this::JbtnCancionesActionPerformed);

        JlblTituloMenuPrincipal.setFont(new java.awt.Font("Segoe UI", 1, 32));
        JlblTituloMenuPrincipal.setForeground(new java.awt.Color(199, 125, 255));
        JlblTituloMenuPrincipal.setText("    Spotifi");

        javax.swing.GroupLayout JpnlMenuPantallaPrincipalLayout = new javax.swing.GroupLayout(JpnlMenuPantallaPrincipal);
        JpnlMenuPantallaPrincipal.setLayout(JpnlMenuPantallaPrincipalLayout);
        JpnlMenuPantallaPrincipalLayout.setHorizontalGroup(
            JpnlMenuPantallaPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlMenuPantallaPrincipalLayout.createSequentialGroup()
                .addContainerGap(28, Short.MAX_VALUE)
                .addGroup(JpnlMenuPantallaPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JbtnCanciones, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JbtnCerrarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JbtnGeneroRestringido, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JbtnPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JbtnFavoritos, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JbtnArtistas, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JbtnAlbums, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JbtnInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlMenuPantallaPrincipalLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(JlblTituloMenuPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        JpnlMenuPantallaPrincipalLayout.setVerticalGroup(
            JpnlMenuPantallaPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlMenuPantallaPrincipalLayout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addComponent(JlblTituloMenuPrincipal)
                .addGap(66, 66, 66)
                .addComponent(JbtnInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(JbtnCanciones, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(JbtnArtistas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(JbtnAlbums, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(JbtnFavoritos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(JbtnPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(JbtnGeneroRestringido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 924, Short.MAX_VALUE)
                .addComponent(JbtnCerrarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(53, 53, 53))
        );

        getContentPane().add(JpnlMenuPantallaPrincipal, java.awt.BorderLayout.WEST);

        JpnleContenedorDeLimites.setLayout(new java.awt.BorderLayout());

        JpnlContenido.setBackground(new java.awt.Color(24, 24, 27));
        JpnlContenido.setLayout(new java.awt.CardLayout());

        JScrllpMenuPrincipal.setBackground(new java.awt.Color(24, 24, 27));
        JScrllpMenuPrincipal.setBorder(null);
        JScrllpMenuPrincipal.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        JpnlInicioMenuPrincipal.setBackground(new java.awt.Color(24, 24, 27));
        JpnlInicioMenuPrincipal.setPreferredSize(new java.awt.Dimension(850, 1400));

        JlblTituloInicioMenuPrincipal.setFont(new java.awt.Font("Segoe UI", 1, 28));
        JlblTituloInicioMenuPrincipal.setForeground(new java.awt.Color(255, 255, 255));
        JlblTituloInicioMenuPrincipal.setText("Bienvenido a Spotifi");

        JlblTextoInicioMenuPrincipal.setFont(new java.awt.Font("Segoe UI", 0, 14));
        JlblTextoInicioMenuPrincipal.setForeground(new java.awt.Color(161, 161, 170));
        JlblTextoInicioMenuPrincipal.setText("Explora tu biblioteca musical");

        JlblSubTituloInicioMenuPrincipal.setFont(new java.awt.Font("Segoe UI", 1, 20));
        JlblSubTituloInicioMenuPrincipal.setForeground(new java.awt.Color(255, 255, 255));
        JlblSubTituloInicioMenuPrincipal.setText("Explora tu Biblioteca");

        JlblArtistasDIncioMenuPrincipal.setFont(new java.awt.Font("Segoe UI", 1, 24));
        JlblArtistasDIncioMenuPrincipal.setForeground(new java.awt.Color(255, 255, 255));
        JlblArtistasDIncioMenuPrincipal.setText("Artistas Destacados");

        JlblVerTodosArtistasInicioMenuPrincipal.setFont(new java.awt.Font("Segoe UI", 0, 14));
        JlblVerTodosArtistasInicioMenuPrincipal.setForeground(new java.awt.Color(199, 125, 255));
        JlblVerTodosArtistasInicioMenuPrincipal.setText("Ver Todos");
        JlblVerTodosArtistasInicioMenuPrincipal.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JlblVerTodosArtistasInicioMenuPrincipalMouseClicked(evt);
            }
        });

        JlblAlbumsDInicioMenuPrincipal.setFont(new java.awt.Font("Segoe UI", 1, 24));
        JlblAlbumsDInicioMenuPrincipal.setForeground(new java.awt.Color(255, 255, 255));
        JlblAlbumsDInicioMenuPrincipal.setText("Albums Destacados");

        JlblTodoAlbumsInicioMenuPrincipal.setFont(new java.awt.Font("Segoe UI", 0, 14));
        JlblTodoAlbumsInicioMenuPrincipal.setForeground(new java.awt.Color(199, 125, 255));
        JlblTodoAlbumsInicioMenuPrincipal.setText("Ver Todos");
        JlblTodoAlbumsInicioMenuPrincipal.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JlblTodoAlbumsInicioMenuPrincipalMouseClicked(evt);
            }
        });

        jPanel9.setBackground(new java.awt.Color(24, 24, 27));
        jPanel9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 20, 10));

        JpnlAlbumsInicioMenuPrincipal.setBackground(new java.awt.Color(39, 39, 47));

        JbtnExplorarAlbumsInicioMenuPrincipal.setBackground(new java.awt.Color(124, 58, 237));
        JbtnExplorarAlbumsInicioMenuPrincipal.setText("Explorar");
        JbtnExplorarAlbumsInicioMenuPrincipal.setBorderPainted(false);
        JbtnExplorarAlbumsInicioMenuPrincipal.setFocusPainted(false);
        JbtnExplorarAlbumsInicioMenuPrincipal.addActionListener(this::JbtnExplorarAlbumsInicioMenuPrincipalActionPerformed);

        JlblTextoAlbumsMenuPrincipal.setFont(new java.awt.Font("Segoe UI", 1, 14));
        JlblTextoAlbumsMenuPrincipal.setForeground(new java.awt.Color(255, 255, 255));
        JlblTextoAlbumsMenuPrincipal.setText("Albums");

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/albums.png")));

        javax.swing.GroupLayout JpnlAlbumsInicioMenuPrincipalLayout = new javax.swing.GroupLayout(JpnlAlbumsInicioMenuPrincipal);
        JpnlAlbumsInicioMenuPrincipal.setLayout(JpnlAlbumsInicioMenuPrincipalLayout);
        JpnlAlbumsInicioMenuPrincipalLayout.setHorizontalGroup(
            JpnlAlbumsInicioMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlAlbumsInicioMenuPrincipalLayout.createSequentialGroup()
                .addGap(62, 62, 62)
                .addGroup(JpnlAlbumsInicioMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JbtnExplorarAlbumsInicioMenuPrincipal)
                    .addGroup(JpnlAlbumsInicioMenuPrincipalLayout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addGroup(JpnlAlbumsInicioMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addComponent(JlblTextoAlbumsMenuPrincipal))))
                .addContainerGap(62, Short.MAX_VALUE))
        );
        JpnlAlbumsInicioMenuPrincipalLayout.setVerticalGroup(
            JpnlAlbumsInicioMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlAlbumsInicioMenuPrincipalLayout.createSequentialGroup()
                .addContainerGap(26, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblTextoAlbumsMenuPrincipal)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JbtnExplorarAlbumsInicioMenuPrincipal)
                .addContainerGap())
        );

        jPanel9.add(JpnlAlbumsInicioMenuPrincipal);

        JpnlCancionesInicioMenuPrincipal.setBackground(new java.awt.Color(39, 39, 47));

        JbtnExplorarCancionesInicioMenuPrincipal.setBackground(new java.awt.Color(124, 58, 237));
        JbtnExplorarCancionesInicioMenuPrincipal.setText("Explorar");
        JbtnExplorarCancionesInicioMenuPrincipal.setBorderPainted(false);
        JbtnExplorarCancionesInicioMenuPrincipal.setFocusPainted(false);
        JbtnExplorarCancionesInicioMenuPrincipal.addActionListener(this::JbtnExplorarCancionesInicioMenuPrincipalActionPerformed);

        JlblTextoCancionesMenuPrincipal.setFont(new java.awt.Font("Segoe UI", 1, 14));
        JlblTextoCancionesMenuPrincipal.setForeground(new java.awt.Color(255, 255, 255));
        JlblTextoCancionesMenuPrincipal.setText("Canciones");

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/canciones.png")));

        javax.swing.GroupLayout JpnlCancionesInicioMenuPrincipalLayout = new javax.swing.GroupLayout(JpnlCancionesInicioMenuPrincipal);
        JpnlCancionesInicioMenuPrincipal.setLayout(JpnlCancionesInicioMenuPrincipalLayout);
        JpnlCancionesInicioMenuPrincipalLayout.setHorizontalGroup(
            JpnlCancionesInicioMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlCancionesInicioMenuPrincipalLayout.createSequentialGroup()
                .addGroup(JpnlCancionesInicioMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(JpnlCancionesInicioMenuPrincipalLayout.createSequentialGroup()
                        .addGap(62, 62, 62)
                        .addGroup(JpnlCancionesInicioMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JlblTextoCancionesMenuPrincipal)
                            .addComponent(JbtnExplorarCancionesInicioMenuPrincipal)))
                    .addGroup(JpnlCancionesInicioMenuPrincipalLayout.createSequentialGroup()
                        .addGap(72, 72, 72)
                        .addComponent(jLabel6)))
                .addContainerGap(63, Short.MAX_VALUE))
        );
        JpnlCancionesInicioMenuPrincipalLayout.setVerticalGroup(
            JpnlCancionesInicioMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlCancionesInicioMenuPrincipalLayout.createSequentialGroup()
                .addContainerGap(23, Short.MAX_VALUE)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblTextoCancionesMenuPrincipal)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JbtnExplorarCancionesInicioMenuPrincipal)
                .addGap(9, 9, 9))
        );

        jPanel9.add(JpnlCancionesInicioMenuPrincipal);

        JpnlArtistasInicioMenuPrincipal.setBackground(new java.awt.Color(39, 39, 47));

        JlblInicioTextoArtistaMenuPrincipal.setFont(new java.awt.Font("Segoe UI", 1, 14));
        JlblInicioTextoArtistaMenuPrincipal.setForeground(new java.awt.Color(255, 255, 255));
        JlblInicioTextoArtistaMenuPrincipal.setText("Artistas");

        JbtnExplorarArtistasInicioMenuPrincipal.setBackground(new java.awt.Color(124, 58, 237));
        JbtnExplorarArtistasInicioMenuPrincipal.setText("Explorar");
        JbtnExplorarArtistasInicioMenuPrincipal.setBorderPainted(false);
        JbtnExplorarArtistasInicioMenuPrincipal.setFocusPainted(false);
        JbtnExplorarArtistasInicioMenuPrincipal.addActionListener(this::JbtnExplorarArtistasInicioMenuPrincipalActionPerformed);

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/artistas.png")));

        javax.swing.GroupLayout JpnlArtistasInicioMenuPrincipalLayout = new javax.swing.GroupLayout(JpnlArtistasInicioMenuPrincipal);
        JpnlArtistasInicioMenuPrincipal.setLayout(JpnlArtistasInicioMenuPrincipalLayout);
        JpnlArtistasInicioMenuPrincipalLayout.setHorizontalGroup(
            JpnlArtistasInicioMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlArtistasInicioMenuPrincipalLayout.createSequentialGroup()
                .addGap(62, 62, 62)
                .addGroup(JpnlArtistasInicioMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JbtnExplorarArtistasInicioMenuPrincipal)
                    .addGroup(JpnlArtistasInicioMenuPrincipalLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addGroup(JpnlArtistasInicioMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(JlblInicioTextoArtistaMenuPrincipal)
                            .addComponent(jLabel4))))
                .addContainerGap(63, Short.MAX_VALUE))
        );
        JpnlArtistasInicioMenuPrincipalLayout.setVerticalGroup(
            JpnlArtistasInicioMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlArtistasInicioMenuPrincipalLayout.createSequentialGroup()
                .addContainerGap(26, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblInicioTextoArtistaMenuPrincipal)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JbtnExplorarArtistasInicioMenuPrincipal)
                .addContainerGap())
        );

        jPanel9.add(JpnlArtistasInicioMenuPrincipal);

        jPanel11.setBackground(new java.awt.Color(24, 24, 27));
        jPanel11.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 20, 0));

        jPanel1.setBackground(new java.awt.Color(39, 39, 47));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Artista");

        jLabel7.setForeground(new java.awt.Color(161, 161, 170));
        jLabel7.setText("Genero");

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icono_artista.png")));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(jLabel1)
                    .addComponent(jLabel8))
                .addContainerGap(61, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addComponent(jLabel8)
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel7)
                .addGap(23, 23, 23))
        );

        jPanel11.add(jPanel1);

        jPanel3.setBackground(new java.awt.Color(39, 39, 47));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Artista");

        jLabel13.setForeground(new java.awt.Color(161, 161, 170));
        jLabel13.setText("Genero");

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icono_artista.png")));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel13)
                    .addComponent(jLabel12)
                    .addComponent(jLabel14))
                .addContainerGap(61, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addComponent(jLabel14)
                .addGap(18, 18, 18)
                .addComponent(jLabel12)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel13)
                .addGap(23, 23, 23))
        );

        jPanel11.add(jPanel3);

        jPanel2.setBackground(new java.awt.Color(39, 39, 47));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Artista");

        jLabel10.setForeground(new java.awt.Color(161, 161, 170));
        jLabel10.setText("Genero");

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icono_artista.png")));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel10)
                    .addComponent(jLabel9)
                    .addComponent(jLabel11))
                .addContainerGap(61, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addComponent(jLabel11)
                .addGap(18, 18, 18)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel10)
                .addGap(23, 23, 23))
        );

        jPanel11.add(jPanel2);

        jPanel4.setBackground(new java.awt.Color(39, 39, 47));

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("Artista");

        jLabel16.setForeground(new java.awt.Color(161, 161, 170));
        jLabel16.setText("Genero");

        jLabel17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icono_artista.png")));

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel16)
                    .addComponent(jLabel15)
                    .addComponent(jLabel17))
                .addContainerGap(61, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addComponent(jLabel17)
                .addGap(18, 18, 18)
                .addComponent(jLabel15)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel16)
                .addGap(23, 23, 23))
        );

        jPanel11.add(jPanel4);

        jPanel12.setBackground(new java.awt.Color(24, 24, 27));
        jPanel12.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 20, 10));

        jPanel5.setBackground(new java.awt.Color(39, 39, 47));

        jLabel18.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabel18.setForeground(new java.awt.Color(255, 255, 255));
        jLabel18.setText("Album");

        jLabel19.setForeground(new java.awt.Color(161, 161, 170));
        jLabel19.setText("Artista");

        jLabel20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/albums.png")));

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel19)
                    .addComponent(jLabel18)
                    .addComponent(jLabel20))
                .addContainerGap(61, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addComponent(jLabel20)
                .addGap(18, 18, 18)
                .addComponent(jLabel18)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel19)
                .addGap(23, 23, 23))
        );

        jPanel12.add(jPanel5);

        jPanel6.setBackground(new java.awt.Color(39, 39, 47));

        jLabel21.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabel21.setForeground(new java.awt.Color(255, 255, 255));
        jLabel21.setText("Album");

        jLabel22.setForeground(new java.awt.Color(161, 161, 170));
        jLabel22.setText("Artista");

        jLabel23.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/albums.png")));

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel22)
                    .addComponent(jLabel21)
                    .addComponent(jLabel23))
                .addContainerGap(61, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addComponent(jLabel23)
                .addGap(18, 18, 18)
                .addComponent(jLabel21)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel22)
                .addGap(23, 23, 23))
        );

        jPanel12.add(jPanel6);

        jPanel7.setBackground(new java.awt.Color(39, 39, 47));

        jLabel24.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabel24.setForeground(new java.awt.Color(255, 255, 255));
        jLabel24.setText("Album");

        jLabel25.setForeground(new java.awt.Color(161, 161, 170));
        jLabel25.setText("Artista");

        jLabel26.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/albums.png")));

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel25)
                    .addComponent(jLabel24)
                    .addComponent(jLabel26))
                .addContainerGap(61, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addComponent(jLabel26)
                .addGap(18, 18, 18)
                .addComponent(jLabel24)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel25)
                .addGap(23, 23, 23))
        );

        jPanel12.add(jPanel7);

        jPanel8.setBackground(new java.awt.Color(39, 39, 47));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Album");

        jLabel27.setForeground(new java.awt.Color(161, 161, 170));
        jLabel27.setText("Artista");

        jLabel28.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/albums.png")));

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel27)
                    .addComponent(jLabel2)
                    .addComponent(jLabel28))
                .addContainerGap(61, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addComponent(jLabel28)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel27)
                .addGap(23, 23, 23))
        );

        jPanel12.add(jPanel8);

        JlblAlbumsDInicioMenuPrincipal1.setFont(new java.awt.Font("Segoe UI", 1, 24));
        JlblAlbumsDInicioMenuPrincipal1.setForeground(new java.awt.Color(255, 255, 255));
        JlblAlbumsDInicioMenuPrincipal1.setText("Canciones Destacadas");

        JlblTodoAlbumsInicioMenuPrincipal1.setFont(new java.awt.Font("Segoe UI", 0, 14));
        JlblTodoAlbumsInicioMenuPrincipal1.setForeground(new java.awt.Color(199, 125, 255));
        JlblTodoAlbumsInicioMenuPrincipal1.setText("Ver Todos");
        JlblTodoAlbumsInicioMenuPrincipal1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JlblTodoAlbumsInicioMenuPrincipal1MouseClicked(evt);
            }
        });

        jPanel13.setBackground(new java.awt.Color(24, 24, 27));
        jPanel13.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 20, 10));

        jPanel14.setBackground(new java.awt.Color(39, 39, 47));

        jLabel29.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabel29.setForeground(new java.awt.Color(255, 255, 255));
        jLabel29.setText("Titulo");

        jLabel30.setForeground(new java.awt.Color(161, 161, 170));
        jLabel30.setText("Artista");

        jLabel31.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/canciones.png")));

        jLabel43.setForeground(new java.awt.Color(255, 255, 255));
        jLabel43.setText("Tiempo");

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel43)
                    .addComponent(jLabel30)
                    .addComponent(jLabel29)
                    .addComponent(jLabel31))
                .addContainerGap(61, Short.MAX_VALUE))
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel14Layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addComponent(jLabel31)
                .addGap(18, 18, 18)
                .addComponent(jLabel29)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel30)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel43)
                .addGap(7, 7, 7))
        );

        jPanel13.add(jPanel14);

        jPanel15.setBackground(new java.awt.Color(39, 39, 47));

        jLabel32.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabel32.setForeground(new java.awt.Color(255, 255, 255));
        jLabel32.setText("Titulo");

        jLabel33.setForeground(new java.awt.Color(161, 161, 170));
        jLabel33.setText("Artista");

        jLabel34.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/canciones.png")));

        jLabel42.setForeground(new java.awt.Color(255, 255, 255));
        jLabel42.setText("Tiempo");

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel42)
                    .addComponent(jLabel33)
                    .addComponent(jLabel32)
                    .addComponent(jLabel34))
                .addContainerGap(61, Short.MAX_VALUE))
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel15Layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addComponent(jLabel34)
                .addGap(18, 18, 18)
                .addComponent(jLabel32)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel33)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel42)
                .addGap(7, 7, 7))
        );

        jPanel13.add(jPanel15);

        jPanel16.setBackground(new java.awt.Color(39, 39, 47));

        jLabel35.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabel35.setForeground(new java.awt.Color(255, 255, 255));
        jLabel35.setText("Titulo");

        jLabel36.setForeground(new java.awt.Color(161, 161, 170));
        jLabel36.setText("Artista");

        jLabel37.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/canciones.png")));

        jLabel41.setForeground(new java.awt.Color(255, 255, 255));
        jLabel41.setText("Tiempo");

        javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
        jPanel16.setLayout(jPanel16Layout);
        jPanel16Layout.setHorizontalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel41)
                    .addComponent(jLabel36)
                    .addComponent(jLabel35)
                    .addComponent(jLabel37))
                .addContainerGap(61, Short.MAX_VALUE))
        );
        jPanel16Layout.setVerticalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel16Layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addComponent(jLabel37)
                .addGap(18, 18, 18)
                .addComponent(jLabel35)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel36)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel41)
                .addGap(7, 7, 7))
        );

        jPanel13.add(jPanel16);

        jPanel17.setBackground(new java.awt.Color(39, 39, 47));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Titulo");

        jLabel38.setForeground(new java.awt.Color(161, 161, 170));
        jLabel38.setText("Artista");

        jLabel39.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/canciones.png")));

        jLabel40.setForeground(new java.awt.Color(255, 255, 255));
        jLabel40.setText("Tiempo");

        javax.swing.GroupLayout jPanel17Layout = new javax.swing.GroupLayout(jPanel17);
        jPanel17.setLayout(jPanel17Layout);
        jPanel17Layout.setHorizontalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel17Layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel40)
                    .addComponent(jLabel38)
                    .addComponent(jLabel3)
                    .addComponent(jLabel39))
                .addContainerGap(61, Short.MAX_VALUE))
        );
        jPanel17Layout.setVerticalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel17Layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addComponent(jLabel39)
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel38)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel40)
                .addGap(7, 7, 7))
        );

        jPanel13.add(jPanel17);

        javax.swing.GroupLayout JpnlInicioMenuPrincipalLayout = new javax.swing.GroupLayout(JpnlInicioMenuPrincipal);
        JpnlInicioMenuPrincipal.setLayout(JpnlInicioMenuPrincipalLayout);
        JpnlInicioMenuPrincipalLayout.setHorizontalGroup(
            JpnlInicioMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel12, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(JpnlInicioMenuPrincipalLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(JpnlInicioMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(JpnlInicioMenuPrincipalLayout.createSequentialGroup()
                        .addGroup(JpnlInicioMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JlblTituloInicioMenuPrincipal)
                            .addComponent(JlblTextoInicioMenuPrincipal)
                            .addComponent(JlblSubTituloInicioMenuPrincipal))
                        .addContainerGap(698, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlInicioMenuPrincipalLayout.createSequentialGroup()
                        .addGroup(JpnlInicioMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(JpnlInicioMenuPrincipalLayout.createSequentialGroup()
                                .addComponent(JlblArtistasDIncioMenuPrincipal)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(JlblVerTodosArtistasInicioMenuPrincipal))
                            .addGroup(JpnlInicioMenuPrincipalLayout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(JlblTodoAlbumsInicioMenuPrincipal)))
                        .addGap(34, 34, 34))
                    .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(JpnlInicioMenuPrincipalLayout.createSequentialGroup()
                        .addGroup(JpnlInicioMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(JpnlInicioMenuPrincipalLayout.createSequentialGroup()
                                .addComponent(JlblAlbumsDInicioMenuPrincipal)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(jPanel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addContainerGap())
                    .addGroup(JpnlInicioMenuPrincipalLayout.createSequentialGroup()
                        .addComponent(JlblAlbumsDInicioMenuPrincipal1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(JlblTodoAlbumsInicioMenuPrincipal1)
                        .addGap(30, 30, 30))
                    .addComponent(jPanel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        JpnlInicioMenuPrincipalLayout.setVerticalGroup(
            JpnlInicioMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlInicioMenuPrincipalLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(JlblTituloInicioMenuPrincipal)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(JlblTextoInicioMenuPrincipal)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(JlblSubTituloInicioMenuPrincipal)
                .addGap(40, 40, 40)
                .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addGroup(JpnlInicioMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(JlblArtistasDIncioMenuPrincipal)
                    .addComponent(JlblVerTodosArtistasInicioMenuPrincipal))
                .addGap(18, 18, 18)
                .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(JpnlInicioMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(JlblAlbumsDInicioMenuPrincipal)
                    .addComponent(JlblTodoAlbumsInicioMenuPrincipal))
                .addGap(18, 18, 18)
                .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(JpnlInicioMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(JlblAlbumsDInicioMenuPrincipal1)
                    .addComponent(JlblTodoAlbumsInicioMenuPrincipal1))
                .addGap(18, 18, 18)
                .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(325, Short.MAX_VALUE))
        );

        JScrllpMenuPrincipal.setViewportView(JpnlInicioMenuPrincipal);

        JpnlContenido.add(JScrllpMenuPrincipal, "inicio");

        JpnlCancionesMenuPrincipal.setBackground(new java.awt.Color(24, 24, 27));

        JlblTituloCancionesMenuPrincipal.setFont(new java.awt.Font("Segoe UI", 1, 38));
        JlblTituloCancionesMenuPrincipal.setForeground(new java.awt.Color(255, 255, 255));
        JlblTituloCancionesMenuPrincipal.setText("Canciones");

        JlblTxtCancionesMenuPrincipal.setForeground(new java.awt.Color(161, 161, 170));
        JlblTxtCancionesMenuPrincipal.setText("Explora canciones en tu biblioteca musical");

        JtxtBuscadorCancionesMenuPrincipal.setBackground(new java.awt.Color(39, 39, 47));
        JtxtBuscadorCancionesMenuPrincipal.addActionListener(this::JtxtBuscadorCancionesMenuPrincipalActionPerformed);

        JcmbxFiltroCancionesMenuPrincipal.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        JcmbxFiltroCancionesMenuPrincipal.addActionListener(this::JcmbxFiltroCancionesMenuPrincipalActionPerformed);

        JbtnFiltrarCancionesMenuPrincipal.setBackground(new java.awt.Color(124, 58, 237));
        JbtnFiltrarCancionesMenuPrincipal.setForeground(new java.awt.Color(255, 255, 255));
        JbtnFiltrarCancionesMenuPrincipal.setText("Filtrar");
        JbtnFiltrarCancionesMenuPrincipal.addActionListener(this::JbtnFiltrarCancionesMenuPrincipalActionPerformed);

        JtblCanciones.setAutoCreateRowSorter(true);
        JtblCanciones.setBackground(new java.awt.Color(39, 39, 47));
        JtblCanciones.setForeground(new java.awt.Color(255, 255, 255));
        JtblCanciones.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"1", "A", "A", "A", "A", null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "#", "Cancion", "Artista", "Album", "Genero", "Duracion"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        JtblCanciones.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        JtblCanciones.setGridColor(new java.awt.Color(73, 73, 80));
        JtblCanciones.setRowHeight(40);
        JtblCanciones.setSelectionBackground(new java.awt.Color(69, 50, 83));
        JtblCanciones.setSelectionForeground(new java.awt.Color(255, 255, 255));
        JtblCanciones.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        JtblCanciones.setShowGrid(false);
        JtblCanciones.setShowHorizontalLines(true);
        JscrllpCancionesMenuPrincipal.setViewportView(JtblCanciones);

        JlblTxxCancionesMenuPrincipal.setForeground(new java.awt.Color(255, 255, 255));
        JlblTxxCancionesMenuPrincipal.setText("Total:");

        JlblTotalCancionesMenuPrincipal.setForeground(new java.awt.Color(124, 58, 237));
        JlblTotalCancionesMenuPrincipal.setText("0");

        JbtnAgregarCancionesFavoritas.setBackground(new java.awt.Color(124, 58, 237));
        JbtnAgregarCancionesFavoritas.setForeground(new java.awt.Color(255, 255, 255));
        JbtnAgregarCancionesFavoritas.setText("♥ Agregar Favoritos");

        javax.swing.GroupLayout JpnlCancionesMenuPrincipalLayout = new javax.swing.GroupLayout(JpnlCancionesMenuPrincipal);
        JpnlCancionesMenuPrincipal.setLayout(JpnlCancionesMenuPrincipalLayout);
        JpnlCancionesMenuPrincipalLayout.setHorizontalGroup(
            JpnlCancionesMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlCancionesMenuPrincipalLayout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(JpnlCancionesMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(JpnlCancionesMenuPrincipalLayout.createSequentialGroup()
                        .addGroup(JpnlCancionesMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JlblTxtCancionesMenuPrincipal)
                            .addComponent(JlblTituloCancionesMenuPrincipal))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlCancionesMenuPrincipalLayout.createSequentialGroup()
                        .addGroup(JpnlCancionesMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(JpnlCancionesMenuPrincipalLayout.createSequentialGroup()
                                .addGap(8, 8, 8)
                                .addComponent(JlblTxxCancionesMenuPrincipal)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(JlblTotalCancionesMenuPrincipal)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(JbtnAgregarCancionesFavoritas))
                            .addComponent(JscrllpCancionesMenuPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, 885, Short.MAX_VALUE)
                            .addGroup(JpnlCancionesMenuPrincipalLayout.createSequentialGroup()
                                .addComponent(JtxtBuscadorCancionesMenuPrincipal)
                                .addGap(18, 18, 18)
                                .addComponent(JcmbxFiltroCancionesMenuPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(37, 37, 37)
                                .addComponent(JbtnFiltrarCancionesMenuPrincipal)))
                        .addGap(49, 49, 49))))
        );
        JpnlCancionesMenuPrincipalLayout.setVerticalGroup(
            JpnlCancionesMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlCancionesMenuPrincipalLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(JlblTituloCancionesMenuPrincipal)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(JlblTxtCancionesMenuPrincipal)
                .addGap(27, 27, 27)
                .addGroup(JpnlCancionesMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(JtxtBuscadorCancionesMenuPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JcmbxFiltroCancionesMenuPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JbtnFiltrarCancionesMenuPrincipal))
                .addGap(9, 9, 9)
                .addComponent(JscrllpCancionesMenuPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, 1183, Short.MAX_VALUE)
                .addGap(26, 26, 26)
                .addGroup(JpnlCancionesMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(JlblTxxCancionesMenuPrincipal)
                    .addComponent(JlblTotalCancionesMenuPrincipal)
                    .addComponent(JbtnAgregarCancionesFavoritas))
                .addGap(24, 24, 24))
        );

        JpnlContenido.add(JpnlCancionesMenuPrincipal, "canciones");

        JpnlArtistasMenuPrincipal.setBackground(new java.awt.Color(24, 24, 27));
        JpnlArtistasMenuPrincipal.setPreferredSize(new java.awt.Dimension(850, 588));

        JlblTituloCancionesMenuPrincipal1.setFont(new java.awt.Font("Segoe UI", 1, 38));
        JlblTituloCancionesMenuPrincipal1.setForeground(new java.awt.Color(255, 255, 255));
        JlblTituloCancionesMenuPrincipal1.setText("Artistas");

        JlblTxtCancionesMenuPrincipal1.setForeground(new java.awt.Color(161, 161, 170));
        JlblTxtCancionesMenuPrincipal1.setText("Explora artistas y bandas en tu biblioteca musical");

        JtxtBuscadorArtistaMenuPrincipal.setBackground(new java.awt.Color(39, 39, 47));
        JtxtBuscadorArtistaMenuPrincipal.addActionListener(this::JtxtBuscadorArtistaMenuPrincipalActionPerformed);

        JcmbxGeneroArtistaMenuPrincipal.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        JcmbxGeneroArtistaMenuPrincipal.addActionListener(this::JcmbxGeneroArtistaMenuPrincipalActionPerformed);

        JcmbxTipoArtistaMenuPrincipal.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        JbtnFiltrarArtistasMenuPrincipal.setBackground(new java.awt.Color(124, 58, 237));
        JbtnFiltrarArtistasMenuPrincipal.setForeground(new java.awt.Color(255, 255, 255));
        JbtnFiltrarArtistasMenuPrincipal.setText("Filtrar");
        JbtnFiltrarArtistasMenuPrincipal.addActionListener(this::JbtnFiltrarArtistasMenuPrincipalActionPerformed);

        JtblArtistasMenuPrincipal.setAutoCreateRowSorter(true);
        JtblArtistasMenuPrincipal.setBackground(new java.awt.Color(39, 39, 47));
        JtblArtistasMenuPrincipal.setForeground(new java.awt.Color(255, 255, 255));
        JtblArtistasMenuPrincipal.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"1", null, "A", "A", "A", null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "#", "Portada", "Album", "Artista", "Genero", "Lanzamiento"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        JtblArtistasMenuPrincipal.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        JtblArtistasMenuPrincipal.setGridColor(new java.awt.Color(73, 73, 80));
        JtblArtistasMenuPrincipal.setRowHeight(65);
        JtblArtistasMenuPrincipal.setSelectionBackground(new java.awt.Color(69, 50, 83));
        JtblArtistasMenuPrincipal.setSelectionForeground(new java.awt.Color(255, 255, 255));
        JtblArtistasMenuPrincipal.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        JtblArtistasMenuPrincipal.setShowGrid(false);
        JtblArtistasMenuPrincipal.setShowHorizontalLines(true);
        JscrllpArtistasMenuPrincipal.setViewportView(JtblArtistasMenuPrincipal);

        JbtnAgregarArtistasFavoritos.setBackground(new java.awt.Color(124, 58, 237));
        JbtnAgregarArtistasFavoritos.setForeground(new java.awt.Color(255, 255, 255));
        JbtnAgregarArtistasFavoritos.setText("♥ Agregar Favoritos");

        JlblTxxArtistasMenuPrincipal1.setForeground(new java.awt.Color(255, 255, 255));
        JlblTxxArtistasMenuPrincipal1.setText("Total:");

        JlblTotalArtistasMenuPrincipal1.setForeground(new java.awt.Color(124, 58, 237));
        JlblTotalArtistasMenuPrincipal1.setText("0");

        JbtnVerDetallesArtistas.setBackground(new java.awt.Color(124, 58, 237));
        JbtnVerDetallesArtistas.setForeground(new java.awt.Color(255, 255, 255));
        JbtnVerDetallesArtistas.setText("Ver Detalles");
        JbtnVerDetallesArtistas.addActionListener(this::JbtnVerDetallesArtistasActionPerformed);

        javax.swing.GroupLayout JpnlArtistasMenuPrincipalLayout = new javax.swing.GroupLayout(JpnlArtistasMenuPrincipal);
        JpnlArtistasMenuPrincipal.setLayout(JpnlArtistasMenuPrincipalLayout);
        JpnlArtistasMenuPrincipalLayout.setHorizontalGroup(
            JpnlArtistasMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlArtistasMenuPrincipalLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(JpnlArtistasMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JscrllpArtistasMenuPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, 940, Short.MAX_VALUE)
                    .addGroup(JpnlArtistasMenuPrincipalLayout.createSequentialGroup()
                        .addComponent(JtxtBuscadorArtistaMenuPrincipal)
                        .addGap(18, 18, 18)
                        .addComponent(JcmbxGeneroArtistaMenuPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(JcmbxTipoArtistaMenuPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(JbtnFiltrarArtistasMenuPrincipal))
                    .addComponent(JlblTxtCancionesMenuPrincipal1)
                    .addComponent(JlblTituloCancionesMenuPrincipal1))
                .addGap(15, 15, 15))
            .addGroup(JpnlArtistasMenuPrincipalLayout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addComponent(JlblTxxArtistasMenuPrincipal1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblTotalArtistasMenuPrincipal1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(JbtnVerDetallesArtistas)
                .addGap(18, 18, 18)
                .addComponent(JbtnAgregarArtistasFavoritos)
                .addGap(17, 17, 17))
        );
        JpnlArtistasMenuPrincipalLayout.setVerticalGroup(
            JpnlArtistasMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlArtistasMenuPrincipalLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(JlblTituloCancionesMenuPrincipal1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblTxtCancionesMenuPrincipal1)
                .addGap(40, 40, 40)
                .addGroup(JpnlArtistasMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(JtxtBuscadorArtistaMenuPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JcmbxGeneroArtistaMenuPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JcmbxTipoArtistaMenuPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JbtnFiltrarArtistasMenuPrincipal))
                .addGap(34, 34, 34)
                .addComponent(JscrllpArtistasMenuPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(JpnlArtistasMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(JlblTotalArtistasMenuPrincipal1)
                    .addComponent(JlblTxxArtistasMenuPrincipal1)
                    .addComponent(JbtnAgregarArtistasFavoritos)
                    .addComponent(JbtnVerDetallesArtistas))
                .addGap(8, 8, 8))
        );

        JpnlContenido.add(JpnlArtistasMenuPrincipal, "artistas");

        JpanlAlbumsMenuPrincipal.setBackground(new java.awt.Color(24, 24, 27));

        JtblAlbums.setAutoCreateRowSorter(true);
        JtblAlbums.setBackground(new java.awt.Color(39, 39, 47));
        JtblAlbums.setForeground(new java.awt.Color(255, 255, 255));
        JtblAlbums.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"1", "A", "A", "A", "A"},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "#", "Album", "Artista", "Genero", "Lanzamiento"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        JtblAlbums.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        JtblAlbums.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        JtblAlbums.setGridColor(new java.awt.Color(73, 73, 80));
        JtblAlbums.setRowHeight(40);
        JtblAlbums.setSelectionBackground(new java.awt.Color(69, 50, 83));
        JtblAlbums.setSelectionForeground(new java.awt.Color(255, 255, 255));
        JtblAlbums.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        JtblAlbums.setShowGrid(false);
        JtblAlbums.setShowHorizontalLines(true);
        JscrllpCancionesMenuPrincipal1.setViewportView(JtblAlbums);

        JlblTituloAlbumsMenuPrincipal.setFont(new java.awt.Font("Segoe UI", 1, 38));
        JlblTituloAlbumsMenuPrincipal.setForeground(new java.awt.Color(255, 255, 255));
        JlblTituloAlbumsMenuPrincipal.setText("Albums");

        JtxtBuscadorAlbumsMenuPrincipal.setBackground(new java.awt.Color(39, 39, 47));
        JtxtBuscadorAlbumsMenuPrincipal.addActionListener(this::JtxtBuscadorAlbumsMenuPrincipalActionPerformed);

        JcmbxFiltroAlbumsMenuPrincipal.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        JcmbxFiltroAlbumsMenuPrincipal.addActionListener(this::JcmbxFiltroAlbumsMenuPrincipalActionPerformed);

        JbtnFiltrarAlbumsMenuPrincipal.setBackground(new java.awt.Color(124, 58, 237));
        JbtnFiltrarAlbumsMenuPrincipal.setForeground(new java.awt.Color(255, 255, 255));
        JbtnFiltrarAlbumsMenuPrincipal.setText("Filtrar");
        JbtnFiltrarAlbumsMenuPrincipal.addActionListener(this::JbtnFiltrarAlbumsMenuPrincipalActionPerformed);

        jftxfFiltrarFechaAlbumsMenuPrincipal.setText("Fecha");

        JlblTxtAlbumsMenuPrincipal2.setForeground(new java.awt.Color(161, 161, 170));
        JlblTxtAlbumsMenuPrincipal2.setText("Explora los albums en tu biblioteca musical");

        JlblTxxAlbumsMenuPrincipal.setForeground(new java.awt.Color(255, 255, 255));
        JlblTxxAlbumsMenuPrincipal.setText("Total:");

        JlblTotalAlbumsMenuPrincipal.setForeground(new java.awt.Color(124, 58, 237));
        JlblTotalAlbumsMenuPrincipal.setText("0");

        JbtnVerDetallesAlbums.setBackground(new java.awt.Color(124, 58, 237));
        JbtnVerDetallesAlbums.setForeground(new java.awt.Color(255, 255, 255));
        JbtnVerDetallesAlbums.setText("Ver Detalles");
        JbtnVerDetallesAlbums.addActionListener(this::JbtnVerDetallesAlbumsActionPerformed);

        JbtnAgregarAlbumsFavoritos.setBackground(new java.awt.Color(124, 58, 237));
        JbtnAgregarAlbumsFavoritos.setForeground(new java.awt.Color(255, 255, 255));
        JbtnAgregarAlbumsFavoritos.setText("♥ Agregar Favoritos");

        javax.swing.GroupLayout JpanlAlbumsMenuPrincipalLayout = new javax.swing.GroupLayout(JpanlAlbumsMenuPrincipal);
        JpanlAlbumsMenuPrincipal.setLayout(JpanlAlbumsMenuPrincipalLayout);
        JpanlAlbumsMenuPrincipalLayout.setHorizontalGroup(
            JpanlAlbumsMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpanlAlbumsMenuPrincipalLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(JpanlAlbumsMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(JpanlAlbumsMenuPrincipalLayout.createSequentialGroup()
                        .addComponent(JscrllpCancionesMenuPrincipal1, javax.swing.GroupLayout.DEFAULT_SIZE, 909, Short.MAX_VALUE)
                        .addGap(31, 31, 31))
                    .addGroup(JpanlAlbumsMenuPrincipalLayout.createSequentialGroup()
                        .addGroup(JpanlAlbumsMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JlblTituloAlbumsMenuPrincipal)
                            .addGroup(JpanlAlbumsMenuPrincipalLayout.createSequentialGroup()
                                .addComponent(JtxtBuscadorAlbumsMenuPrincipal)
                                .addGap(24, 24, 24)
                                .addComponent(JcmbxFiltroAlbumsMenuPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jftxfFiltrarFechaAlbumsMenuPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(12, 12, 12)
                                .addComponent(JbtnFiltrarAlbumsMenuPrincipal))
                            .addComponent(JlblTxtAlbumsMenuPrincipal2))
                        .addGap(13, 13, 13))
                    .addGroup(JpanlAlbumsMenuPrincipalLayout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(JlblTxxAlbumsMenuPrincipal)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(JlblTotalAlbumsMenuPrincipal)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(JbtnVerDetallesAlbums)
                        .addGap(18, 18, 18)
                        .addComponent(JbtnAgregarAlbumsFavoritos)
                        .addContainerGap())))
        );
        JpanlAlbumsMenuPrincipalLayout.setVerticalGroup(
            JpanlAlbumsMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpanlAlbumsMenuPrincipalLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(JlblTituloAlbumsMenuPrincipal)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblTxtAlbumsMenuPrincipal2)
                .addGap(18, 18, 18)
                .addGroup(JpanlAlbumsMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(JtxtBuscadorAlbumsMenuPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JcmbxFiltroAlbumsMenuPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JbtnFiltrarAlbumsMenuPrincipal)
                    .addComponent(jftxfFiltrarFechaAlbumsMenuPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32)
                .addComponent(JscrllpCancionesMenuPrincipal1, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(66, 66, 66)
                .addGroup(JpanlAlbumsMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(JlblTotalAlbumsMenuPrincipal)
                    .addComponent(JlblTxxAlbumsMenuPrincipal)
                    .addComponent(JbtnAgregarAlbumsFavoritos)
                    .addComponent(JbtnVerDetallesAlbums))
                .addGap(17, 17, 17))
        );

        JpnlContenido.add(JpanlAlbumsMenuPrincipal, "albums");

        JpnlFavoritosMenuPrincipal.setBackground(new java.awt.Color(24, 24, 27));

        JlblTitutloFavoritosMenuPrincipal.setFont(new java.awt.Font("Segoe UI", 1, 38));
        JlblTitutloFavoritosMenuPrincipal.setForeground(new java.awt.Color(255, 255, 255));
        JlblTitutloFavoritosMenuPrincipal.setText("Mis Favoritos ♥");

        JlblTextoFavoritosMenuPrincipal.setForeground(new java.awt.Color(161, 161, 170));
        JlblTextoFavoritosMenuPrincipal.setText("Consulta y administras tus favoritos");

        jPanel10.setBackground(new java.awt.Color(24, 24, 27));
        jPanel10.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 20, 10));

        JpnlAlbumsFavoritos.setBackground(new java.awt.Color(39, 39, 47));

        JlblTextoAlbumsFavoritos.setFont(new java.awt.Font("Segoe UI", 1, 14));
        JlblTextoAlbumsFavoritos.setForeground(new java.awt.Color(255, 255, 255));
        JlblTextoAlbumsFavoritos.setText("Albums");

        jLabel45.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/albums.png")));

        JlblTotalAlbumsFavoritos.setForeground(new java.awt.Color(124, 58, 237));
        JlblTotalAlbumsFavoritos.setText("0");

        javax.swing.GroupLayout JpnlAlbumsFavoritosLayout = new javax.swing.GroupLayout(JpnlAlbumsFavoritos);
        JpnlAlbumsFavoritos.setLayout(JpnlAlbumsFavoritosLayout);
        JpnlAlbumsFavoritosLayout.setHorizontalGroup(
            JpnlAlbumsFavoritosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlAlbumsFavoritosLayout.createSequentialGroup()
                .addGap(71, 71, 71)
                .addGroup(JpnlAlbumsFavoritosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel45)
                    .addComponent(JlblTextoAlbumsFavoritos)
                    .addGroup(JpnlAlbumsFavoritosLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(JlblTotalAlbumsFavoritos)))
                .addContainerGap(75, Short.MAX_VALUE))
        );
        JpnlAlbumsFavoritosLayout.setVerticalGroup(
            JpnlAlbumsFavoritosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlAlbumsFavoritosLayout.createSequentialGroup()
                .addContainerGap(26, Short.MAX_VALUE)
                .addComponent(jLabel45)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblTextoAlbumsFavoritos)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblTotalAlbumsFavoritos)
                .addGap(13, 13, 13))
        );

        jPanel10.add(JpnlAlbumsFavoritos);

        JpnlCancionesFavoritos.setBackground(new java.awt.Color(39, 39, 47));

        JlblTextoCancionesFavoritos.setFont(new java.awt.Font("Segoe UI", 1, 14));
        JlblTextoCancionesFavoritos.setForeground(new java.awt.Color(255, 255, 255));
        JlblTextoCancionesFavoritos.setText("Canciones");

        jLabel46.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/canciones.png")));

        JlblTotalCancionesFavoritas.setForeground(new java.awt.Color(124, 58, 237));
        JlblTotalCancionesFavoritas.setText("0");

        javax.swing.GroupLayout JpnlCancionesFavoritosLayout = new javax.swing.GroupLayout(JpnlCancionesFavoritos);
        JpnlCancionesFavoritos.setLayout(JpnlCancionesFavoritosLayout);
        JpnlCancionesFavoritosLayout.setHorizontalGroup(
            JpnlCancionesFavoritosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlCancionesFavoritosLayout.createSequentialGroup()
                .addGroup(JpnlCancionesFavoritosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(JpnlCancionesFavoritosLayout.createSequentialGroup()
                        .addGap(72, 72, 72)
                        .addComponent(jLabel46))
                    .addGroup(JpnlCancionesFavoritosLayout.createSequentialGroup()
                        .addGap(62, 62, 62)
                        .addComponent(JlblTextoCancionesFavoritos))
                    .addGroup(JpnlCancionesFavoritosLayout.createSequentialGroup()
                        .addGap(90, 90, 90)
                        .addComponent(JlblTotalCancionesFavoritas)))
                .addContainerGap(68, Short.MAX_VALUE))
        );
        JpnlCancionesFavoritosLayout.setVerticalGroup(
            JpnlCancionesFavoritosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlCancionesFavoritosLayout.createSequentialGroup()
                .addContainerGap(23, Short.MAX_VALUE)
                .addComponent(jLabel46)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblTextoCancionesFavoritos)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblTotalCancionesFavoritas)
                .addGap(16, 16, 16))
        );

        jPanel10.add(JpnlCancionesFavoritos);

        JpnlArtistasFavoritos.setBackground(new java.awt.Color(39, 39, 47));

        JlblInicioTextoArtistaFavoritos.setFont(new java.awt.Font("Segoe UI", 1, 14));
        JlblInicioTextoArtistaFavoritos.setForeground(new java.awt.Color(255, 255, 255));
        JlblInicioTextoArtistaFavoritos.setText("Artistas");

        jLabel47.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/artistas.png")));

        JlblTotalArtistasFavoritos.setForeground(new java.awt.Color(124, 58, 237));
        JlblTotalArtistasFavoritos.setText("0");

        javax.swing.GroupLayout JpnlArtistasFavoritosLayout = new javax.swing.GroupLayout(JpnlArtistasFavoritos);
        JpnlArtistasFavoritos.setLayout(JpnlArtistasFavoritosLayout);
        JpnlArtistasFavoritosLayout.setHorizontalGroup(
            JpnlArtistasFavoritosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlArtistasFavoritosLayout.createSequentialGroup()
                .addGroup(JpnlArtistasFavoritosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(JpnlArtistasFavoritosLayout.createSequentialGroup()
                        .addGap(72, 72, 72)
                        .addGroup(JpnlArtistasFavoritosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(JlblInicioTextoArtistaFavoritos)
                            .addComponent(jLabel47)))
                    .addGroup(JpnlArtistasFavoritosLayout.createSequentialGroup()
                        .addGap(93, 93, 93)
                        .addComponent(JlblTotalArtistasFavoritos)))
                .addContainerGap(75, Short.MAX_VALUE))
        );
        JpnlArtistasFavoritosLayout.setVerticalGroup(
            JpnlArtistasFavoritosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlArtistasFavoritosLayout.createSequentialGroup()
                .addContainerGap(26, Short.MAX_VALUE)
                .addComponent(jLabel47)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblInicioTextoArtistaFavoritos)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblTotalArtistasFavoritos)
                .addGap(13, 13, 13))
        );

        jPanel10.add(JpnlArtistasFavoritos);

        JcmbxTiposFavorito.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        JcmbxTiposFavorito.addActionListener(this::JcmbxTiposFavoritoActionPerformed);

        JcmbxGeneroFavorito.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        JcmbxGeneroFavorito.addActionListener(this::JcmbxGeneroFavoritoActionPerformed);

        JtxtfPeriodoFavorito.setText("jFormattedTextField1");
        JtxtfPeriodoFavorito.addActionListener(this::JtxtfPeriodoFavoritoActionPerformed);

        JbtnFiltrarFavoritos.setBackground(new java.awt.Color(124, 58, 237));
        JbtnFiltrarFavoritos.setForeground(new java.awt.Color(255, 255, 255));
        JbtnFiltrarFavoritos.setText("Filtrar");
        JbtnFiltrarFavoritos.addActionListener(this::JbtnFiltrarFavoritosActionPerformed);

        JtblFavoritosMenuPrincipal.setAutoCreateRowSorter(true);
        JtblFavoritosMenuPrincipal.setBackground(new java.awt.Color(39, 39, 47));
        JtblFavoritosMenuPrincipal.setForeground(new java.awt.Color(255, 255, 255));
        JtblFavoritosMenuPrincipal.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"1", "A", "A", "A", "A"},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "#", "Nombre", "Tipo", "Genero", "Fecha Agregado"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        JtblFavoritosMenuPrincipal.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        JtblFavoritosMenuPrincipal.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        JtblFavoritosMenuPrincipal.setGridColor(new java.awt.Color(73, 73, 80));
        JtblFavoritosMenuPrincipal.setRowHeight(40);
        JtblFavoritosMenuPrincipal.setSelectionBackground(new java.awt.Color(69, 50, 83));
        JtblFavoritosMenuPrincipal.setSelectionForeground(new java.awt.Color(255, 255, 255));
        JtblFavoritosMenuPrincipal.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        JtblFavoritosMenuPrincipal.setShowGrid(true);
        JtblFavoritosMenuPrincipal.setShowHorizontalLines(true);
        JscrllpFavoritoMenuPrincipal.setViewportView(JtblFavoritosMenuPrincipal);

        JbtnQuitarDFavoritosFavorito.setBackground(new java.awt.Color(207, 51, 51));
        JbtnQuitarDFavoritosFavorito.setForeground(new java.awt.Color(255, 255, 255));
        JbtnQuitarDFavoritosFavorito.setText("Quitar de Favoritos");

        JbtnVerDetallesFavorito.setBackground(new java.awt.Color(124, 58, 237));
        JbtnVerDetallesFavorito.setForeground(new java.awt.Color(255, 255, 255));
        JbtnVerDetallesFavorito.setText("Ver Detalles");
        JbtnVerDetallesFavorito.addActionListener(this::JbtnVerDetallesFavoritoActionPerformed);

        JlblTotalFavoritosFavorito.setForeground(new java.awt.Color(255, 255, 255));
        JlblTotalFavoritosFavorito.setText("Total:");

        jLabel48.setForeground(new java.awt.Color(124, 58, 237));
        jLabel48.setText("0");

        javax.swing.GroupLayout JpnlFavoritosMenuPrincipalLayout = new javax.swing.GroupLayout(JpnlFavoritosMenuPrincipal);
        JpnlFavoritosMenuPrincipal.setLayout(JpnlFavoritosMenuPrincipalLayout);
        JpnlFavoritosMenuPrincipalLayout.setHorizontalGroup(
            JpnlFavoritosMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlFavoritosMenuPrincipalLayout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(JlblTotalFavoritosFavorito)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel48)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(JbtnVerDetallesFavorito)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(JbtnQuitarDFavoritosFavorito)
                .addGap(31, 31, 31))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlFavoritosMenuPrincipalLayout.createSequentialGroup()
                .addGroup(JpnlFavoritosMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, JpnlFavoritosMenuPrincipalLayout.createSequentialGroup()
                        .addGap(392, 392, 392)
                        .addComponent(JcmbxTiposFavorito, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(JcmbxGeneroFavorito, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(JtxtfPeriodoFavorito, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(JbtnFiltrarFavoritos)
                        .addGap(0, 84, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, JpnlFavoritosMenuPrincipalLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(JpnlFavoritosMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel10, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(JscrllpFavoritoMenuPrincipal)
                            .addGroup(JpnlFavoritosMenuPrincipalLayout.createSequentialGroup()
                                .addGroup(JpnlFavoritosMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(JlblTextoFavoritosMenuPrincipal)
                                    .addComponent(JlblTitutloFavoritosMenuPrincipal))
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addGap(20, 20, 20))
        );
        JpnlFavoritosMenuPrincipalLayout.setVerticalGroup(
            JpnlFavoritosMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlFavoritosMenuPrincipalLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(JlblTitutloFavoritosMenuPrincipal)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblTextoFavoritosMenuPrincipal)
                .addGap(38, 38, 38)
                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(JpnlFavoritosMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(JcmbxTiposFavorito, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JcmbxGeneroFavorito, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JtxtfPeriodoFavorito, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JbtnFiltrarFavoritos))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(JscrllpFavoritoMenuPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, 975, Short.MAX_VALUE)
                .addGap(52, 52, 52)
                .addGroup(JpnlFavoritosMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(JbtnQuitarDFavoritosFavorito)
                    .addComponent(JbtnVerDetallesFavorito)
                    .addComponent(JlblTotalFavoritosFavorito)
                    .addComponent(jLabel48))
                .addGap(17, 17, 17))
        );

        JpnlContenido.add(JpnlFavoritosMenuPrincipal, "favoritos");

        JScrllpMiPerfilMenuPrincipal.setBackground(new java.awt.Color(24, 24, 27));
        JScrllpMiPerfilMenuPrincipal.setBorder(null);
        JScrllpMiPerfilMenuPrincipal.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        JpnlPerfilMenuPrincipal.setBackground(new java.awt.Color(24, 24, 27));

        JlblTitutloFavoritosMenuPrincipal1.setFont(new java.awt.Font("Segoe UI", 1, 38));
        JlblTitutloFavoritosMenuPrincipal1.setForeground(new java.awt.Color(255, 255, 255));
        JlblTitutloFavoritosMenuPrincipal1.setText("Mi Perfil");

        JlblTextoFavoritosMenuPrincipal1.setForeground(new java.awt.Color(161, 161, 170));
        JlblTextoFavoritosMenuPrincipal1.setText("Consulta y administras tu perfil");

        JlblBibliotecaMiPerfil.setFont(new java.awt.Font("Segoe UI", 1, 18));
        JlblBibliotecaMiPerfil.setForeground(new java.awt.Color(255, 255, 255));
        JlblBibliotecaMiPerfil.setText("Biblioteca");

        JpnaleContenedorBilbiotecaMiPerfil.setBackground(new java.awt.Color(24, 24, 27));
        JpnaleContenedorBilbiotecaMiPerfil.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 20, 10));

        JpnlAlbumsFavoritos1.setBackground(new java.awt.Color(39, 39, 47));

        JlblTextoAlbumsFavoritos1.setFont(new java.awt.Font("Segoe UI", 1, 14));
        JlblTextoAlbumsFavoritos1.setForeground(new java.awt.Color(255, 255, 255));
        JlblTextoAlbumsFavoritos1.setText("Mis Favoritos");

        jLabel49.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/favoritos.png")));

        JbtnConsultarFavoritosMiPerfil.setBackground(new java.awt.Color(124, 58, 237));
        JbtnConsultarFavoritosMiPerfil.setForeground(new java.awt.Color(255, 255, 255));
        JbtnConsultarFavoritosMiPerfil.setText("Consultar");
        JbtnConsultarFavoritosMiPerfil.addActionListener(this::JbtnConsultarFavoritosMiPerfilActionPerformed);

        javax.swing.GroupLayout JpnlAlbumsFavoritos1Layout = new javax.swing.GroupLayout(JpnlAlbumsFavoritos1);
        JpnlAlbumsFavoritos1.setLayout(JpnlAlbumsFavoritos1Layout);
        JpnlAlbumsFavoritos1Layout.setHorizontalGroup(
            JpnlAlbumsFavoritos1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlAlbumsFavoritos1Layout.createSequentialGroup()
                .addGroup(JpnlAlbumsFavoritos1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(JpnlAlbumsFavoritos1Layout.createSequentialGroup()
                        .addGap(71, 71, 71)
                        .addComponent(jLabel49))
                    .addGroup(JpnlAlbumsFavoritos1Layout.createSequentialGroup()
                        .addGap(57, 57, 57)
                        .addGroup(JpnlAlbumsFavoritos1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JbtnConsultarFavoritosMiPerfil)
                            .addComponent(JlblTextoAlbumsFavoritos1))))
                .addContainerGap(57, Short.MAX_VALUE))
        );
        JpnlAlbumsFavoritos1Layout.setVerticalGroup(
            JpnlAlbumsFavoritos1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlAlbumsFavoritos1Layout.createSequentialGroup()
                .addContainerGap(26, Short.MAX_VALUE)
                .addComponent(jLabel49)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblTextoAlbumsFavoritos1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JbtnConsultarFavoritosMiPerfil)
                .addContainerGap())
        );

        JpnaleContenedorBilbiotecaMiPerfil.add(JpnlAlbumsFavoritos1);

        JpnlCancionesFavoritos1.setBackground(new java.awt.Color(39, 39, 47));

        JlblTextoCancionesFavoritos1.setFont(new java.awt.Font("Segoe UI", 1, 14));
        JlblTextoCancionesFavoritos1.setForeground(new java.awt.Color(255, 255, 255));
        JlblTextoCancionesFavoritos1.setText("Generos Restringidos");

        jLabel50.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/generos_restringidos.png")));

        JbtnConsultarGenerosRestrigidosMiPerfil.setBackground(new java.awt.Color(124, 58, 237));
        JbtnConsultarGenerosRestrigidosMiPerfil.setForeground(new java.awt.Color(255, 255, 255));
        JbtnConsultarGenerosRestrigidosMiPerfil.setText("Consultar");
        JbtnConsultarGenerosRestrigidosMiPerfil.addActionListener(this::JbtnConsultarGenerosRestrigidosMiPerfilActionPerformed);

        javax.swing.GroupLayout JpnlCancionesFavoritos1Layout = new javax.swing.GroupLayout(JpnlCancionesFavoritos1);
        JpnlCancionesFavoritos1.setLayout(JpnlCancionesFavoritos1Layout);
        JpnlCancionesFavoritos1Layout.setHorizontalGroup(
            JpnlCancionesFavoritos1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlCancionesFavoritos1Layout.createSequentialGroup()
                .addGap(0, 36, Short.MAX_VALUE)
                .addComponent(JlblTextoCancionesFavoritos1)
                .addGap(34, 34, 34))
            .addGroup(JpnlCancionesFavoritos1Layout.createSequentialGroup()
                .addGroup(JpnlCancionesFavoritos1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(JpnlCancionesFavoritos1Layout.createSequentialGroup()
                        .addGap(72, 72, 72)
                        .addComponent(jLabel50))
                    .addGroup(JpnlCancionesFavoritos1Layout.createSequentialGroup()
                        .addGap(61, 61, 61)
                        .addComponent(JbtnConsultarGenerosRestrigidosMiPerfil)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        JpnlCancionesFavoritos1Layout.setVerticalGroup(
            JpnlCancionesFavoritos1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlCancionesFavoritos1Layout.createSequentialGroup()
                .addContainerGap(23, Short.MAX_VALUE)
                .addComponent(jLabel50)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblTextoCancionesFavoritos1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JbtnConsultarGenerosRestrigidosMiPerfil)
                .addGap(9, 9, 9))
        );

        JpnaleContenedorBilbiotecaMiPerfil.add(JpnlCancionesFavoritos1);

        JpnlContenedorInformacionMiPerfil.setBackground(new java.awt.Color(24, 24, 27));
        JpnlContenedorInformacionMiPerfil.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 20, 10));

        JpnlDescripciondeMiPerfil.setBackground(new java.awt.Color(39, 39, 47));

        JlblFotoPerfilMiPerfil.setText("Imagen");

        JlblNombrePerfilMiPerfil.setFont(new java.awt.Font("Segoe UI", 1, 18));
        JlblNombrePerfilMiPerfil.setForeground(new java.awt.Color(255, 255, 255));
        JlblNombrePerfilMiPerfil.setText("Nombre del Perfil");

        JlblCorreoPerfilMiPerfil.setForeground(new java.awt.Color(255, 255, 255));
        JlblCorreoPerfilMiPerfil.setText("Correo");

        JbtnEditarPerfilMiPerfil.setBackground(new java.awt.Color(124, 58, 237));
        JbtnEditarPerfilMiPerfil.setForeground(new java.awt.Color(255, 255, 255));
        JbtnEditarPerfilMiPerfil.setText("Editar Perfil");
        JbtnEditarPerfilMiPerfil.addActionListener(this::JbtnEditarPerfilMiPerfilActionPerformed);

        JlblTxInformacionCuentaMiPerfil.setFont(new java.awt.Font("Segoe UI", 1, 14));
        JlblTxInformacionCuentaMiPerfil.setForeground(new java.awt.Color(255, 255, 255));
        JlblTxInformacionCuentaMiPerfil.setText("Informacion de la cuenta");

        JlblNombreUsuarioMiPerfil.setForeground(new java.awt.Color(161, 161, 170));
        JlblNombreUsuarioMiPerfil.setText("Nombre de Usuario:");

        JtxtfNombreUsuarioMiPerfil.setBackground(new java.awt.Color(48, 48, 55));
        JtxtfNombreUsuarioMiPerfil.addActionListener(this::JtxtfNombreUsuarioMiPerfilActionPerformed);

        JlblCorreoUsuarioMiPerfil.setForeground(new java.awt.Color(161, 161, 170));
        JlblCorreoUsuarioMiPerfil.setText("Correo:");

        JtxtfCorreoMiPerfil.setBackground(new java.awt.Color(48, 48, 55));

        JlblContraseñaMiPerifil.setForeground(new java.awt.Color(161, 161, 170));
        JlblContraseñaMiPerifil.setText("Contraseña:");

        JpswfContraseñaMiPerfil.setBackground(new java.awt.Color(48, 48, 55));
        JpswfContraseñaMiPerfil.setText("jPasswordField1");

        javax.swing.GroupLayout JpnlDescripciondeMiPerfilLayout = new javax.swing.GroupLayout(JpnlDescripciondeMiPerfil);
        JpnlDescripciondeMiPerfil.setLayout(JpnlDescripciondeMiPerfilLayout);
        JpnlDescripciondeMiPerfilLayout.setHorizontalGroup(
            JpnlDescripciondeMiPerfilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlDescripciondeMiPerfilLayout.createSequentialGroup()
                .addGroup(JpnlDescripciondeMiPerfilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(JpnlDescripciondeMiPerfilLayout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addComponent(JlblFotoPerfilMiPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(44, 44, 44)
                        .addGroup(JpnlDescripciondeMiPerfilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JbtnEditarPerfilMiPerfil)
                            .addComponent(JlblCorreoPerfilMiPerfil)
                            .addComponent(JlblNombrePerfilMiPerfil)))
                    .addGroup(JpnlDescripciondeMiPerfilLayout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(JpnlDescripciondeMiPerfilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JlblTxInformacionCuentaMiPerfil)
                            .addComponent(JlblNombreUsuarioMiPerfil)
                            .addComponent(JlblCorreoUsuarioMiPerfil)
                            .addComponent(JlblContraseñaMiPerifil)
                            .addGroup(JpnlDescripciondeMiPerfilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(JpswfContraseñaMiPerfil, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 320, Short.MAX_VALUE)
                                .addComponent(JtxtfCorreoMiPerfil, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(JtxtfNombreUsuarioMiPerfil, javax.swing.GroupLayout.Alignment.LEADING))
                            .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 360, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(21, Short.MAX_VALUE))
        );
        JpnlDescripciondeMiPerfilLayout.setVerticalGroup(
            JpnlDescripciondeMiPerfilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlDescripciondeMiPerfilLayout.createSequentialGroup()
                .addGap(47, 47, 47)
                .addComponent(JlblNombrePerfilMiPerfil)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(JpnlDescripciondeMiPerfilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(JlblCorreoPerfilMiPerfil)
                    .addComponent(JlblFotoPerfilMiPerfil, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JbtnEditarPerfilMiPerfil)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblTxInformacionCuentaMiPerfil)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblNombreUsuarioMiPerfil)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JtxtfNombreUsuarioMiPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblCorreoUsuarioMiPerfil)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JtxtfCorreoMiPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(JlblContraseñaMiPerifil)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JpswfContraseñaMiPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        JpnlContenedorInformacionMiPerfil.add(JpnlDescripciondeMiPerfil);

        javax.swing.GroupLayout JpnlPerfilMenuPrincipalLayout = new javax.swing.GroupLayout(JpnlPerfilMenuPrincipal);
        JpnlPerfilMenuPrincipal.setLayout(JpnlPerfilMenuPrincipalLayout);
        JpnlPerfilMenuPrincipalLayout.setHorizontalGroup(
            JpnlPerfilMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlPerfilMenuPrincipalLayout.createSequentialGroup()
                .addGroup(JpnlPerfilMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JpnaleContenedorBilbiotecaMiPerfil, javax.swing.GroupLayout.DEFAULT_SIZE, 964, Short.MAX_VALUE)
                    .addGroup(JpnlPerfilMenuPrincipalLayout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(JpnlPerfilMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JlblTextoFavoritosMenuPrincipal1)
                            .addComponent(JlblTitutloFavoritosMenuPrincipal1))
                        .addGap(72, 72, 72)
                        .addComponent(JlblBibliotecaMiPerfil)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(JpnlContenedorInformacionMiPerfil, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        JpnlPerfilMenuPrincipalLayout.setVerticalGroup(
            JpnlPerfilMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlPerfilMenuPrincipalLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(JlblTitutloFavoritosMenuPrincipal1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblTextoFavoritosMenuPrincipal1)
                .addGap(47, 47, 47)
                .addComponent(JpnlContenedorInformacionMiPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, 356, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addComponent(JlblBibliotecaMiPerfil)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JpnaleContenedorBilbiotecaMiPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21))
        );

        JScrllpMiPerfilMenuPrincipal.setViewportView(JpnlPerfilMenuPrincipal);

        JpnlContenido.add(JScrllpMiPerfilMenuPrincipal, "miperfil");

        JpnlGenerosRestringidos.setBackground(new java.awt.Color(24, 24, 27));
        JpnlGenerosRestringidos.setForeground(new java.awt.Color(255, 255, 255));

        JlblTituloGenerosRestringidos.setFont(new java.awt.Font("Segoe UI", 1, 36));
        JlblTituloGenerosRestringidos.setForeground(new java.awt.Color(255, 255, 255));
        JlblTituloGenerosRestringidos.setText("Generos Restringidos");

        jLabel51.setForeground(new java.awt.Color(255, 255, 255));
        jLabel51.setText("Personaliza tus generos de la biblioteca musical.");

        jPanel18.setBackground(new java.awt.Color(39, 39, 47));

        jLabel52.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabel52.setForeground(new java.awt.Color(255, 255, 255));
        jLabel52.setText("Aviso: Los artistas, albums y canciones de los generos restringidos no apareceran en tus consultas.");
        jPanel18.add(jLabel52);

        jLabel53.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabel53.setForeground(new java.awt.Color(255, 255, 255));
        jLabel53.setText("Agregar Restriccion");

        JcmbxGenerosGeneroRestringido.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar Genero Musica", " " }));

        JbtnRestringirGeneroGenerosRestringidos.setBackground(new java.awt.Color(124, 58, 237));
        JbtnRestringirGeneroGenerosRestringidos.setForeground(new java.awt.Color(255, 255, 255));
        JbtnRestringirGeneroGenerosRestringidos.setText("Restringir Genero");
        JbtnRestringirGeneroGenerosRestringidos.addActionListener(this::JbtnRestringirGeneroGenerosRestringidosActionPerformed);

        jLabel54.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabel54.setForeground(new java.awt.Color(255, 255, 255));
        jLabel54.setText("Mis generos restringidos");

        JscrllpCancionesMenuPrincipal2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        JtblGenerosRestringidos.setAutoCreateRowSorter(true);
        JtblGenerosRestringidos.setBackground(new java.awt.Color(39, 39, 47));
        JtblGenerosRestringidos.setForeground(new java.awt.Color(255, 255, 255));
        JtblGenerosRestringidos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"1", "A", "A"},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "#", "Genero", "Estado"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        JtblGenerosRestringidos.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        JtblGenerosRestringidos.setGridColor(new java.awt.Color(73, 73, 80));
        JtblGenerosRestringidos.setRowHeight(40);
        JtblGenerosRestringidos.setSelectionBackground(new java.awt.Color(69, 50, 83));
        JtblGenerosRestringidos.setSelectionForeground(new java.awt.Color(255, 255, 255));
        JtblGenerosRestringidos.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        JtblGenerosRestringidos.setShowGrid(false);
        JtblGenerosRestringidos.setShowHorizontalLines(true);
        JscrllpCancionesMenuPrincipal2.setViewportView(JtblGenerosRestringidos);

        jLabel55.setForeground(new java.awt.Color(255, 255, 255));
        jLabel55.setText("Total:");

        JlblTotalGeneroRestringidos.setForeground(new java.awt.Color(255, 255, 255));
        JlblTotalGeneroRestringidos.setText("0");

        JbtnQuitarRestriccionGeneroRestringido.setBackground(new java.awt.Color(185, 28, 28));
        JbtnQuitarRestriccionGeneroRestringido.setForeground(new java.awt.Color(255, 255, 255));
        JbtnQuitarRestriccionGeneroRestringido.setText("Quitar Restriccion");

        javax.swing.GroupLayout JpnlGenerosRestringidosLayout = new javax.swing.GroupLayout(JpnlGenerosRestringidos);
        JpnlGenerosRestringidos.setLayout(JpnlGenerosRestringidosLayout);
        JpnlGenerosRestringidosLayout.setHorizontalGroup(
            JpnlGenerosRestringidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(JpnlGenerosRestringidosLayout.createSequentialGroup()
                .addGroup(JpnlGenerosRestringidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(JpnlGenerosRestringidosLayout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addGroup(JpnlGenerosRestringidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(JpnlGenerosRestringidosLayout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(jLabel51))
                            .addComponent(JlblTituloGenerosRestringidos)))
                    .addGroup(JpnlGenerosRestringidosLayout.createSequentialGroup()
                        .addGap(153, 153, 153)
                        .addGroup(JpnlGenerosRestringidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel53)
                            .addComponent(jLabel54)
                            .addGroup(JpnlGenerosRestringidosLayout.createSequentialGroup()
                                .addComponent(JcmbxGenerosGeneroRestringido, javax.swing.GroupLayout.PREFERRED_SIZE, 616, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(JbtnRestringirGeneroGenerosRestringidos, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlGenerosRestringidosLayout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(JpnlGenerosRestringidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(JpnlGenerosRestringidosLayout.createSequentialGroup()
                        .addComponent(jLabel55)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(JlblTotalGeneroRestringidos)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(JbtnQuitarRestriccionGeneroRestringido))
                    .addComponent(JscrllpCancionesMenuPrincipal2))
                .addGap(31, 31, 31))
        );
        JpnlGenerosRestringidosLayout.setVerticalGroup(
            JpnlGenerosRestringidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlGenerosRestringidosLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(JlblTituloGenerosRestringidos)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel51)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel18, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel53)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(JpnlGenerosRestringidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(JcmbxGenerosGeneroRestringido, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JbtnRestringirGeneroGenerosRestringidos, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel54)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(JscrllpCancionesMenuPrincipal2, javax.swing.GroupLayout.DEFAULT_SIZE, 1040, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(JpnlGenerosRestringidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel55)
                    .addComponent(JlblTotalGeneroRestringidos)
                    .addComponent(JbtnQuitarRestriccionGeneroRestringido))
                .addGap(30, 30, 30))
        );

        JpnlContenido.add(JpnlGenerosRestringidos, "generos restringidos");

        JscrlpEditarMiPerfil.setBorder(null);
        JscrlpEditarMiPerfil.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        JpnlEditarMiPerfil.setBackground(new java.awt.Color(24, 24, 27));

        JlblTitutloFavoritosMenuPrincipal2.setFont(new java.awt.Font("Segoe UI", 1, 38));
        JlblTitutloFavoritosMenuPrincipal2.setForeground(new java.awt.Color(255, 255, 255));
        JlblTitutloFavoritosMenuPrincipal2.setText("Editar Perfil");

        JlblTextoFavoritosMenuPrincipal2.setForeground(new java.awt.Color(161, 161, 170));
        JlblTextoFavoritosMenuPrincipal2.setText("Acutaliza la informacion de tu cuenta");

        jPanel19.setBackground(new java.awt.Color(24, 24, 27));
        jPanel19.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 20, 10));

        JpnlDescripciondeMiPerfil1.setBackground(new java.awt.Color(39, 39, 47));

        JlblFotoPerfilEditarMiPerfil.setText("Imagen");

        JbtnCambiarImagenEditarPerfilMiPerfil.setBackground(new java.awt.Color(124, 58, 237));
        JbtnCambiarImagenEditarPerfilMiPerfil.setForeground(new java.awt.Color(255, 255, 255));
        JbtnCambiarImagenEditarPerfilMiPerfil.setText("Cambiar Imagen");

        JlblTxInformacionCuentaMiPerfil1.setFont(new java.awt.Font("Segoe UI", 1, 14));
        JlblTxInformacionCuentaMiPerfil1.setForeground(new java.awt.Color(255, 255, 255));
        JlblTxInformacionCuentaMiPerfil1.setText("Informacion de la cuenta");

        JlblNombreUsuarioMiPerfil1.setForeground(new java.awt.Color(161, 161, 170));
        JlblNombreUsuarioMiPerfil1.setText("Nombre de Usuario:");

        JtxtfNombreUsuarioEditarMiPerfil.setBackground(new java.awt.Color(48, 48, 55));
        JtxtfNombreUsuarioEditarMiPerfil.addActionListener(this::JtxtfNombreUsuarioEditarMiPerfilActionPerformed);

        JlblCorreoUsuarioEditarMiPerfil.setForeground(new java.awt.Color(161, 161, 170));
        JlblCorreoUsuarioEditarMiPerfil.setText("Correo:");

        JtxtfCorreoEditarMiPerfil.setBackground(new java.awt.Color(48, 48, 55));

        JlblContraseñaActualEditarMiPerifil.setForeground(new java.awt.Color(161, 161, 170));
        JlblContraseñaActualEditarMiPerifil.setText("Contraseña Actual:");

        JpswfContraseñaActualEditarMiPerfil.setBackground(new java.awt.Color(48, 48, 55));
        JpswfContraseñaActualEditarMiPerfil.setText("jPasswordField1");

        JlblSubtituloEditarMiPerfil.setFont(new java.awt.Font("Segoe UI", 0, 14));
        JlblSubtituloEditarMiPerfil.setForeground(new java.awt.Color(255, 255, 255));
        JlblSubtituloEditarMiPerfil.setText("Cambiar contraseña");

        JlblAvisarEditarMiPerfil.setForeground(new java.awt.Color(161, 161, 170));
        JlblAvisarEditarMiPerfil.setText("Deja estos campos vacios si no deseas cambiarla");

        JlblContraseñaNuevaEditarMiPerifil.setForeground(new java.awt.Color(161, 161, 170));
        JlblContraseñaNuevaEditarMiPerifil.setText("Nueva Contraseña:");

        JpswfContraseñaNuevaEditarMiPerfil.setBackground(new java.awt.Color(48, 48, 55));
        JpswfContraseñaNuevaEditarMiPerfil.setText("jPasswordField1");

        JlblConfirmarContraseñaEditarMiPerifil.setForeground(new java.awt.Color(161, 161, 170));
        JlblConfirmarContraseñaEditarMiPerifil.setText("Confirmar Nueva Contraseña:");

        JpswfConfirmarContraseñaEditarMiPerfil.setBackground(new java.awt.Color(48, 48, 55));
        JpswfConfirmarContraseñaEditarMiPerfil.setText("jPasswordField1");

        JbtnCancelarEditarMiPerfil.setBackground(new java.awt.Color(255, 0, 51));
        JbtnCancelarEditarMiPerfil.setForeground(new java.awt.Color(255, 255, 255));
        JbtnCancelarEditarMiPerfil.setText("Cancelar");

        JbtnGuardarCambiosEditarMiPerfil.setBackground(new java.awt.Color(124, 58, 237));
        JbtnGuardarCambiosEditarMiPerfil.setForeground(new java.awt.Color(255, 255, 255));
        JbtnGuardarCambiosEditarMiPerfil.setText("Guardar Cambios");

        javax.swing.GroupLayout JpnlDescripciondeMiPerfil1Layout = new javax.swing.GroupLayout(JpnlDescripciondeMiPerfil1);
        JpnlDescripciondeMiPerfil1.setLayout(JpnlDescripciondeMiPerfil1Layout);
        JpnlDescripciondeMiPerfil1Layout.setHorizontalGroup(
            JpnlDescripciondeMiPerfil1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlDescripciondeMiPerfil1Layout.createSequentialGroup()
                .addGroup(JpnlDescripciondeMiPerfil1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(JpnlDescripciondeMiPerfil1Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(JpnlDescripciondeMiPerfil1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JlblTxInformacionCuentaMiPerfil1)
                            .addComponent(JlblNombreUsuarioMiPerfil1)
                            .addComponent(JlblCorreoUsuarioEditarMiPerfil)
                            .addComponent(JlblContraseñaActualEditarMiPerifil)
                            .addGroup(JpnlDescripciondeMiPerfil1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(JpswfContraseñaActualEditarMiPerfil, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 320, Short.MAX_VALUE)
                                .addComponent(JtxtfCorreoEditarMiPerfil, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(JtxtfNombreUsuarioEditarMiPerfil, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(JlblContraseñaNuevaEditarMiPerifil, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(JpswfContraseñaNuevaEditarMiPerfil, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 320, Short.MAX_VALUE))
                            .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 360, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 360, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(JlblSubtituloEditarMiPerfil)
                            .addComponent(JlblAvisarEditarMiPerfil)
                            .addComponent(JlblConfirmarContraseñaEditarMiPerifil)
                            .addComponent(JpswfConfirmarContraseñaEditarMiPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(JpnlDescripciondeMiPerfil1Layout.createSequentialGroup()
                        .addGap(139, 139, 139)
                        .addGroup(JpnlDescripciondeMiPerfil1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(JbtnCambiarImagenEditarPerfilMiPerfil, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(JlblFotoPerfilEditarMiPerfil, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(21, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlDescripciondeMiPerfil1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(JbtnCancelarEditarMiPerfil)
                .addGap(18, 18, 18)
                .addComponent(JbtnGuardarCambiosEditarMiPerfil)
                .addGap(38, 38, 38))
        );
        JpnlDescripciondeMiPerfil1Layout.setVerticalGroup(
            JpnlDescripciondeMiPerfil1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlDescripciondeMiPerfil1Layout.createSequentialGroup()
                .addContainerGap(32, Short.MAX_VALUE)
                .addComponent(JlblFotoPerfilEditarMiPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(JbtnCambiarImagenEditarPerfilMiPerfil)
                .addGap(18, 18, 18)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblTxInformacionCuentaMiPerfil1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblNombreUsuarioMiPerfil1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JtxtfNombreUsuarioEditarMiPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblCorreoUsuarioEditarMiPerfil)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JtxtfCorreoEditarMiPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblSubtituloEditarMiPerfil)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblAvisarEditarMiPerfil)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblContraseñaActualEditarMiPerifil)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JpswfContraseñaActualEditarMiPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(JlblContraseñaNuevaEditarMiPerifil)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JpswfContraseñaNuevaEditarMiPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(JlblConfirmarContraseñaEditarMiPerifil)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JpswfConfirmarContraseñaEditarMiPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(JpnlDescripciondeMiPerfil1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(JbtnCancelarEditarMiPerfil)
                    .addComponent(JbtnGuardarCambiosEditarMiPerfil))
                .addContainerGap(13, Short.MAX_VALUE))
        );

        jPanel19.add(JpnlDescripciondeMiPerfil1);

        javax.swing.GroupLayout JpnlEditarMiPerfilLayout = new javax.swing.GroupLayout(JpnlEditarMiPerfil);
        JpnlEditarMiPerfil.setLayout(JpnlEditarMiPerfilLayout);
        JpnlEditarMiPerfilLayout.setHorizontalGroup(
            JpnlEditarMiPerfilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlEditarMiPerfilLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(JpnlEditarMiPerfilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JlblTitutloFavoritosMenuPrincipal2)
                    .addComponent(JlblTextoFavoritosMenuPrincipal2))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jPanel19, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 970, Short.MAX_VALUE)
        );
        JpnlEditarMiPerfilLayout.setVerticalGroup(
            JpnlEditarMiPerfilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlEditarMiPerfilLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(JlblTitutloFavoritosMenuPrincipal2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblTextoFavoritosMenuPrincipal2)
                .addGap(75, 75, 75)
                .addComponent(jPanel19, javax.swing.GroupLayout.PREFERRED_SIZE, 611, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(658, Short.MAX_VALUE))
        );

        JscrlpEditarMiPerfil.setViewportView(JpnlEditarMiPerfil);

        JpnlContenido.add(JscrlpEditarMiPerfil, "editarperfil");

        JscrllpDetallesArtista.setBorder(null);
        JscrllpDetallesArtista.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        JpnlDetallesArtista.setBackground(new java.awt.Color(24, 24, 27));

        JlblVolverAtrasDetallesArtista.setForeground(new java.awt.Color(124, 58, 237));
        JlblVolverAtrasDetallesArtista.setText("<-Volver atras...");
        JlblVolverAtrasDetallesArtista.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JlblVolverAtrasDetallesArtistaMouseClicked(evt);
            }
        });

        JlblTituloDetallesArtista.setFont(new java.awt.Font("Segoe UI", 1, 24));
        JlblTituloDetallesArtista.setForeground(new java.awt.Color(255, 255, 255));
        JlblTituloDetallesArtista.setText("Detalles Artista");

        JpnlContedorDatosDetallesArtista.setBackground(new java.awt.Color(24, 24, 27));

        JpnlDatosDelArtistaDetallesArtista.setBackground(new java.awt.Color(39, 39, 47));

        JlblFotoDelArtistaDetallesArtista.setForeground(new java.awt.Color(255, 255, 255));
        JlblFotoDelArtistaDetallesArtista.setText("jLabel57");

        JlblNombreDelAritstaDetallesArtista.setFont(new java.awt.Font("Segoe UI", 1, 14));
        JlblNombreDelAritstaDetallesArtista.setForeground(new java.awt.Color(255, 255, 255));
        JlblNombreDelAritstaDetallesArtista.setText("Artista");

        JlblGeneroDetallesArtista.setForeground(new java.awt.Color(255, 255, 255));
        JlblGeneroDetallesArtista.setText("Genero:");

        JlblGenerosDelArtistaDetalleArtista.setForeground(new java.awt.Color(124, 58, 237));
        JlblGenerosDelArtistaDetalleArtista.setText("Generos");

        JlblAlbumsDetallesArtista.setForeground(new java.awt.Color(255, 255, 255));
        JlblAlbumsDetallesArtista.setText("Albums Registrados:");

        JlblTotalDeAlbumDelArtistaDetallesArtista.setForeground(new java.awt.Color(124, 58, 237));
        JlblTotalDeAlbumDelArtistaDetallesArtista.setText("0");

        JbtnAgregarAFavoritosDetallesArtista.setBackground(new java.awt.Color(124, 58, 237));
        JbtnAgregarAFavoritosDetallesArtista.setText("Agregar a Favoritos");

        javax.swing.GroupLayout JpnlDatosDelArtistaDetallesArtistaLayout = new javax.swing.GroupLayout(JpnlDatosDelArtistaDetallesArtista);
        JpnlDatosDelArtistaDetallesArtista.setLayout(JpnlDatosDelArtistaDetallesArtistaLayout);
        JpnlDatosDelArtistaDetallesArtistaLayout.setHorizontalGroup(
            JpnlDatosDelArtistaDetallesArtistaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlDatosDelArtistaDetallesArtistaLayout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(JlblFotoDelArtistaDetallesArtista)
                .addGap(48, 48, 48)
                .addGroup(JpnlDatosDelArtistaDetallesArtistaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JbtnAgregarAFavoritosDetallesArtista)
                    .addComponent(JlblGenerosDelArtistaDetalleArtista)
                    .addComponent(JlblGeneroDetallesArtista)
                    .addComponent(JlblNombreDelAritstaDetallesArtista)
                    .addGroup(JpnlDatosDelArtistaDetallesArtistaLayout.createSequentialGroup()
                        .addComponent(JlblAlbumsDetallesArtista)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(JlblTotalDeAlbumDelArtistaDetallesArtista)))
                .addContainerGap(70, Short.MAX_VALUE))
        );
        JpnlDatosDelArtistaDetallesArtistaLayout.setVerticalGroup(
            JpnlDatosDelArtistaDetallesArtistaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlDatosDelArtistaDetallesArtistaLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(JlblNombreDelAritstaDetallesArtista)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblGeneroDetallesArtista)
                .addGroup(JpnlDatosDelArtistaDetallesArtistaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(JpnlDatosDelArtistaDetallesArtistaLayout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(JlblFotoDelArtistaDetallesArtista))
                    .addGroup(JpnlDatosDelArtistaDetallesArtistaLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(JlblGenerosDelArtistaDetalleArtista)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(JpnlDatosDelArtistaDetallesArtistaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(JlblAlbumsDetallesArtista)
                            .addComponent(JlblTotalDeAlbumDelArtistaDetallesArtista))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                .addComponent(JbtnAgregarAFavoritosDetallesArtista)
                .addGap(19, 19, 19))
        );

        JpnlContedorDatosDetallesArtista.add(JpnlDatosDelArtistaDetallesArtista);

        JlblSubtituloDetallesArtista.setFont(new java.awt.Font("Segoe UI", 1, 24));
        JlblSubtituloDetallesArtista.setForeground(new java.awt.Color(255, 255, 255));
        JlblSubtituloDetallesArtista.setText("Albums Artista");

        JtblAlbumsDelArtista.setAutoCreateRowSorter(true);
        JtblAlbumsDelArtista.setBackground(new java.awt.Color(39, 39, 47));
        JtblAlbumsDelArtista.setForeground(new java.awt.Color(255, 255, 255));
        JtblAlbumsDelArtista.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"1", null, "A", "A", "A"},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "#", "Portada", "Album", "Genero", "Lanzamiento"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, true, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        JtblAlbumsDelArtista.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        JtblAlbumsDelArtista.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        JtblAlbumsDelArtista.setGridColor(new java.awt.Color(73, 73, 80));
        JtblAlbumsDelArtista.setRowHeight(40);
        JtblAlbumsDelArtista.setSelectionBackground(new java.awt.Color(69, 50, 83));
        JtblAlbumsDelArtista.setSelectionForeground(new java.awt.Color(255, 255, 255));
        JtblAlbumsDelArtista.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        JtblAlbumsDelArtista.setShowGrid(false);
        JtblAlbumsDelArtista.setShowHorizontalLines(true);
        JscrllpCancionesMenuPrincipal3.setViewportView(JtblAlbumsDelArtista);

        JbtnVerAlbumDetallesArtista.setBackground(new java.awt.Color(124, 58, 237));
        JbtnVerAlbumDetallesArtista.setForeground(new java.awt.Color(255, 255, 255));
        JbtnVerAlbumDetallesArtista.setText("Ver Album");

        javax.swing.GroupLayout JpnlDetallesArtistaLayout = new javax.swing.GroupLayout(JpnlDetallesArtista);
        JpnlDetallesArtista.setLayout(JpnlDetallesArtistaLayout);
        JpnlDetallesArtistaLayout.setHorizontalGroup(
            JpnlDetallesArtistaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(JpnlContedorDatosDetallesArtista, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(JpnlDetallesArtistaLayout.createSequentialGroup()
                .addGroup(JpnlDetallesArtistaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(JpnlDetallesArtistaLayout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(JpnlDetallesArtistaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JlblTituloDetallesArtista)
                            .addComponent(JlblVolverAtrasDetallesArtista)))
                    .addGroup(JpnlDetallesArtistaLayout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addGroup(JpnlDetallesArtistaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JscrllpCancionesMenuPrincipal3, javax.swing.GroupLayout.DEFAULT_SIZE, 891, Short.MAX_VALUE)
                            .addComponent(JlblSubtituloDetallesArtista))))
                .addGap(51, 51, 51))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlDetallesArtistaLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(JbtnVerAlbumDetallesArtista)
                .addGap(84, 84, 84))
        );
        JpnlDetallesArtistaLayout.setVerticalGroup(
            JpnlDetallesArtistaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlDetallesArtistaLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(JlblVolverAtrasDetallesArtista)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(JlblTituloDetallesArtista)
                .addGap(56, 56, 56)
                .addComponent(JpnlContedorDatosDetallesArtista, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addComponent(JlblSubtituloDetallesArtista)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JscrllpCancionesMenuPrincipal3, javax.swing.GroupLayout.DEFAULT_SIZE, 329, Short.MAX_VALUE)
                .addGap(35, 35, 35)
                .addComponent(JbtnVerAlbumDetallesArtista)
                .addContainerGap(668, Short.MAX_VALUE))
        );

        JscrllpDetallesArtista.setViewportView(JpnlDetallesArtista);

        JpnlContenido.add(JscrllpDetallesArtista, "detallesartistas");

        JscrllpDetallesBanda.setBorder(null);
        JscrllpDetallesBanda.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        JpnlDetallesBanda.setBackground(new java.awt.Color(24, 24, 27));

        JlblVolverAtrasDetallesBanda.setForeground(new java.awt.Color(124, 58, 237));
        JlblVolverAtrasDetallesBanda.setText("<-Volver atras...");
        JlblVolverAtrasDetallesBanda.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JlblVolverAtrasDetallesBandaMouseClicked(evt);
            }
        });

        JlblTituloDetallesBanda.setFont(new java.awt.Font("Segoe UI", 1, 24));
        JlblTituloDetallesBanda.setForeground(new java.awt.Color(255, 255, 255));
        JlblTituloDetallesBanda.setText("Detalles Artista");

        JpnlContedorDatosDetallesBanda.setBackground(new java.awt.Color(24, 24, 27));

        JpnlDatosDeLaBandaDetallesBanda.setBackground(new java.awt.Color(39, 39, 47));

        JlblFotoDeBandaDetallesBanda.setForeground(new java.awt.Color(255, 255, 255));
        JlblFotoDeBandaDetallesBanda.setText("jLabel57");

        JlblNombreDeBandaDetallesBanda.setFont(new java.awt.Font("Segoe UI", 1, 14));
        JlblNombreDeBandaDetallesBanda.setForeground(new java.awt.Color(255, 255, 255));
        JlblNombreDeBandaDetallesBanda.setText("Artista");

        JlblGeneroBandaDetallesBanda.setForeground(new java.awt.Color(255, 255, 255));
        JlblGeneroBandaDetallesBanda.setText("Genero:");

        JlblGenerosDeLaBandaDetalleBanda.setForeground(new java.awt.Color(124, 58, 237));
        JlblGenerosDeLaBandaDetalleBanda.setText("Generos");

        JbtnAgregarAFavoritosDetallesBanda.setBackground(new java.awt.Color(124, 58, 237));
        JbtnAgregarAFavoritosDetallesBanda.setText("Agregar a Favoritos");

        javax.swing.GroupLayout JpnlDatosDeLaBandaDetallesBandaLayout = new javax.swing.GroupLayout(JpnlDatosDeLaBandaDetallesBanda);
        JpnlDatosDeLaBandaDetallesBanda.setLayout(JpnlDatosDeLaBandaDetallesBandaLayout);
        JpnlDatosDeLaBandaDetallesBandaLayout.setHorizontalGroup(
            JpnlDatosDeLaBandaDetallesBandaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlDatosDeLaBandaDetallesBandaLayout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(JlblFotoDeBandaDetallesBanda)
                .addGap(48, 48, 48)
                .addGroup(JpnlDatosDeLaBandaDetallesBandaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JbtnAgregarAFavoritosDetallesBanda)
                    .addComponent(JlblGenerosDeLaBandaDetalleBanda)
                    .addComponent(JlblGeneroBandaDetallesBanda)
                    .addComponent(JlblNombreDeBandaDetallesBanda))
                .addContainerGap(70, Short.MAX_VALUE))
        );
        JpnlDatosDeLaBandaDetallesBandaLayout.setVerticalGroup(
            JpnlDatosDeLaBandaDetallesBandaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlDatosDeLaBandaDetallesBandaLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(JlblNombreDeBandaDetallesBanda)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblGeneroBandaDetallesBanda)
                .addGroup(JpnlDatosDeLaBandaDetallesBandaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(JpnlDatosDeLaBandaDetallesBandaLayout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(JlblFotoDeBandaDetallesBanda))
                    .addGroup(JpnlDatosDeLaBandaDetallesBandaLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(JlblGenerosDeLaBandaDetalleBanda)))
                .addGap(18, 18, 18)
                .addComponent(JbtnAgregarAFavoritosDetallesBanda)
                .addContainerGap(53, Short.MAX_VALUE))
        );

        JpnlContedorDatosDetallesBanda.add(JpnlDatosDeLaBandaDetallesBanda);

        JlblSubtituloDetallesBanda.setFont(new java.awt.Font("Segoe UI", 1, 24));
        JlblSubtituloDetallesBanda.setForeground(new java.awt.Color(255, 255, 255));
        JlblSubtituloDetallesBanda.setText("Integrantes de la Banda");

        JtblIntegrantesBanda.setAutoCreateRowSorter(true);
        JtblIntegrantesBanda.setBackground(new java.awt.Color(39, 39, 47));
        JtblIntegrantesBanda.setForeground(new java.awt.Color(255, 255, 255));
        JtblIntegrantesBanda.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, "A", "A", "A"},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Nombre del Integrante", "Rol", "Ingreso", "Salida", "Estado"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        JtblIntegrantesBanda.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        JtblIntegrantesBanda.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        JtblIntegrantesBanda.setGridColor(new java.awt.Color(73, 73, 80));
        JtblIntegrantesBanda.setRowHeight(40);
        JtblIntegrantesBanda.setSelectionBackground(new java.awt.Color(69, 50, 83));
        JtblIntegrantesBanda.setSelectionForeground(new java.awt.Color(255, 255, 255));
        JtblIntegrantesBanda.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        JtblIntegrantesBanda.setShowGrid(false);
        JtblIntegrantesBanda.setShowHorizontalLines(true);
        JscrllpCancionesMenuPrincipal4.setViewportView(JtblIntegrantesBanda);

        JbtnVerAlbumDetallesBanda.setBackground(new java.awt.Color(124, 58, 237));
        JbtnVerAlbumDetallesBanda.setForeground(new java.awt.Color(255, 255, 255));
        JbtnVerAlbumDetallesBanda.setText("Ver Album");
        JbtnVerAlbumDetallesBanda.addActionListener(this::JbtnVerAlbumDetallesBandaActionPerformed);

        JcmbxEstadoDeIntegrantesAlbumBandaDetallesBanda.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        JtblAlbumsDeLaBanda.setAutoCreateRowSorter(true);
        JtblAlbumsDeLaBanda.setBackground(new java.awt.Color(39, 39, 47));
        JtblAlbumsDeLaBanda.setForeground(new java.awt.Color(255, 255, 255));
        JtblAlbumsDeLaBanda.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, "A", "A", "A"},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "#", "Portada", "Album", "Genero", "Lanzamiento"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        JtblAlbumsDeLaBanda.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        JtblAlbumsDeLaBanda.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        JtblAlbumsDeLaBanda.setGridColor(new java.awt.Color(73, 73, 80));
        JtblAlbumsDeLaBanda.setRowHeight(40);
        JtblAlbumsDeLaBanda.setSelectionBackground(new java.awt.Color(69, 50, 83));
        JtblAlbumsDeLaBanda.setSelectionForeground(new java.awt.Color(255, 255, 255));
        JtblAlbumsDeLaBanda.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        JtblAlbumsDeLaBanda.setShowGrid(false);
        JtblAlbumsDeLaBanda.setShowHorizontalLines(true);
        JscrllpCancionesMenuPrincipal5.setViewportView(JtblAlbumsDeLaBanda);

        JlblSubtituloDetallesBanda1.setFont(new java.awt.Font("Segoe UI", 1, 24));
        JlblSubtituloDetallesBanda1.setForeground(new java.awt.Color(255, 255, 255));
        JlblSubtituloDetallesBanda1.setText("Albums de la banda");

        javax.swing.GroupLayout JpnlDetallesBandaLayout = new javax.swing.GroupLayout(JpnlDetallesBanda);
        JpnlDetallesBanda.setLayout(JpnlDetallesBandaLayout);
        JpnlDetallesBandaLayout.setHorizontalGroup(
            JpnlDetallesBandaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(JpnlContedorDatosDetallesBanda, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlDetallesBandaLayout.createSequentialGroup()
                .addGroup(JpnlDetallesBandaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(JpnlDetallesBandaLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(JbtnVerAlbumDetallesBanda))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, JpnlDetallesBandaLayout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(JpnlDetallesBandaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JlblTituloDetallesBanda)
                            .addComponent(JlblVolverAtrasDetallesBanda))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, JpnlDetallesBandaLayout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addGroup(JpnlDetallesBandaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(JpnlDetallesBandaLayout.createSequentialGroup()
                                .addComponent(JlblSubtituloDetallesBanda1)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(JscrllpCancionesMenuPrincipal4, javax.swing.GroupLayout.DEFAULT_SIZE, 891, Short.MAX_VALUE)
                            .addGroup(JpnlDetallesBandaLayout.createSequentialGroup()
                                .addComponent(JlblSubtituloDetallesBanda)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(JcmbxEstadoDeIntegrantesAlbumBandaDetallesBanda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(48, 48, 48))
                            .addComponent(JscrllpCancionesMenuPrincipal5))))
                .addGap(51, 51, 51))
        );
        JpnlDetallesBandaLayout.setVerticalGroup(
            JpnlDetallesBandaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlDetallesBandaLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(JlblVolverAtrasDetallesBanda)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(JlblTituloDetallesBanda)
                .addGap(56, 56, 56)
                .addComponent(JpnlContedorDatosDetallesBanda, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addGroup(JpnlDetallesBandaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(JlblSubtituloDetallesBanda)
                    .addComponent(JcmbxEstadoDeIntegrantesAlbumBandaDetallesBanda, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JscrllpCancionesMenuPrincipal4, javax.swing.GroupLayout.DEFAULT_SIZE, 326, Short.MAX_VALUE)
                .addGap(59, 59, 59)
                .addComponent(JlblSubtituloDetallesBanda1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(JscrllpCancionesMenuPrincipal5, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(JbtnVerAlbumDetallesBanda)
                .addContainerGap(312, Short.MAX_VALUE))
        );

        JscrllpDetallesBanda.setViewportView(JpnlDetallesBanda);

        JpnlContenido.add(JscrllpDetallesBanda, "detallesbanda");

        JscrllpDetallesAlbum.setBorder(null);

        JpnlDetallesAlbum.setBackground(new java.awt.Color(24, 24, 27));

        JlblVolverAtrasDetallesAlbum.setForeground(new java.awt.Color(124, 58, 237));
        JlblVolverAtrasDetallesAlbum.setText("<-Volver atras...");
        JlblVolverAtrasDetallesAlbum.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JlblVolverAtrasDetallesAlbumMouseClicked(evt);
            }
        });

        JlblTituloDetallesAlbum.setFont(new java.awt.Font("Segoe UI", 1, 24));
        JlblTituloDetallesAlbum.setForeground(new java.awt.Color(255, 255, 255));
        JlblTituloDetallesAlbum.setText("Detalles Album");

        JlblSubtituloDetallesAlbum.setFont(new java.awt.Font("Segoe UI", 1, 24));
        JlblSubtituloDetallesAlbum.setForeground(new java.awt.Color(255, 255, 255));
        JlblSubtituloDetallesAlbum.setText("Canciones del album");

        JscrllpCancionesMenuPrincipal6.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        JtblCancionesDelAlbum.setAutoCreateRowSorter(true);
        JtblCancionesDelAlbum.setBackground(new java.awt.Color(39, 39, 47));
        JtblCancionesDelAlbum.setForeground(new java.awt.Color(255, 255, 255));
        JtblCancionesDelAlbum.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, "A"},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "#", "Cancion", "Duracion"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        JtblCancionesDelAlbum.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        JtblCancionesDelAlbum.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        JtblCancionesDelAlbum.setGridColor(new java.awt.Color(73, 73, 80));
        JtblCancionesDelAlbum.setRowHeight(40);
        JtblCancionesDelAlbum.setSelectionBackground(new java.awt.Color(69, 50, 83));
        JtblCancionesDelAlbum.setSelectionForeground(new java.awt.Color(255, 255, 255));
        JtblCancionesDelAlbum.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        JtblCancionesDelAlbum.setShowGrid(false);
        JtblCancionesDelAlbum.setShowHorizontalLines(true);
        JscrllpCancionesMenuPrincipal6.setViewportView(JtblCancionesDelAlbum);

        JbtnAgregarCancionFavoritosDetallesAlbum.setBackground(new java.awt.Color(124, 58, 237));
        JbtnAgregarCancionFavoritosDetallesAlbum.setForeground(new java.awt.Color(255, 255, 255));
        JbtnAgregarCancionFavoritosDetallesAlbum.setText("Agregar Cancion a Favoritos");
        JbtnAgregarCancionFavoritosDetallesAlbum.addActionListener(this::JbtnAgregarCancionFavoritosDetallesAlbumActionPerformed);

        jPanel20.setBackground(new java.awt.Color(24, 24, 27));
        jPanel20.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 20, 10));

        JpnlDatosDelArtistaDetallesArtista1.setBackground(new java.awt.Color(39, 39, 47));

        JlblFotoDelAlbumDetallesAlbum.setForeground(new java.awt.Color(255, 255, 255));
        JlblFotoDelAlbumDetallesAlbum.setText("jLabel57");

        JlblNombreDelAlbumDetallesAlbum.setFont(new java.awt.Font("Segoe UI", 1, 18));
        JlblNombreDelAlbumDetallesAlbum.setForeground(new java.awt.Color(255, 255, 255));
        JlblNombreDelAlbumDetallesAlbum.setText("Artista");

        JlblGeneroDetallesArtista1.setForeground(new java.awt.Color(124, 58, 237));
        JlblGeneroDetallesArtista1.setText("Album");

        JlblGeneroAlbumDetallesAlbum.setForeground(new java.awt.Color(124, 58, 237));
        JlblGeneroAlbumDetallesAlbum.setText("Generos");

        JlblLanzamientoAlbumDetallesAlbum.setForeground(new java.awt.Color(255, 255, 255));
        JlblLanzamientoAlbumDetallesAlbum.setText("Fecha de lanzamiento:");

        JlblGenerosDelAlbumDetallesAlbum.setForeground(new java.awt.Color(124, 58, 237));
        JlblGenerosDelAlbumDetallesAlbum.setText("0");

        JbtnAgregarAlbumFavoritosDetalleAlbum.setBackground(new java.awt.Color(124, 58, 237));
        JbtnAgregarAlbumFavoritosDetalleAlbum.setForeground(new java.awt.Color(255, 255, 255));
        JbtnAgregarAlbumFavoritosDetalleAlbum.setText("Agregar a Favoritos");
        JbtnAgregarAlbumFavoritosDetalleAlbum.addActionListener(this::JbtnAgregarAlbumFavoritosDetalleAlbumActionPerformed);

        JlblFechaDeLanzamientoDelAlbumDetallesAlbum.setForeground(new java.awt.Color(255, 255, 255));
        JlblFechaDeLanzamientoDelAlbumDetallesAlbum.setText("jLabel44");

        javax.swing.GroupLayout JpnlDatosDelArtistaDetallesArtista1Layout = new javax.swing.GroupLayout(JpnlDatosDelArtistaDetallesArtista1);
        JpnlDatosDelArtistaDetallesArtista1.setLayout(JpnlDatosDelArtistaDetallesArtista1Layout);
        JpnlDatosDelArtistaDetallesArtista1Layout.setHorizontalGroup(
            JpnlDatosDelArtistaDetallesArtista1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlDatosDelArtistaDetallesArtista1Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(JlblFotoDelAlbumDetallesAlbum)
                .addGap(48, 48, 48)
                .addGroup(JpnlDatosDelArtistaDetallesArtista1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JlblFechaDeLanzamientoDelAlbumDetallesAlbum)
                    .addComponent(JbtnAgregarAlbumFavoritosDetalleAlbum)
                    .addGroup(JpnlDatosDelArtistaDetallesArtista1Layout.createSequentialGroup()
                        .addComponent(JlblGeneroAlbumDetallesAlbum)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(JlblGenerosDelAlbumDetallesAlbum))
                    .addComponent(JlblGeneroDetallesArtista1)
                    .addComponent(JlblNombreDelAlbumDetallesAlbum)
                    .addComponent(JlblLanzamientoAlbumDetallesAlbum))
                .addContainerGap(70, Short.MAX_VALUE))
        );
        JpnlDatosDelArtistaDetallesArtista1Layout.setVerticalGroup(
            JpnlDatosDelArtistaDetallesArtista1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlDatosDelArtistaDetallesArtista1Layout.createSequentialGroup()
                .addGroup(JpnlDatosDelArtistaDetallesArtista1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(JpnlDatosDelArtistaDetallesArtista1Layout.createSequentialGroup()
                        .addGap(81, 81, 81)
                        .addComponent(JlblFotoDelAlbumDetallesAlbum))
                    .addGroup(JpnlDatosDelArtistaDetallesArtista1Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(JlblGeneroDetallesArtista1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(JlblNombreDelAlbumDetallesAlbum)
                        .addGap(16, 16, 16)
                        .addGroup(JpnlDatosDelArtistaDetallesArtista1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(JlblGeneroAlbumDetallesAlbum)
                            .addComponent(JlblGenerosDelAlbumDetallesAlbum))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addComponent(JlblLanzamientoAlbumDetallesAlbum)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblFechaDeLanzamientoDelAlbumDetallesAlbum)
                .addGap(3, 3, 3)
                .addComponent(JbtnAgregarAlbumFavoritosDetalleAlbum)
                .addGap(19, 19, 19))
        );

        jPanel20.add(JpnlDatosDelArtistaDetallesArtista1);

        javax.swing.GroupLayout JpnlDetallesAlbumLayout = new javax.swing.GroupLayout(JpnlDetallesAlbum);
        JpnlDetallesAlbum.setLayout(JpnlDetallesAlbumLayout);
        JpnlDetallesAlbumLayout.setHorizontalGroup(
            JpnlDetallesAlbumLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlDetallesAlbumLayout.createSequentialGroup()
                .addGroup(JpnlDetallesAlbumLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(JpnlDetallesAlbumLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel20, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, JpnlDetallesAlbumLayout.createSequentialGroup()
                        .addGroup(JpnlDetallesAlbumLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(JpnlDetallesAlbumLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(JlblTituloDetallesAlbum))
                            .addGroup(JpnlDetallesAlbumLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(JlblVolverAtrasDetallesAlbum)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, JpnlDetallesAlbumLayout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(JpnlDetallesAlbumLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(JpnlDetallesAlbumLayout.createSequentialGroup()
                                .addComponent(JlblSubtituloDetallesAlbum)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(JscrllpCancionesMenuPrincipal6, javax.swing.GroupLayout.DEFAULT_SIZE, 948, Short.MAX_VALUE)))
                    .addGroup(JpnlDetallesAlbumLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(JbtnAgregarCancionFavoritosDetallesAlbum)))
                .addContainerGap())
        );
        JpnlDetallesAlbumLayout.setVerticalGroup(
            JpnlDetallesAlbumLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlDetallesAlbumLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(JlblVolverAtrasDetallesAlbum)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(JlblTituloDetallesAlbum)
                .addGap(28, 28, 28)
                .addComponent(jPanel20, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(JlblSubtituloDetallesAlbum)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JscrllpCancionesMenuPrincipal6, javax.swing.GroupLayout.DEFAULT_SIZE, 505, Short.MAX_VALUE)
                .addGap(30, 30, 30)
                .addComponent(JbtnAgregarCancionFavoritosDetallesAlbum)
                .addContainerGap(501, Short.MAX_VALUE))
        );

        JscrllpDetallesAlbum.setViewportView(JpnlDetallesAlbum);

        JpnlContenido.add(JscrllpDetallesAlbum, "detalleAlbum");

        JscrlPantallaDeBusquedaMenuPrincipal.setBorder(null);
        JscrlPantallaDeBusquedaMenuPrincipal.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        JpnlPantallaDeBusquedaMenuPrincipal.setBackground(new java.awt.Color(24, 24, 27));

        JtblResultadosCanciones.setAutoCreateRowSorter(true);
        JtblResultadosCanciones.setBackground(new java.awt.Color(39, 39, 47));
        JtblResultadosCanciones.setForeground(new java.awt.Color(255, 255, 255));
        JtblResultadosCanciones.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, "A", "A", null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Cancion", "Artista", "Album", "Duracion"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        JtblResultadosCanciones.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        JtblResultadosCanciones.setGridColor(new java.awt.Color(73, 73, 80));
        JtblResultadosCanciones.setRowHeight(65);
        JtblResultadosCanciones.setSelectionBackground(new java.awt.Color(69, 50, 83));
        JtblResultadosCanciones.setSelectionForeground(new java.awt.Color(255, 255, 255));
        JtblResultadosCanciones.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        JtblResultadosCanciones.setShowGrid(false);
        JtblResultadosCanciones.setShowHorizontalLines(true);
        JscrllpArtistasMenuPrincipal1.setViewportView(JtblResultadosCanciones);

        JtblResultadosArtistas.setAutoCreateRowSorter(true);
        JtblResultadosArtistas.setBackground(new java.awt.Color(39, 39, 47));
        JtblResultadosArtistas.setForeground(new java.awt.Color(255, 255, 255));
        JtblResultadosArtistas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, "A", "A"},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Imagen", "Nombre", "Genero", "Tipo"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        JtblResultadosArtistas.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        JtblResultadosArtistas.setGridColor(new java.awt.Color(73, 73, 80));
        JtblResultadosArtistas.setRowHeight(65);
        JtblResultadosArtistas.setSelectionBackground(new java.awt.Color(69, 50, 83));
        JtblResultadosArtistas.setSelectionForeground(new java.awt.Color(255, 255, 255));
        JtblResultadosArtistas.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        JtblResultadosArtistas.setShowGrid(false);
        JtblResultadosArtistas.setShowHorizontalLines(true);
        JscrllpArtistasMenuPrincipal2.setViewportView(JtblResultadosArtistas);

        JtblResultadosAlbums.setAutoCreateRowSorter(true);
        JtblResultadosAlbums.setBackground(new java.awt.Color(39, 39, 47));
        JtblResultadosAlbums.setForeground(new java.awt.Color(255, 255, 255));
        JtblResultadosAlbums.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, "A", "A", "A", null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Portada", "Album", "Artista", "Genero", "Lanzamiento"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        JtblResultadosAlbums.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        JtblResultadosAlbums.setGridColor(new java.awt.Color(73, 73, 80));
        JtblResultadosAlbums.setRowHeight(65);
        JtblResultadosAlbums.setSelectionBackground(new java.awt.Color(69, 50, 83));
        JtblResultadosAlbums.setSelectionForeground(new java.awt.Color(255, 255, 255));
        JtblResultadosAlbums.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        JtblResultadosAlbums.setShowGrid(false);
        JtblResultadosAlbums.setShowHorizontalLines(true);
        JscrllpArtistasMenuPrincipal3.setViewportView(JtblResultadosAlbums);

        JlblTituloResultadosDeBusqueda.setFont(new java.awt.Font("Segoe UI", 1, 28));
        JlblTituloResultadosDeBusqueda.setForeground(new java.awt.Color(255, 255, 255));
        JlblTituloResultadosDeBusqueda.setText("Canciones");

        JlblTextoResultadoBusqueda.setForeground(new java.awt.Color(161, 161, 170));
        JlblTextoResultadoBusqueda.setText("Resultados para: ");

        JlblTituloResultadosDeBusqueda1.setFont(new java.awt.Font("Segoe UI", 1, 28));
        JlblTituloResultadosDeBusqueda1.setForeground(new java.awt.Color(255, 255, 255));
        JlblTituloResultadosDeBusqueda1.setText("Resultados de Busqueda");

        JlblTituloResultadosDeBusqueda2.setFont(new java.awt.Font("Segoe UI", 1, 28));
        JlblTituloResultadosDeBusqueda2.setForeground(new java.awt.Color(255, 255, 255));
        JlblTituloResultadosDeBusqueda2.setText("Artista");

        JlblTituloResultadosDeBusqueda3.setFont(new java.awt.Font("Segoe UI", 1, 28));
        JlblTituloResultadosDeBusqueda3.setForeground(new java.awt.Color(255, 255, 255));
        JlblTituloResultadosDeBusqueda3.setText("Albums");

        jButton2.setBackground(new java.awt.Color(124, 58, 237));
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Ver Artista");

        jButton3.setBackground(new java.awt.Color(124, 58, 237));
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Ver Album");

        jButton4.setBackground(new java.awt.Color(124, 58, 237));
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Agregar a Favoritos");

        javax.swing.GroupLayout JpnlPantallaDeBusquedaMenuPrincipalLayout = new javax.swing.GroupLayout(JpnlPantallaDeBusquedaMenuPrincipal);
        JpnlPantallaDeBusquedaMenuPrincipal.setLayout(JpnlPantallaDeBusquedaMenuPrincipalLayout);
        JpnlPantallaDeBusquedaMenuPrincipalLayout.setHorizontalGroup(
            JpnlPantallaDeBusquedaMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(JscrllpArtistasMenuPrincipal3, javax.swing.GroupLayout.DEFAULT_SIZE, 968, Short.MAX_VALUE)
            .addGroup(JpnlPantallaDeBusquedaMenuPrincipalLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(JpnlPantallaDeBusquedaMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlPantallaDeBusquedaMenuPrincipalLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jButton3)
                        .addGap(31, 31, 31))
                    .addGroup(JpnlPantallaDeBusquedaMenuPrincipalLayout.createSequentialGroup()
                        .addGroup(JpnlPantallaDeBusquedaMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JscrllpArtistasMenuPrincipal1)
                            .addGroup(JpnlPantallaDeBusquedaMenuPrincipalLayout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addGroup(JpnlPantallaDeBusquedaMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(JpnlPantallaDeBusquedaMenuPrincipalLayout.createSequentialGroup()
                                        .addComponent(JlblTituloResultadosDeBusqueda3)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addGroup(JpnlPantallaDeBusquedaMenuPrincipalLayout.createSequentialGroup()
                                        .addGroup(JpnlPantallaDeBusquedaMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(JlblTituloResultadosDeBusqueda2)
                                            .addComponent(JlblTextoResultadoBusqueda))
                                        .addGap(0, 0, Short.MAX_VALUE))))
                            .addGroup(JpnlPantallaDeBusquedaMenuPrincipalLayout.createSequentialGroup()
                                .addComponent(JlblTituloResultadosDeBusqueda)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addContainerGap())
                    .addComponent(JscrllpArtistasMenuPrincipal2, javax.swing.GroupLayout.DEFAULT_SIZE, 962, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlPantallaDeBusquedaMenuPrincipalLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(JpnlPantallaDeBusquedaMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlPantallaDeBusquedaMenuPrincipalLayout.createSequentialGroup()
                                .addComponent(jButton2)
                                .addGap(22, 22, 22))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlPantallaDeBusquedaMenuPrincipalLayout.createSequentialGroup()
                                .addComponent(jButton4)
                                .addGap(19, 19, 19))))))
            .addGroup(JpnlPantallaDeBusquedaMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(JpnlPantallaDeBusquedaMenuPrincipalLayout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addComponent(JlblTituloResultadosDeBusqueda1)
                    .addContainerGap(634, Short.MAX_VALUE)))
        );
        JpnlPantallaDeBusquedaMenuPrincipalLayout.setVerticalGroup(
            JpnlPantallaDeBusquedaMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlPantallaDeBusquedaMenuPrincipalLayout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addComponent(JlblTextoResultadoBusqueda)
                .addGap(27, 27, 27)
                .addComponent(JlblTituloResultadosDeBusqueda2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JscrllpArtistasMenuPrincipal2, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(JlblTituloResultadosDeBusqueda3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(JscrllpArtistasMenuPrincipal3, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton3)
                .addGap(12, 12, 12)
                .addComponent(JlblTituloResultadosDeBusqueda)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(JscrllpArtistasMenuPrincipal1, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton4)
                .addGap(27, 27, 27))
            .addGroup(JpnlPantallaDeBusquedaMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(JpnlPantallaDeBusquedaMenuPrincipalLayout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addComponent(JlblTituloResultadosDeBusqueda1)
                    .addContainerGap(1365, Short.MAX_VALUE)))
        );

        JscrlPantallaDeBusquedaMenuPrincipal.setViewportView(JpnlPantallaDeBusquedaMenuPrincipal);

        JpnlContenido.add(JscrlPantallaDeBusquedaMenuPrincipal, "resultadoBusqueda");

        JpnleContenedorDeLimites.add(JpnlContenido, java.awt.BorderLayout.CENTER);

        JpnlBuscadorPantallaPrincipal.setBackground(new java.awt.Color(39, 39, 47));
        JpnlBuscadorPantallaPrincipal.setForeground(new java.awt.Color(255, 255, 255));
        JpnlBuscadorPantallaPrincipal.setPreferredSize(new java.awt.Dimension(850, 80));

        JtxtfBuscador.setBackground(new java.awt.Color(48, 48, 55));
        JtxtfBuscador.setForeground(new java.awt.Color(255, 255, 255));
        JtxtfBuscador.setPreferredSize(null);
        JtxtfBuscador.addActionListener(this::JtxtfBuscadorActionPerformed);

        JlblFotoPerfil.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icono_artista.png")));

        jButton1.setBackground(new java.awt.Color(124, 58, 237));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/lupa.png")));
        jButton1.addActionListener(this::jButton1ActionPerformed);

        JcmbxFiltroBuscadorMenuPrincipal.setBackground(new java.awt.Color(48, 48, 55));
        JcmbxFiltroBuscadorMenuPrincipal.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Filtros", " " }));

        javax.swing.GroupLayout JpnlBuscadorPantallaPrincipalLayout = new javax.swing.GroupLayout(JpnlBuscadorPantallaPrincipal);
        JpnlBuscadorPantallaPrincipal.setLayout(JpnlBuscadorPantallaPrincipalLayout);
        JpnlBuscadorPantallaPrincipalLayout.setHorizontalGroup(
            JpnlBuscadorPantallaPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlBuscadorPantallaPrincipalLayout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addComponent(JtxtfBuscador, javax.swing.GroupLayout.DEFAULT_SIZE, 689, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JcmbxFiltroBuscadorMenuPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JlblFotoPerfil)
                .addGap(16, 16, 16))
        );
        JpnlBuscadorPantallaPrincipalLayout.setVerticalGroup(
            JpnlBuscadorPantallaPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlBuscadorPantallaPrincipalLayout.createSequentialGroup()
                .addContainerGap(15, Short.MAX_VALUE)
                .addGroup(JpnlBuscadorPantallaPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlBuscadorPantallaPrincipalLayout.createSequentialGroup()
                        .addGroup(JpnlBuscadorPantallaPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(JpnlBuscadorPantallaPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(JtxtfBuscador, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(JcmbxFiltroBuscadorMenuPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(26, 26, 26))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlBuscadorPantallaPrincipalLayout.createSequentialGroup()
                        .addComponent(JlblFotoPerfil)
                        .addGap(17, 17, 17))))
        );

        JpnleContenedorDeLimites.add(JpnlBuscadorPantallaPrincipal, java.awt.BorderLayout.NORTH);

        getContentPane().add(JpnleContenedorDeLimites, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void JbtnAlbumsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnAlbumsActionPerformed
        cambiarColor(JbtnAlbums);
         java.awt.CardLayout layout =
            (java.awt.CardLayout) JpnlContenido.getLayout();

    layout.show(JpnlContenido, "albums");
    }//GEN-LAST:event_JbtnAlbumsActionPerformed

    private void JbtnInicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnInicioActionPerformed
         cambiarColor(JbtnInicio);

        java.awt.CardLayout layout =
            (java.awt.CardLayout) JpnlContenido.getLayout();

    layout.show(JpnlContenido, "inicio");
    }//GEN-LAST:event_JbtnInicioActionPerformed

    private void JbtnCancionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnCancionesActionPerformed
          cambiarColor(JbtnCanciones);

            java.awt.CardLayout layout =
                (java.awt.CardLayout) JpnlContenido.getLayout();

    layout.show(JpnlContenido, "canciones");
    }//GEN-LAST:event_JbtnCancionesActionPerformed

    private void JbtnArtistasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnArtistasActionPerformed
    cambiarColor(JbtnArtistas);

    java.awt.CardLayout layout =
    (java.awt.CardLayout) JpnlContenido.getLayout();

    layout.show(JpnlContenido, "artistas");
    }//GEN-LAST:event_JbtnArtistasActionPerformed

    private void JbtnFavoritosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnFavoritosActionPerformed
        cambiarColor(JbtnFavoritos);

        java.awt.CardLayout layout =
        (java.awt.CardLayout) JpnlContenido.getLayout();
        layout.show(JpnlContenido, "favoritos");
    }//GEN-LAST:event_JbtnFavoritosActionPerformed

    private void JbtnPerfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnPerfilActionPerformed
        cambiarColor(JbtnPerfil);
        java.awt.CardLayout layout =
            (java.awt.CardLayout) JpnlContenido.getLayout();

        layout.show(JpnlContenido, "miperfil");
    }//GEN-LAST:event_JbtnPerfilActionPerformed

    private void JbtnGeneroRestringidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnGeneroRestringidoActionPerformed
        cambiarColor(JbtnGeneroRestringido);
        java.awt.CardLayout layout =
            (java.awt.CardLayout) JpnlContenido.getLayout();

        layout.show(JpnlContenido, "generos restringidos");
    }//GEN-LAST:event_JbtnGeneroRestringidoActionPerformed

    private void JbtnCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnCerrarSesionActionPerformed
    new InicioSesion().setVisible(true);
    this.dispose();
    }//GEN-LAST:event_JbtnCerrarSesionActionPerformed

    private void JtxtfBuscadorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JtxtfBuscadorActionPerformed

    }//GEN-LAST:event_JtxtfBuscadorActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
   java.awt.CardLayout layout =
    (java.awt.CardLayout) JpnlContenido.getLayout();

layout.show(JpnlContenido, "resultadoBusqueda");

    }//GEN-LAST:event_jButton1ActionPerformed

    private void JbtnExplorarAlbumsInicioMenuPrincipalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnExplorarAlbumsInicioMenuPrincipalActionPerformed

    }//GEN-LAST:event_JbtnExplorarAlbumsInicioMenuPrincipalActionPerformed

    private void JbtnExplorarCancionesInicioMenuPrincipalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnExplorarCancionesInicioMenuPrincipalActionPerformed

    }//GEN-LAST:event_JbtnExplorarCancionesInicioMenuPrincipalActionPerformed

    private void JbtnExplorarArtistasInicioMenuPrincipalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnExplorarArtistasInicioMenuPrincipalActionPerformed

    }//GEN-LAST:event_JbtnExplorarArtistasInicioMenuPrincipalActionPerformed

    private void JlblVerTodosArtistasInicioMenuPrincipalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_JlblVerTodosArtistasInicioMenuPrincipalMouseClicked

    }//GEN-LAST:event_JlblVerTodosArtistasInicioMenuPrincipalMouseClicked

    private void JlblTodoAlbumsInicioMenuPrincipalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_JlblTodoAlbumsInicioMenuPrincipalMouseClicked

    }//GEN-LAST:event_JlblTodoAlbumsInicioMenuPrincipalMouseClicked

    private void JlblTodoAlbumsInicioMenuPrincipal1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_JlblTodoAlbumsInicioMenuPrincipal1MouseClicked

    }//GEN-LAST:event_JlblTodoAlbumsInicioMenuPrincipal1MouseClicked

    private void JtxtBuscadorCancionesMenuPrincipalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JtxtBuscadorCancionesMenuPrincipalActionPerformed

    }//GEN-LAST:event_JtxtBuscadorCancionesMenuPrincipalActionPerformed

    private void JcmbxFiltroCancionesMenuPrincipalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JcmbxFiltroCancionesMenuPrincipalActionPerformed

    }//GEN-LAST:event_JcmbxFiltroCancionesMenuPrincipalActionPerformed

    private void JbtnFiltrarCancionesMenuPrincipalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnFiltrarCancionesMenuPrincipalActionPerformed

    }//GEN-LAST:event_JbtnFiltrarCancionesMenuPrincipalActionPerformed

    private void JtxtBuscadorArtistaMenuPrincipalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JtxtBuscadorArtistaMenuPrincipalActionPerformed

    }//GEN-LAST:event_JtxtBuscadorArtistaMenuPrincipalActionPerformed

    private void JcmbxGeneroArtistaMenuPrincipalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JcmbxGeneroArtistaMenuPrincipalActionPerformed

    }//GEN-LAST:event_JcmbxGeneroArtistaMenuPrincipalActionPerformed

    private void JbtnFiltrarArtistasMenuPrincipalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnFiltrarArtistasMenuPrincipalActionPerformed

    }//GEN-LAST:event_JbtnFiltrarArtistasMenuPrincipalActionPerformed

    private void JtxtBuscadorAlbumsMenuPrincipalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JtxtBuscadorAlbumsMenuPrincipalActionPerformed

    }//GEN-LAST:event_JtxtBuscadorAlbumsMenuPrincipalActionPerformed

    private void JcmbxFiltroAlbumsMenuPrincipalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JcmbxFiltroAlbumsMenuPrincipalActionPerformed

    }//GEN-LAST:event_JcmbxFiltroAlbumsMenuPrincipalActionPerformed

    private void JbtnFiltrarAlbumsMenuPrincipalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnFiltrarAlbumsMenuPrincipalActionPerformed

    }//GEN-LAST:event_JbtnFiltrarAlbumsMenuPrincipalActionPerformed

    private void JtxtfPeriodoFavoritoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JtxtfPeriodoFavoritoActionPerformed

    }//GEN-LAST:event_JtxtfPeriodoFavoritoActionPerformed

    private void JbtnFiltrarFavoritosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnFiltrarFavoritosActionPerformed

    }//GEN-LAST:event_JbtnFiltrarFavoritosActionPerformed

    private void JcmbxGeneroFavoritoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JcmbxGeneroFavoritoActionPerformed

    }//GEN-LAST:event_JcmbxGeneroFavoritoActionPerformed

    private void JcmbxTiposFavoritoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JcmbxTiposFavoritoActionPerformed

    }//GEN-LAST:event_JcmbxTiposFavoritoActionPerformed

    private void JtxtfNombreUsuarioMiPerfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JtxtfNombreUsuarioMiPerfilActionPerformed

    }//GEN-LAST:event_JtxtfNombreUsuarioMiPerfilActionPerformed

    private void JbtnConsultarFavoritosMiPerfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnConsultarFavoritosMiPerfilActionPerformed
        JbtnFavoritos.doClick();
    }//GEN-LAST:event_JbtnConsultarFavoritosMiPerfilActionPerformed

    private void JbtnConsultarGenerosRestrigidosMiPerfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnConsultarGenerosRestrigidosMiPerfilActionPerformed
       JbtnGeneroRestringido.doClick();
    }//GEN-LAST:event_JbtnConsultarGenerosRestrigidosMiPerfilActionPerformed

    private void JtxtfNombreUsuarioEditarMiPerfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JtxtfNombreUsuarioEditarMiPerfilActionPerformed

    }//GEN-LAST:event_JtxtfNombreUsuarioEditarMiPerfilActionPerformed

    private void JbtnEditarPerfilMiPerfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnEditarPerfilMiPerfilActionPerformed
     java.awt.CardLayout layout =
    (java.awt.CardLayout) JpnlContenido.getLayout();
    layout.show(JpnlContenido, "editarperfil");
    }//GEN-LAST:event_JbtnEditarPerfilMiPerfilActionPerformed

    private void JbtnRestringirGeneroGenerosRestringidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnRestringirGeneroGenerosRestringidosActionPerformed
        javax.swing.JButton confirmar = new javax.swing.JButton("Confirmar");
javax.swing.JButton cancelar = new javax.swing.JButton("Cancelar");

confirmar.setBackground(new Color(124, 58, 237));
confirmar.setForeground(Color.WHITE);

cancelar.setBackground(new Color(73, 73, 80));
cancelar.setForeground(Color.WHITE);

confirmar.setBorderPainted(false);
cancelar.setBorderPainted(false);
confirmar.setFocusPainted(false);
cancelar.setFocusPainted(false);

efectoMouse(confirmar);

javax.swing.JOptionPane mensaje = new javax.swing.JOptionPane(
    "¿Deseas restringir este genero musical?\n\n"
    + "Los artistas, albums y canciones de este genero\n"
    + "dejaran de aparecer en tus consultas.\n\n"
    + "Tambien se eliminaran los favoritos relacionados.",
    javax.swing.JOptionPane.WARNING_MESSAGE,
    javax.swing.JOptionPane.DEFAULT_OPTION,
    null,
    new Object[]{confirmar, cancelar}
);

javax.swing.JDialog dialogo = mensaje.createDialog(
    this, "Confirmar restriccion"
);

dialogo.setResizable(false);

confirmar.addActionListener(e -> {
    dialogo.dispose();

});

cancelar.addActionListener(e -> {
    dialogo.dispose();
});

dialogo.setVisible(true);
    }//GEN-LAST:event_JbtnRestringirGeneroGenerosRestringidosActionPerformed

    private void JbtnVerDetallesFavoritoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnVerDetallesFavoritoActionPerformed

    }//GEN-LAST:event_JbtnVerDetallesFavoritoActionPerformed

    private void JbtnVerDetallesArtistasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnVerDetallesArtistasActionPerformed
    int fila = JtblArtistasMenuPrincipal.getSelectedRow();

if (fila == -1) {
    javax.swing.JOptionPane.showMessageDialog(
        this, "Selecciona un artista"
    );
    return;
}

String tipo = String.valueOf(
    JtblArtistasMenuPrincipal.getValueAt(fila, 4)
);

java.awt.CardLayout layout =
    (java.awt.CardLayout) JpnlContenido.getLayout();

if (tipo.equalsIgnoreCase("Banda")) {
    layout.show(JpnlContenido, "detallesbanda");
} else if (tipo.equalsIgnoreCase("Solista")) {
    layout.show(JpnlContenido, "detallesartistas");
}
    }//GEN-LAST:event_JbtnVerDetallesArtistasActionPerformed

    private void JlblVolverAtrasDetallesArtistaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_JlblVolverAtrasDetallesArtistaMouseClicked
        JbtnArtistas.doClick();
    }//GEN-LAST:event_JlblVolverAtrasDetallesArtistaMouseClicked

    private void JlblVolverAtrasDetallesBandaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_JlblVolverAtrasDetallesBandaMouseClicked
        JbtnArtistas.doClick();
    }//GEN-LAST:event_JlblVolverAtrasDetallesBandaMouseClicked

    private void JbtnVerAlbumDetallesBandaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnVerAlbumDetallesBandaActionPerformed

    }//GEN-LAST:event_JbtnVerAlbumDetallesBandaActionPerformed

    private void JlblVolverAtrasDetallesAlbumMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_JlblVolverAtrasDetallesAlbumMouseClicked
        JbtnAlbums.doClick();
    }//GEN-LAST:event_JlblVolverAtrasDetallesAlbumMouseClicked

    private void JbtnAgregarCancionFavoritosDetallesAlbumActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnAgregarCancionFavoritosDetallesAlbumActionPerformed

    }//GEN-LAST:event_JbtnAgregarCancionFavoritosDetallesAlbumActionPerformed

    private void JbtnAgregarAlbumFavoritosDetalleAlbumActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnAgregarAlbumFavoritosDetalleAlbumActionPerformed

    }//GEN-LAST:event_JbtnAgregarAlbumFavoritosDetalleAlbumActionPerformed

    private void JbtnVerDetallesAlbumsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnVerDetallesAlbumsActionPerformed
       java.awt.CardLayout layout =
       (java.awt.CardLayout) JpnlContenido.getLayout();

        layout.show(JpnlContenido, "detalleAlbum");
    }//GEN-LAST:event_JbtnVerDetallesAlbumsActionPerformed

  public static void main(String args[]) {

    FlatDarkLaf.setup();

    UIManager.put("Button.arc", 15);
    UIManager.put("Component.arc", 15);
    UIManager.put("TextComponent.arc", 15);

    java.awt.EventQueue.invokeLater(() -> {
        new PantallaPrincipal().setVisible(true);
    });
}

    private UsuarioDTO usuario;
    private UsuarioService usuarios;
    private ArtistaService artistas;
    private AlbumService albums;
    private FavoritoService favoritos;
    private GeneroService generos;
    private BusquedaService busqueda;
    private ArtistaDTO artistaActual;
    private AlbumDTO albumActual;
    private String cardActual = "inicio", origenArtista = "artistas", origenAlbum = "albums";
    private String imagenEdicion;
    private final Map<JTable, List<?>> objetos = new IdentityHashMap<>();

    private String uid() { return usuario.id(); }
    private void error(Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage(), "Spotifi", JOptionPane.ERROR_MESSAGE);
    }
    private void aviso(String mensaje) { JOptionPane.showMessageDialog(this, mensaje); }
    private void ejecutar(Runnable accion) { try { accion.run(); } catch (RuntimeException e) { error(e); } }
    private void accion(JButton boton, Runnable tarea) {
        for (var listener : boton.getActionListeners()) boton.removeActionListener(listener);
        boton.addActionListener(e -> ejecutar(tarea));
    }
    private void enlace(JLabel label, Runnable tarea) {
        for (var l : label.getMouseListeners()) label.removeMouseListener(l);
        label.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        label.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseClicked(java.awt.event.MouseEvent e) { ejecutar(tarea); }
        });
    }
    private void mostrar(String card) {
        ((CardLayout) JpnlContenido.getLayout()).show(JpnlContenido, card); cardActual = card;
    }
    private void ir(String card) {
        switch (card) {
            case "inicio" -> { cargarInicio(); cambiarColor(JbtnInicio); }
            case "artistas" -> { cargarArtistas(); cambiarColor(JbtnArtistas); }
            case "albums" -> { cargarAlbums(); cambiarColor(JbtnAlbums); }
            case "canciones" -> { cargarCanciones(); cambiarColor(JbtnCanciones); }
            case "favoritos" -> { cargarFavoritos(); cambiarColor(JbtnFavoritos); }
            case "miperfil" -> { cargarPerfil(); cambiarColor(JbtnPerfil); }
            case "generos restringidos" -> { cargarGeneros(); cambiarColor(JbtnGeneroRestringido); }
        }
        mostrar(card);
    }
    private void configurarInterfaz() {
        modelo(JtblArtistasMenuPrincipal, new String[]{"#","Imagen","Nombre","Genero","Tipo"}, 1);
        modelo(JtblAlbums, new String[]{"#","Portada","Album","Artista","Genero","Lanzamiento"}, 1);
        modelo(JtblCanciones, new String[]{"#","Cancion","Artista","Album","Genero","Duracion"}, -1);
        modelo(JtblFavoritosMenuPrincipal, new String[]{"#","Nombre","Tipo","Genero","Fecha Agregado"}, -1);
        modelo(JtblGenerosRestringidos, new String[]{"#","Genero","Estado"}, -1);
        modelo(JtblAlbumsDelArtista, new String[]{"#","Portada","Album","Genero","Lanzamiento"}, 1);
        modelo(JtblAlbumsDeLaBanda, new String[]{"#","Portada","Album","Genero","Lanzamiento"}, 1);
        modelo(JtblIntegrantesBanda, new String[]{"Nombre del Integrante","Rol","Ingreso","Salida","Estado"}, -1);
        modelo(JtblCancionesDelAlbum, new String[]{"#","Cancion","Duracion"}, -1);
        modelo(JtblResultadosArtistas, new String[]{"Imagen","Nombre","Genero","Tipo"}, 0);
        modelo(JtblResultadosAlbums, new String[]{"Portada","Album","Artista","Genero","Lanzamiento"}, 0);
        modelo(JtblResultadosCanciones, new String[]{"Cancion","Artista","Album","Duracion"}, -1);
        combo(JcmbxFiltroBuscadorMenuPrincipal, "Todos", "Artistas", "Albums", "Canciones");
        combo(JcmbxTipoArtistaMenuPrincipal, "Todos", "SOLISTA", "BANDA");
        combo(JcmbxTiposFavorito, "Todos", "ARTISTA", "ALBUM", "CANCION");
        combo(JcmbxEstadoDeIntegrantesAlbumBandaDetallesBanda, "Activos", "Inactivos", "Todos");
        for (JComboBox<String> c : List.of(JcmbxFiltroCancionesMenuPrincipal,JcmbxGeneroArtistaMenuPrincipal,JcmbxFiltroAlbumsMenuPrincipal,JcmbxGeneroFavorito)) combo(c,"Todos");
        JcmbxGenerosGeneroRestringido.setEditable(true);
        combo(JcmbxGenerosGeneroRestringido, "Seleccionar genero");
        for (JTextField t : List.of(JtxtfBuscador,JtxtBuscadorCancionesMenuPrincipal,JtxtBuscadorArtistaMenuPrincipal,JtxtBuscadorAlbumsMenuPrincipal,JtxtfPeriodoFavorito,jftxfFiltrarFechaAlbumsMenuPrincipal)) t.setText("");
        jftxfFiltrarFechaAlbumsMenuPrincipal.putClientProperty("JTextField.placeholderText", "AAAA-MM-DD");
        JtxtfPeriodoFavorito.putClientProperty("JTextField.placeholderText", "AAAA-MM-DD");
        JpswfContraseñaMiPerfil.setText(""); JpswfContraseñaMiPerfil.setEditable(false);
        JpswfContraseñaMiPerfil.setToolTipText("La contraseña no se puede consultar");
        JtxtfNombreUsuarioMiPerfil.setEditable(false); JtxtfCorreoMiPerfil.setEditable(false);
        JlblTituloDetallesBanda.setText("Detalles Banda");
        JlblNombreDelAlbumDetallesAlbum.setText("Album");
        JlblGeneroDetallesArtista1.setText("Artista");
    }
    private void modelo(JTable tabla, String[] columnas, int imagen) {
        var anteriores = tabla.getColumnModel();
        boolean mismas = tabla.getColumnCount() == columnas.length;
        for (int i=0; mismas && i<columnas.length; i++)
            mismas = columnas[i].equals(tabla.getColumnName(i));
        java.util.Map<String, int[]> medidas = new java.util.HashMap<>();
        for (int i=0; i<anteriores.getColumnCount(); i++) {
            var col = anteriores.getColumn(i);
            medidas.put(String.valueOf(col.getHeaderValue()), new int[]{col.getMinWidth(), col.getMaxWidth(), col.getPreferredWidth()});
        }
        tabla.setAutoCreateColumnsFromModel(!mismas);
        tabla.setModel(new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int r,int c) { return false; }
            @Override public Class<?> getColumnClass(int c) { return c==imagen ? ImageIcon.class : Object.class; }
        });
        if (!mismas) {
            for (int i=0; i<columnas.length; i++) {
                var col = tabla.getColumnModel().getColumn(i);
                int[] m = medidas.get(columnas[i]);
                if (m != null) { col.setMinWidth(m[0]); col.setMaxWidth(m[1]); col.setPreferredWidth(m[2]); }
            }
        }
        if (imagen >= 0) {
            tabla.getColumnModel().getColumn(imagen).setCellRenderer(tabla.getDefaultRenderer(ImageIcon.class));
        }
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setAutoCreateColumnsFromModel(false);
    }
    private <T> void llenar(JTable tabla, List<T> lista, java.util.function.BiFunction<T,Integer,Object[]> fila) {
        DefaultTableModel m = (DefaultTableModel)tabla.getModel(); m.setRowCount(0);
        objetos.put(tabla, List.copyOf(lista)); int n=0;
        for (T item : lista) m.addRow(fila.apply(item, ++n));
    }
    private <T> T elegido(JTable tabla, Class<T> tipo) {
        int fila = tabla.getSelectedRow();
        if (fila < 0) throw new IllegalArgumentException("Selecciona un elemento de la tabla");
        List<?> lista = objetos.getOrDefault(tabla,List.of());
        int indice = tabla.convertRowIndexToModel(fila);
        if (indice >= lista.size()) throw new IllegalArgumentException("Selecciona un resultado valido");
        return tipo.cast(lista.get(indice));
    }
    private void combo(JComboBox<String> c, String... valores) { c.setModel(new DefaultComboBoxModel<>(valores)); }
    private String filtro(JComboBox<String> c) {
        Object v=c.getSelectedItem(); return v==null || v.toString().equals("Todos") ? null : v.toString().trim();
    }
    private String fecha(Date d) { return d==null ? "-" : new java.text.SimpleDateFormat("dd/MM/yyyy").format(d); }
    private String duracion(int n) { return String.format("%d:%02d", n/60,n%60); }
    private Date[] rango(JTextField campo) {
        String t=campo.getText().trim(); if(t.isEmpty()) return new Date[]{null,null};
        try {
            String[] partes=t.split("\\s+a\\s+",-1);
            if(partes.length>2) throw new IllegalArgumentException();
            LocalDate desde=LocalDate.parse(partes[0]); LocalDate hasta=partes.length==1?desde:LocalDate.parse(partes[1]);
            if(hasta.isBefore(desde)) throw new IllegalArgumentException();
            return new Date[]{Date.from(desde.atStartOfDay(ZoneId.systemDefault()).toInstant()),Date.from(hasta.plusDays(1).atStartOfDay(ZoneId.systemDefault()).toInstant().minusMillis(1))};
        } catch(Exception e) { throw new IllegalArgumentException("Usa AAAA-MM-DD o AAAA-MM-DD a AAAA-MM-DD"); }
    }
    private ImageIcon mini(String ruta,String defecto) { return Imagenes.icono(ruta,defecto,32,32); }
    private void foto(JLabel label,String ruta,String defecto) { label.setIcon(Imagenes.icono(ruta,defecto,Math.max(40,Math.min(120,label.getWidth())),Math.max(40,Math.min(120,label.getHeight())))); label.setText(""); }
    private String nombreArtista(AlbumDTO a) { return a.artista()==null ? "" : a.artista().getNombre(); }
    private List<AlbumDTO> todosAlbums() { return albums.listarDTO(uid()); }
    private List<CancionDTO> todasCanciones() {
        return todosAlbums().stream().flatMap(a -> a.canciones().stream()).map(CancionDTO::desde).toList();
    }
    private void cargarArtistas() {
        String tipo=filtro(JcmbxTipoArtistaMenuPrincipal);
        var lista=busqueda.buscarArtistas(uid(),JtxtBuscadorArtistaMenuPrincipal.getText(),filtro(JcmbxGeneroArtistaMenuPrincipal),tipo==null?null:TipoArtista.valueOf(tipo),false);
        llenar(JtblArtistasMenuPrincipal,lista,(a,n)->new Object[]{n,mini(a.imagen(),"icono_artista.png"),a.nombre(),a.genero(),a.tipo()});
        JlblTotalArtistasMenuPrincipal1.setText(""+lista.size());
    }
    private void cargarAlbums() {
        Date[] r=rango(jftxfFiltrarFechaAlbumsMenuPrincipal);
        var lista=busqueda.buscarAlbumes(uid(),JtxtBuscadorAlbumsMenuPrincipal.getText(),filtro(JcmbxFiltroAlbumsMenuPrincipal),r[0],r[1]);
        llenar(JtblAlbums,lista,(a,n)->new Object[]{n,mini(a.portada(),"albums.png"),a.nombre(),nombreArtista(a),a.genero(),fecha(a.fechaLanzamiento())});
        JlblTotalAlbumsMenuPrincipal.setText(""+lista.size());
    }
    private boolean coincide(String texto,String consulta) { return texto!=null && texto.toLowerCase(Locale.ROOT).contains(consulta.toLowerCase(Locale.ROOT)); }
    private void cargarCanciones() {
        String consulta=JtxtBuscadorCancionesMenuPrincipal.getText().trim(), g=filtro(JcmbxFiltroCancionesMenuPrincipal);
        var lista=todasCanciones().stream().filter(c->coincide(c.nombre(),consulta)&&(g==null||g.equalsIgnoreCase(c.genero()))).toList();
        llenar(JtblCanciones,lista,(c,n)->new Object[]{n,c.nombre(),c.artistaNombre(),c.albumNombre(),c.genero(),duracion(c.duracion())});
        JlblTotalCancionesMenuPrincipal.setText(""+lista.size());
    }
    private void actualizarCombos(List<ArtistaDTO> aa,List<AlbumDTO> al) {
        var gs=new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
        aa.forEach(a->{if(a.genero()!=null)gs.add(a.genero());}); al.forEach(a->{if(a.genero()!=null)gs.add(a.genero());});
        gs.addAll(generos.obtenerNombresRestringidos(uid()));
        var opciones=new ArrayList<String>(); opciones.add("Todos"); opciones.addAll(gs);
        for(JComboBox<String> c:List.of(JcmbxFiltroCancionesMenuPrincipal,JcmbxGeneroArtistaMenuPrincipal,JcmbxFiltroAlbumsMenuPrincipal,JcmbxGeneroFavorito)) {
            Object anterior=c.getSelectedItem(); combo(c,opciones.toArray(String[]::new)); if(opciones.contains(anterior)) c.setSelectedItem(anterior);
        }
        opciones.set(0,"Seleccionar genero"); combo(JcmbxGenerosGeneroRestringido,opciones.toArray(String[]::new));
    }
    private void cargarInicio() {
        var aa=artistas.listarDTO(uid()); var al=todosAlbums(); var cc=al.stream().flatMap(a->a.canciones().stream()).map(CancionDTO::desde).toList();
        actualizarCombos(aa,al);
        JlblTituloInicioMenuPrincipal.setText("Bienvenido a Spotifi, "+usuario.nombreUsuario());
        JLabel[] an={jLabel1,jLabel12,jLabel9,jLabel15}, ag={jLabel7,jLabel13,jLabel10,jLabel16}, ai={jLabel8,jLabel14,jLabel11,jLabel17};
        JLabel[] ln={jLabel18,jLabel21,jLabel24,jLabel2}, la={jLabel19,jLabel22,jLabel25,jLabel27}, li={jLabel20,jLabel23,jLabel26,jLabel28};
        JLabel[] cn={jLabel29,jLabel32,jLabel35,jLabel3}, ca={jLabel30,jLabel33,jLabel36,jLabel38}, ct={jLabel43,jLabel42,jLabel41,jLabel40};
        for(int i=0;i<4;i++) {
            if(i<aa.size()){var a=aa.get(i);an[i].setText(a.nombre());ag[i].setText(a.genero());foto(ai[i],a.imagen(),"icono_artista.png");enlace(an[i],()->verArtista(a));enlace(ai[i],()->verArtista(a));} else {an[i].setText("Sin artista");ag[i].setText("");foto(ai[i],null,"icono_artista.png");enlace(an[i],()->{});enlace(ai[i],()->{});}
            if(i<al.size()){var a=al.get(i);ln[i].setText(a.nombre());la[i].setText(nombreArtista(a));foto(li[i],a.portada(),"albums.png");enlace(ln[i],()->verAlbum(a));enlace(li[i],()->verAlbum(a));} else {ln[i].setText("Sin album");la[i].setText("");foto(li[i],null,"albums.png");enlace(ln[i],()->{});enlace(li[i],()->{});}
            if(i<cc.size()){var c=cc.get(i);cn[i].setText(c.nombre());ca[i].setText(c.artistaNombre());ct[i].setText(duracion(c.duracion()));} else {cn[i].setText("Sin cancion");ca[i].setText("");ct[i].setText("");}
        }
        foto(JlblFotoPerfil,usuario.imagenPerfil(),"icono_artista.png");
    }
    private void buscarGlobal() {
        String t=JtxtfBuscador.getText().trim();
        if(t.isEmpty()) throw new IllegalArgumentException("Escribe el nombre que deseas buscar");
        var r=busqueda.buscar(uid(),t); String f=filtro(JcmbxFiltroBuscadorMenuPrincipal);
        llenar(JtblResultadosArtistas,f==null||f.equals("Artistas")?r.artistas():List.<ArtistaDTO>of(),(a,n)->new Object[]{mini(a.imagen(),"icono_artista.png"),a.nombre(),a.genero(),a.tipo()});
        llenar(JtblResultadosAlbums,f==null||f.equals("Albums")?r.albumes():List.<AlbumDTO>of(),(a,n)->new Object[]{mini(a.portada(),"albums.png"),a.nombre(),nombreArtista(a),a.genero(),fecha(a.fechaLanzamiento())});
        llenar(JtblResultadosCanciones,f==null||f.equals("Canciones")?r.canciones():List.<CancionDTO>of(),(c,n)->new Object[]{c.nombre(),c.artistaNombre(),c.albumNombre(),duracion(c.duracion())});
        boolean va=f==null||f.equals("Artistas"), vl=f==null||f.equals("Albums"), vc=f==null||f.equals("Canciones");
        for(java.awt.Component c:List.of(JlblTituloResultadosDeBusqueda2,JtblResultadosArtistas.getParent().getParent(),jButton2)) c.setVisible(va);
        for(java.awt.Component c:List.of(JlblTituloResultadosDeBusqueda3,JtblResultadosAlbums.getParent().getParent(),jButton3)) c.setVisible(vl);
        for(java.awt.Component c:List.of(JlblTituloResultadosDeBusqueda,JtblResultadosCanciones.getParent().getParent(),jButton4)) c.setVisible(vc);
        JlblTextoResultadoBusqueda.setText("Resultados para: "+t); mostrar("resultadoBusqueda");
    }
    private void verArtista(ArtistaDTO a) {
        var actual=busqueda.buscarArtistas(uid(),a.nombre(),null,null,true).stream().filter(x->x.id().equals(a.id())).findFirst().orElseThrow(()->new IllegalArgumentException("Artista no disponible"));
        origenArtista=cardActual; artistaActual=actual;
        var lista=albums.buscarPorArtista(uid(),actual.nombre()).stream().map(AlbumDTO::desde).filter(x->nombreArtista(x).equalsIgnoreCase(actual.nombre())).toList();
        boolean banda=actual.tipo()==TipoArtista.BANDA;
        llenar(banda?JtblAlbumsDeLaBanda:JtblAlbumsDelArtista,lista,(x,n)->new Object[]{n,mini(x.portada(),"albums.png"),x.nombre(),x.genero(),fecha(x.fechaLanzamiento())});
        if(banda){JlblNombreDeBandaDetallesBanda.setText(actual.nombre());JlblGenerosDeLaBandaDetalleBanda.setText(actual.genero());foto(JlblFotoDeBandaDetallesBanda,actual.imagen(),"artistas.png");JcmbxEstadoDeIntegrantesAlbumBandaDetallesBanda.setSelectedIndex(0);cargarIntegrantes();mostrar("detallesbanda");}
        else {JlblNombreDelAritstaDetallesArtista.setText(actual.nombre());JlblGenerosDelArtistaDetalleArtista.setText(actual.genero());JlblTotalDeAlbumDelArtistaDetallesArtista.setText(""+lista.size());foto(JlblFotoDelArtistaDetallesArtista,actual.imagen(),"icono_artista.png");mostrar("detallesartistas");}
    }
    private void cargarIntegrantes() {
        if(artistaActual==null)return; String estado=String.valueOf(JcmbxEstadoDeIntegrantesAlbumBandaDetallesBanda.getSelectedItem());
        var lista=artistaActual.integrantes().stream().filter(i->estado.equals("Todos")||i.estaActivo()==estado.equals("Activos")).toList();
        llenar(JtblIntegrantesBanda,lista,(i,n)->new Object[]{i.getNombreCompleto(),i.getRol(),fecha(i.getFechaIngreso()),fecha(i.getFechaSalida()),i.estaActivo()?"Activo":"Inactivo"});
    }
    private void verAlbum(AlbumDTO a) {
        var actual=albums.obtenerDTO(a.id(),uid()); if(actual==null)throw new IllegalArgumentException("Album no disponible");
        origenAlbum=cardActual;albumActual=actual;
        JlblNombreDelAlbumDetallesAlbum.setText(actual.nombre());JlblGeneroDetallesArtista1.setText(nombreArtista(actual));JlblGenerosDelAlbumDetallesAlbum.setText(actual.genero());JlblFechaDeLanzamientoDelAlbumDetallesAlbum.setText(fecha(actual.fechaLanzamiento()));foto(JlblFotoDelAlbumDetallesAlbum,actual.portada(),"albums.png");
        llenar(JtblCancionesDelAlbum,actual.canciones().stream().map(CancionDTO::desde).toList(),(c,n)->new Object[]{c.numeroPista(),c.nombre(),duracion(c.duracion())}); mostrar("detalleAlbum");
    }
    private void favorito(boolean agregado) { aviso(agregado?"Agregado a favoritos":"Ya existe en favoritos o no se pudo agregar"); }
    private void cargarFavoritos() {
        var todos=favoritos.listar(uid()); String t=filtro(JcmbxTiposFavorito); Date[] r=rango(JtxtfPeriodoFavorito);
        var lista=favoritos.buscar(uid(),t==null?null:TipoFavorito.valueOf(t),filtro(JcmbxGeneroFavorito),r[0],r[1]);
        llenar(JtblFavoritosMenuPrincipal,lista,(f,n)->new Object[]{n,f.getNombre(),f.getTipoElemento(),f.getGenero(),fecha(f.getFechaAgregado())});
        JlblTotalArtistasFavoritos.setText(""+todos.stream().filter(f->f.getTipoElemento()==TipoFavorito.ARTISTA).count());
        JlblTotalAlbumsFavoritos.setText(""+todos.stream().filter(f->f.getTipoElemento()==TipoFavorito.ALBUM).count());
        JlblTotalCancionesFavoritas.setText(""+todos.stream().filter(f->f.getTipoElemento()==TipoFavorito.CANCION).count());jLabel48.setText(""+lista.size());
    }
    private void detalleFavorito() {
        Favorito f=elegido(JtblFavoritosMenuPrincipal,Favorito.class);
        if(f.getTipoElemento()==TipoFavorito.ARTISTA){verArtista(artistas.listarDTO(uid()).stream().filter(a->a.nombre().equalsIgnoreCase(f.getNombre())).findFirst().orElseThrow(()->new IllegalArgumentException("Artista no disponible")));return;}
        String nombre=f.getTipoElemento()==TipoFavorito.ALBUM?f.getNombre():f.getAlbumNombre();
        verAlbum(todosAlbums().stream().filter(a->a.nombre().equalsIgnoreCase(nombre)&&Objects.equals(nombreArtista(a),f.getArtistaNombre())).findFirst().orElseThrow(()->new IllegalArgumentException("Album no disponible")));
    }
    private void cargarGeneros() {
        var lista=generos.listar(uid()); llenar(JtblGenerosRestringidos,lista,(g,n)->new Object[]{n,g.getGenero(),"Restringido"}); JlblTotalGeneroRestringidos.setText(""+lista.size());
        actualizarCombos(artistas.listarDTO(uid()),todosAlbums());
    }
    private void restringir() {
        String g=String.valueOf(JcmbxGenerosGeneroRestringido.getSelectedItem()).trim();
        if(g.isBlank()||g.equals("Seleccionar genero")||g.equals("null"))throw new IllegalArgumentException("Selecciona un genero");
        long n=generos.contarFavoritosAEliminar(uid(),g);
        String mensaje="¿Deseas restringir "+g+"?\nLos artistas, albums y canciones relacionados dejaran de aparecer."+(n>0?"\nSe eliminaran "+n+" favoritos relacionados.":"");
        JButton confirmar = new JButton("Confirmar");
        JButton cancelar = new JButton("Cancelar");
        confirmar.setBackground(new Color(124,58,237)); confirmar.setForeground(Color.WHITE);
        cancelar.setBackground(new Color(73,73,80)); cancelar.setForeground(Color.WHITE);
        confirmar.setBorderPainted(false); cancelar.setBorderPainted(false);
        confirmar.setFocusPainted(false); cancelar.setFocusPainted(false);
        efectoMouse(confirmar);
        JOptionPane panel = new JOptionPane(mensaje, JOptionPane.WARNING_MESSAGE,
                JOptionPane.DEFAULT_OPTION, null, new Object[]{confirmar, cancelar});
        JDialog dialogo = panel.createDialog(this,"Confirmar restriccion");
        dialogo.setResizable(false);
        confirmar.addActionListener(e -> { dialogo.dispose(); ejecutar(() -> {
            aviso(generos.restringir(uid(),g)?"Genero restringido":"El genero ya estaba restringido"); cargarGeneros();
        }); });
        cancelar.addActionListener(e -> dialogo.dispose());
        dialogo.setVisible(true);
    }
    private void cargarPerfil() {
        usuario=usuarios.buscarPorIdDTO(uid()); JlblNombrePerfilMiPerfil.setText(usuario.nombreUsuario());JlblCorreoPerfilMiPerfil.setText(usuario.correo());JtxtfNombreUsuarioMiPerfil.setText(usuario.nombreUsuario());JtxtfCorreoMiPerfil.setText(usuario.correo());foto(JlblFotoPerfilMiPerfil,usuario.imagenPerfil(),"icono_artista.png");foto(JlblFotoPerfil,usuario.imagenPerfil(),"icono_artista.png");
    }
    private void editarPerfil() {
        cargarPerfil(); JtxtfNombreUsuarioEditarMiPerfil.setText(usuario.nombreUsuario());JtxtfCorreoEditarMiPerfil.setText(usuario.correo());
        for(JPasswordField p:List.of(JpswfContraseñaActualEditarMiPerfil,JpswfContraseñaNuevaEditarMiPerfil,JpswfConfirmarContraseñaEditarMiPerfil))p.setText("");
        imagenEdicion=usuario.imagenPerfil();foto(JlblFotoPerfilEditarMiPerfil,imagenEdicion,"icono_artista.png");mostrar("editarperfil");
    }
    private void guardarPerfil() {
        String nueva=new String(JpswfContraseñaNuevaEditarMiPerfil.getPassword()), actual=new String(JpswfContraseñaActualEditarMiPerfil.getPassword());
        if(!Arrays.equals(JpswfContraseñaNuevaEditarMiPerfil.getPassword(),JpswfConfirmarContraseñaEditarMiPerfil.getPassword()))throw new IllegalArgumentException("Las contraseñas no coinciden");
        if(!nueva.isEmpty()||!actual.isEmpty()) usuarios.iniciarSesionDTO(usuario.correo(),actual);
        usuario=usuarios.actualizarPerfilDTO(uid(),JtxtfNombreUsuarioEditarMiPerfil.getText(),JtxtfCorreoEditarMiPerfil.getText(),nueva,imagenEdicion);aviso("Perfil actualizado");ir("miperfil");
    }
    private void elegirImagen() { JFileChooser f=new JFileChooser();f.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Imagenes","jpg","jpeg","png"));if(f.showOpenDialog(this)==JFileChooser.APPROVE_OPTION){try{imagenEdicion=Imagenes.guardar(f.getSelectedFile().getAbsolutePath());foto(JlblFotoPerfilEditarMiPerfil,imagenEdicion,"icono_artista.png");}catch(Exception e){error(e);}} }
    private void conectarEventos() {
        accion(JbtnInicio,()->ir("inicio")); accion(JbtnArtistas,()->ir("artistas")); accion(JbtnAlbums,()->ir("albums")); accion(JbtnCanciones,()->ir("canciones")); accion(JbtnFavoritos,()->ir("favoritos")); accion(JbtnPerfil,()->ir("miperfil")); accion(JbtnGeneroRestringido,()->ir("generos restringidos"));
        accion(JbtnCerrarSesion,()->{new InicioSesion().setVisible(true);dispose();});
        accion(JbtnExplorarArtistasInicioMenuPrincipal,()->ir("artistas"));accion(JbtnExplorarAlbumsInicioMenuPrincipal,()->ir("albums"));accion(JbtnExplorarCancionesInicioMenuPrincipal,()->ir("canciones"));
        enlace(JlblVerTodosArtistasInicioMenuPrincipal,()->ir("artistas"));enlace(JlblTodoAlbumsInicioMenuPrincipal,()->ir("albums"));enlace(JlblTodoAlbumsInicioMenuPrincipal1,()->ir("canciones"));enlace(JlblFotoPerfil,()->ir("miperfil"));
        accion(jButton1,this::buscarGlobal); JtxtfBuscador.addActionListener(e->ejecutar(this::buscarGlobal));
        accion(JbtnFiltrarArtistasMenuPrincipal,this::cargarArtistas); accion(JbtnFiltrarAlbumsMenuPrincipal,this::cargarAlbums);accion(JbtnFiltrarCancionesMenuPrincipal,this::cargarCanciones);accion(JbtnFiltrarFavoritos,this::cargarFavoritos);
        JtxtBuscadorArtistaMenuPrincipal.addActionListener(e->ejecutar(this::cargarArtistas)); JtxtBuscadorAlbumsMenuPrincipal.addActionListener(e->ejecutar(this::cargarAlbums));JtxtBuscadorCancionesMenuPrincipal.addActionListener(e->ejecutar(this::cargarCanciones));
        accion(JbtnVerDetallesArtistas,()->verArtista(elegido(JtblArtistasMenuPrincipal,ArtistaDTO.class)));accion(JbtnVerDetallesAlbums,()->verAlbum(elegido(JtblAlbums,AlbumDTO.class)));
        accion(jButton2,()->verArtista(elegido(JtblResultadosArtistas,ArtistaDTO.class)));accion(jButton3,()->verAlbum(elegido(JtblResultadosAlbums,AlbumDTO.class)));accion(jButton4,()->favorito(favoritos.agregarCancion(uid(),elegido(JtblResultadosCanciones,CancionDTO.class).id())));
        accion(JbtnAgregarArtistasFavoritos,()->favorito(favoritos.agregarArtista(uid(),elegido(JtblArtistasMenuPrincipal,ArtistaDTO.class).id())));accion(JbtnAgregarAlbumsFavoritos,()->favorito(favoritos.agregarAlbum(uid(),elegido(JtblAlbums,AlbumDTO.class).id())));accion(JbtnAgregarCancionesFavoritas,()->favorito(favoritos.agregarCancion(uid(),elegido(JtblCanciones,CancionDTO.class).id())));
        accion(JbtnAgregarAFavoritosDetallesArtista,()->favorito(favoritos.agregarArtista(uid(),artistaActual.id())));accion(JbtnAgregarAFavoritosDetallesBanda,()->favorito(favoritos.agregarArtista(uid(),artistaActual.id())));
        accion(JbtnVerAlbumDetallesArtista,()->verAlbum(elegido(JtblAlbumsDelArtista,AlbumDTO.class)));accion(JbtnVerAlbumDetallesBanda,()->verAlbum(elegido(JtblAlbumsDeLaBanda,AlbumDTO.class)));
        accion(JbtnAgregarAlbumFavoritosDetalleAlbum,()->favorito(favoritos.agregarAlbum(uid(),albumActual.id())));accion(JbtnAgregarCancionFavoritosDetallesAlbum,()->favorito(favoritos.agregarCancion(uid(),elegido(JtblCancionesDelAlbum,CancionDTO.class).id())));
        enlace(JlblVolverAtrasDetallesArtista,()->mostrar(origenArtista));enlace(JlblVolverAtrasDetallesBanda,()->mostrar(origenArtista));enlace(JlblVolverAtrasDetallesAlbum,()->mostrar(origenAlbum));
        JcmbxEstadoDeIntegrantesAlbumBandaDetallesBanda.addActionListener(e->ejecutar(this::cargarIntegrantes));
        accion(JbtnQuitarDFavoritosFavorito,()->{if(favoritos.eliminar(uid(),elegido(JtblFavoritosMenuPrincipal,Favorito.class)))aviso("Favorito eliminado");cargarFavoritos();});accion(JbtnVerDetallesFavorito,this::detalleFavorito);
        accion(JbtnRestringirGeneroGenerosRestringidos,this::restringir);accion(JbtnQuitarRestriccionGeneroRestringido,()->{generos.quitarRestriccion(uid(),elegido(JtblGenerosRestringidos,GeneroNoDeseado.class).getGenero());cargarGeneros();});
        accion(JbtnConsultarFavoritosMiPerfil,()->ir("favoritos"));accion(JbtnConsultarGenerosRestrigidosMiPerfil,()->ir("generos restringidos"));accion(JbtnEditarPerfilMiPerfil,this::editarPerfil);accion(JbtnCancelarEditarMiPerfil,()->ir("miperfil"));accion(JbtnCambiarImagenEditarPerfilMiPerfil,this::elegirImagen);accion(JbtnGuardarCambiosEditarMiPerfil,this::guardarPerfil);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane JScrllpMenuPrincipal;
    private javax.swing.JScrollPane JScrllpMiPerfilMenuPrincipal;
    private javax.swing.JButton JbtnAgregarAFavoritosDetallesArtista;
    private javax.swing.JButton JbtnAgregarAFavoritosDetallesBanda;
    private javax.swing.JButton JbtnAgregarAlbumFavoritosDetalleAlbum;
    private javax.swing.JButton JbtnAgregarAlbumsFavoritos;
    private javax.swing.JButton JbtnAgregarArtistasFavoritos;
    private javax.swing.JButton JbtnAgregarCancionFavoritosDetallesAlbum;
    private javax.swing.JButton JbtnAgregarCancionesFavoritas;
    private javax.swing.JButton JbtnAlbums;
    private javax.swing.JButton JbtnArtistas;
    private javax.swing.JButton JbtnCambiarImagenEditarPerfilMiPerfil;
    private javax.swing.JButton JbtnCancelarEditarMiPerfil;
    private javax.swing.JButton JbtnCanciones;
    private javax.swing.JButton JbtnCerrarSesion;
    private javax.swing.JButton JbtnConsultarFavoritosMiPerfil;
    private javax.swing.JButton JbtnConsultarGenerosRestrigidosMiPerfil;
    private javax.swing.JButton JbtnEditarPerfilMiPerfil;
    private javax.swing.JButton JbtnExplorarAlbumsInicioMenuPrincipal;
    private javax.swing.JButton JbtnExplorarArtistasInicioMenuPrincipal;
    private javax.swing.JButton JbtnExplorarCancionesInicioMenuPrincipal;
    private javax.swing.JButton JbtnFavoritos;
    private javax.swing.JButton JbtnFiltrarAlbumsMenuPrincipal;
    private javax.swing.JButton JbtnFiltrarArtistasMenuPrincipal;
    private javax.swing.JButton JbtnFiltrarCancionesMenuPrincipal;
    private javax.swing.JButton JbtnFiltrarFavoritos;
    private javax.swing.JButton JbtnGeneroRestringido;
    private javax.swing.JButton JbtnGuardarCambiosEditarMiPerfil;
    private javax.swing.JButton JbtnInicio;
    private javax.swing.JButton JbtnPerfil;
    private javax.swing.JButton JbtnQuitarDFavoritosFavorito;
    private javax.swing.JButton JbtnQuitarRestriccionGeneroRestringido;
    private javax.swing.JButton JbtnRestringirGeneroGenerosRestringidos;
    private javax.swing.JButton JbtnVerAlbumDetallesArtista;
    private javax.swing.JButton JbtnVerAlbumDetallesBanda;
    private javax.swing.JButton JbtnVerDetallesAlbums;
    private javax.swing.JButton JbtnVerDetallesArtistas;
    private javax.swing.JButton JbtnVerDetallesFavorito;
    private javax.swing.JComboBox<String> JcmbxEstadoDeIntegrantesAlbumBandaDetallesBanda;
    private javax.swing.JComboBox<String> JcmbxFiltroAlbumsMenuPrincipal;
    private javax.swing.JComboBox<String> JcmbxFiltroBuscadorMenuPrincipal;
    private javax.swing.JComboBox<String> JcmbxFiltroCancionesMenuPrincipal;
    private javax.swing.JComboBox<String> JcmbxGeneroArtistaMenuPrincipal;
    private javax.swing.JComboBox<String> JcmbxGeneroFavorito;
    private javax.swing.JComboBox<String> JcmbxGenerosGeneroRestringido;
    private javax.swing.JComboBox<String> JcmbxTipoArtistaMenuPrincipal;
    private javax.swing.JComboBox<String> JcmbxTiposFavorito;
    private javax.swing.JLabel JlblAlbumsDInicioMenuPrincipal;
    private javax.swing.JLabel JlblAlbumsDInicioMenuPrincipal1;
    private javax.swing.JLabel JlblAlbumsDetallesArtista;
    private javax.swing.JLabel JlblArtistasDIncioMenuPrincipal;
    private javax.swing.JLabel JlblAvisarEditarMiPerfil;
    private javax.swing.JLabel JlblBibliotecaMiPerfil;
    private javax.swing.JLabel JlblConfirmarContraseñaEditarMiPerifil;
    private javax.swing.JLabel JlblContraseñaActualEditarMiPerifil;
    private javax.swing.JLabel JlblContraseñaMiPerifil;
    private javax.swing.JLabel JlblContraseñaNuevaEditarMiPerifil;
    private javax.swing.JLabel JlblCorreoPerfilMiPerfil;
    private javax.swing.JLabel JlblCorreoUsuarioEditarMiPerfil;
    private javax.swing.JLabel JlblCorreoUsuarioMiPerfil;
    private javax.swing.JLabel JlblFechaDeLanzamientoDelAlbumDetallesAlbum;
    private javax.swing.JLabel JlblFotoDeBandaDetallesBanda;
    private javax.swing.JLabel JlblFotoDelAlbumDetallesAlbum;
    private javax.swing.JLabel JlblFotoDelArtistaDetallesArtista;
    private javax.swing.JLabel JlblFotoPerfil;
    private javax.swing.JLabel JlblFotoPerfilEditarMiPerfil;
    private javax.swing.JLabel JlblFotoPerfilMiPerfil;
    private javax.swing.JLabel JlblGeneroAlbumDetallesAlbum;
    private javax.swing.JLabel JlblGeneroBandaDetallesBanda;
    private javax.swing.JLabel JlblGeneroDetallesArtista;
    private javax.swing.JLabel JlblGeneroDetallesArtista1;
    private javax.swing.JLabel JlblGenerosDeLaBandaDetalleBanda;
    private javax.swing.JLabel JlblGenerosDelAlbumDetallesAlbum;
    private javax.swing.JLabel JlblGenerosDelArtistaDetalleArtista;
    private javax.swing.JLabel JlblInicioTextoArtistaFavoritos;
    private javax.swing.JLabel JlblInicioTextoArtistaMenuPrincipal;
    private javax.swing.JLabel JlblLanzamientoAlbumDetallesAlbum;
    private javax.swing.JLabel JlblNombreDeBandaDetallesBanda;
    private javax.swing.JLabel JlblNombreDelAlbumDetallesAlbum;
    private javax.swing.JLabel JlblNombreDelAritstaDetallesArtista;
    private javax.swing.JLabel JlblNombrePerfilMiPerfil;
    private javax.swing.JLabel JlblNombreUsuarioMiPerfil;
    private javax.swing.JLabel JlblNombreUsuarioMiPerfil1;
    private javax.swing.JLabel JlblSubTituloInicioMenuPrincipal;
    private javax.swing.JLabel JlblSubtituloDetallesAlbum;
    private javax.swing.JLabel JlblSubtituloDetallesArtista;
    private javax.swing.JLabel JlblSubtituloDetallesBanda;
    private javax.swing.JLabel JlblSubtituloDetallesBanda1;
    private javax.swing.JLabel JlblSubtituloEditarMiPerfil;
    private javax.swing.JLabel JlblTextoAlbumsFavoritos;
    private javax.swing.JLabel JlblTextoAlbumsFavoritos1;
    private javax.swing.JLabel JlblTextoAlbumsMenuPrincipal;
    private javax.swing.JLabel JlblTextoCancionesFavoritos;
    private javax.swing.JLabel JlblTextoCancionesFavoritos1;
    private javax.swing.JLabel JlblTextoCancionesMenuPrincipal;
    private javax.swing.JLabel JlblTextoFavoritosMenuPrincipal;
    private javax.swing.JLabel JlblTextoFavoritosMenuPrincipal1;
    private javax.swing.JLabel JlblTextoFavoritosMenuPrincipal2;
    private javax.swing.JLabel JlblTextoInicioMenuPrincipal;
    private javax.swing.JLabel JlblTextoResultadoBusqueda;
    private javax.swing.JLabel JlblTituloAlbumsMenuPrincipal;
    private javax.swing.JLabel JlblTituloCancionesMenuPrincipal;
    private javax.swing.JLabel JlblTituloCancionesMenuPrincipal1;
    private javax.swing.JLabel JlblTituloDetallesAlbum;
    private javax.swing.JLabel JlblTituloDetallesArtista;
    private javax.swing.JLabel JlblTituloDetallesBanda;
    private javax.swing.JLabel JlblTituloGenerosRestringidos;
    private javax.swing.JLabel JlblTituloInicioMenuPrincipal;
    private javax.swing.JLabel JlblTituloMenuPrincipal;
    private javax.swing.JLabel JlblTituloResultadosDeBusqueda;
    private javax.swing.JLabel JlblTituloResultadosDeBusqueda1;
    private javax.swing.JLabel JlblTituloResultadosDeBusqueda2;
    private javax.swing.JLabel JlblTituloResultadosDeBusqueda3;
    private javax.swing.JLabel JlblTitutloFavoritosMenuPrincipal;
    private javax.swing.JLabel JlblTitutloFavoritosMenuPrincipal1;
    private javax.swing.JLabel JlblTitutloFavoritosMenuPrincipal2;
    private javax.swing.JLabel JlblTodoAlbumsInicioMenuPrincipal;
    private javax.swing.JLabel JlblTodoAlbumsInicioMenuPrincipal1;
    private javax.swing.JLabel JlblTotalAlbumsFavoritos;
    private javax.swing.JLabel JlblTotalAlbumsMenuPrincipal;
    private javax.swing.JLabel JlblTotalArtistasFavoritos;
    private javax.swing.JLabel JlblTotalArtistasMenuPrincipal1;
    private javax.swing.JLabel JlblTotalCancionesFavoritas;
    private javax.swing.JLabel JlblTotalCancionesMenuPrincipal;
    private javax.swing.JLabel JlblTotalDeAlbumDelArtistaDetallesArtista;
    private javax.swing.JLabel JlblTotalFavoritosFavorito;
    private javax.swing.JLabel JlblTotalGeneroRestringidos;
    private javax.swing.JLabel JlblTxInformacionCuentaMiPerfil;
    private javax.swing.JLabel JlblTxInformacionCuentaMiPerfil1;
    private javax.swing.JLabel JlblTxtAlbumsMenuPrincipal2;
    private javax.swing.JLabel JlblTxtCancionesMenuPrincipal;
    private javax.swing.JLabel JlblTxtCancionesMenuPrincipal1;
    private javax.swing.JLabel JlblTxxAlbumsMenuPrincipal;
    private javax.swing.JLabel JlblTxxArtistasMenuPrincipal1;
    private javax.swing.JLabel JlblTxxCancionesMenuPrincipal;
    private javax.swing.JLabel JlblVerTodosArtistasInicioMenuPrincipal;
    private javax.swing.JLabel JlblVolverAtrasDetallesAlbum;
    private javax.swing.JLabel JlblVolverAtrasDetallesArtista;
    private javax.swing.JLabel JlblVolverAtrasDetallesBanda;
    private javax.swing.JPanel JpanlAlbumsMenuPrincipal;
    private javax.swing.JPanel JpnaleContenedorBilbiotecaMiPerfil;
    private javax.swing.JPanel JpnlAlbumsFavoritos;
    private javax.swing.JPanel JpnlAlbumsFavoritos1;
    private javax.swing.JPanel JpnlAlbumsInicioMenuPrincipal;
    private javax.swing.JPanel JpnlArtistasFavoritos;
    private javax.swing.JPanel JpnlArtistasInicioMenuPrincipal;
    private javax.swing.JPanel JpnlArtistasMenuPrincipal;
    private javax.swing.JPanel JpnlBuscadorPantallaPrincipal;
    private javax.swing.JPanel JpnlCancionesFavoritos;
    private javax.swing.JPanel JpnlCancionesFavoritos1;
    private javax.swing.JPanel JpnlCancionesInicioMenuPrincipal;
    private javax.swing.JPanel JpnlCancionesMenuPrincipal;
    private javax.swing.JPanel JpnlContedorDatosDetallesArtista;
    private javax.swing.JPanel JpnlContedorDatosDetallesBanda;
    private javax.swing.JPanel JpnlContenedorInformacionMiPerfil;
    private javax.swing.JPanel JpnlContenido;
    private javax.swing.JPanel JpnlDatosDeLaBandaDetallesBanda;
    private javax.swing.JPanel JpnlDatosDelArtistaDetallesArtista;
    private javax.swing.JPanel JpnlDatosDelArtistaDetallesArtista1;
    private javax.swing.JPanel JpnlDescripciondeMiPerfil;
    private javax.swing.JPanel JpnlDescripciondeMiPerfil1;
    private javax.swing.JPanel JpnlDetallesAlbum;
    private javax.swing.JPanel JpnlDetallesArtista;
    private javax.swing.JPanel JpnlDetallesBanda;
    private javax.swing.JPanel JpnlEditarMiPerfil;
    private javax.swing.JPanel JpnlFavoritosMenuPrincipal;
    private javax.swing.JPanel JpnlGenerosRestringidos;
    private javax.swing.JPanel JpnlInicioMenuPrincipal;
    private javax.swing.JPanel JpnlMenuPantallaPrincipal;
    private javax.swing.JPanel JpnlPantallaDeBusquedaMenuPrincipal;
    private javax.swing.JPanel JpnlPerfilMenuPrincipal;
    private javax.swing.JPanel JpnleContenedorDeLimites;
    private javax.swing.JPasswordField JpswfConfirmarContraseñaEditarMiPerfil;
    private javax.swing.JPasswordField JpswfContraseñaActualEditarMiPerfil;
    private javax.swing.JPasswordField JpswfContraseñaMiPerfil;
    private javax.swing.JPasswordField JpswfContraseñaNuevaEditarMiPerfil;
    private javax.swing.JScrollPane JscrlPantallaDeBusquedaMenuPrincipal;
    private javax.swing.JScrollPane JscrllpArtistasMenuPrincipal;
    private javax.swing.JScrollPane JscrllpArtistasMenuPrincipal1;
    private javax.swing.JScrollPane JscrllpArtistasMenuPrincipal2;
    private javax.swing.JScrollPane JscrllpArtistasMenuPrincipal3;
    private javax.swing.JScrollPane JscrllpCancionesMenuPrincipal;
    private javax.swing.JScrollPane JscrllpCancionesMenuPrincipal1;
    private javax.swing.JScrollPane JscrllpCancionesMenuPrincipal2;
    private javax.swing.JScrollPane JscrllpCancionesMenuPrincipal3;
    private javax.swing.JScrollPane JscrllpCancionesMenuPrincipal4;
    private javax.swing.JScrollPane JscrllpCancionesMenuPrincipal5;
    private javax.swing.JScrollPane JscrllpCancionesMenuPrincipal6;
    private javax.swing.JScrollPane JscrllpDetallesAlbum;
    private javax.swing.JScrollPane JscrllpDetallesArtista;
    private javax.swing.JScrollPane JscrllpDetallesBanda;
    private javax.swing.JScrollPane JscrllpFavoritoMenuPrincipal;
    private javax.swing.JScrollPane JscrlpEditarMiPerfil;
    private javax.swing.JTable JtblAlbums;
    private javax.swing.JTable JtblAlbumsDeLaBanda;
    private javax.swing.JTable JtblAlbumsDelArtista;
    private javax.swing.JTable JtblArtistasMenuPrincipal;
    private javax.swing.JTable JtblCanciones;
    private javax.swing.JTable JtblCancionesDelAlbum;
    private javax.swing.JTable JtblFavoritosMenuPrincipal;
    private javax.swing.JTable JtblGenerosRestringidos;
    private javax.swing.JTable JtblIntegrantesBanda;
    private javax.swing.JTable JtblResultadosAlbums;
    private javax.swing.JTable JtblResultadosArtistas;
    private javax.swing.JTable JtblResultadosCanciones;
    private javax.swing.JTextField JtxtBuscadorAlbumsMenuPrincipal;
    private javax.swing.JTextField JtxtBuscadorArtistaMenuPrincipal;
    private javax.swing.JTextField JtxtBuscadorCancionesMenuPrincipal;
    private javax.swing.JTextField JtxtfBuscador;
    private javax.swing.JTextField JtxtfCorreoEditarMiPerfil;
    private javax.swing.JTextField JtxtfCorreoMiPerfil;
    private javax.swing.JTextField JtxtfNombreUsuarioEditarMiPerfil;
    private javax.swing.JTextField JtxtfNombreUsuarioMiPerfil;
    private javax.swing.JFormattedTextField JtxtfPeriodoFavorito;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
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
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel52;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel55;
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
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JFormattedTextField jftxfFiltrarFechaAlbumsMenuPrincipal;
    // End of variables declaration//GEN-END:variables
}
