package crudsqlitedemo;
 
import javax.swing.JOptionPane;

public class TelaCrud extends javax.swing.JFrame {
    
    private AlunoDAO dao = new AlunoDAO();
   
    public TelaCrud() {
        initComponents();
        dao.criarTabela();
        mostrarTelaInicial();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jPanelTitulo = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        jPanelCentral = new javax.swing.JPanel();
        formPanel = new javax.swing.JPanel();
        lblID = new javax.swing.JLabel();
        txtid = new javax.swing.JTextField();
        lblnome = new javax.swing.JLabel();
        txtnome = new javax.swing.JTextField();
        btnCadastrar = new javax.swing.JButton();
        btnAtualizar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        btnRetorna = new javax.swing.JButton();
        jScrollPaneListagem = new javax.swing.JScrollPane();
        txtAreaListagem = new javax.swing.JTextArea();
        jPanelBotoes = new javax.swing.JPanel();
        btnMostrarCadastro = new javax.swing.JButton();
        btnListar = new javax.swing.JButton();
        btnMostrarAtualizar = new javax.swing.JButton();
        btnMostrarExcluir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(204, 204, 204));
        setPreferredSize(new java.awt.Dimension(700, 400));
        setResizable(false);

        jPanelTitulo.setBackground(new java.awt.Color(204, 204, 204));
        jPanelTitulo.setForeground(new java.awt.Color(60, 50, 50));
        jPanelTitulo.setPreferredSize(new java.awt.Dimension(700, 60));

        lblTitulo.setFont(new java.awt.Font("Garamond", 1, 24)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(0, 0, 153));
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("CRUD SQLite com DAO");
        jPanelTitulo.add(lblTitulo);

        getContentPane().add(jPanelTitulo, java.awt.BorderLayout.PAGE_START);

        jPanelCentral.setBackground(new java.awt.Color(245, 245, 245));
        jPanelCentral.setLayout(new java.awt.GridLayout(1, 2, 10, 0));

        formPanel.setBackground(new java.awt.Color(255, 255, 255));
        formPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Dados do Aluno", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Garamond", 1, 21), new java.awt.Color(0, 0, 204))); // NOI18N
        formPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblID.setFont(new java.awt.Font("Garamond", 1, 18)); // NOI18N
        lblID.setText("ID");
        formPanel.add(lblID, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 70, -1, -1));

        txtid.setBackground(new java.awt.Color(204, 204, 204));
        txtid.setFont(new java.awt.Font("Garamond", 1, 14)); // NOI18N
        txtid.setText(" ");
        formPanel.add(txtid, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 70, 110, -1));

        lblnome.setFont(new java.awt.Font("Garamond", 1, 18)); // NOI18N
        lblnome.setText("Nome");
        formPanel.add(lblnome, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 110, -1, -1));

        txtnome.setBackground(new java.awt.Color(204, 204, 204));
        txtnome.setFont(new java.awt.Font("Garamond", 1, 14)); // NOI18N
        txtnome.setText(" ");
        formPanel.add(txtnome, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 110, 150, -1));

        btnCadastrar.setBackground(new java.awt.Color(0, 0, 204));
        btnCadastrar.setFont(new java.awt.Font("Garamond", 1, 18)); // NOI18N
        btnCadastrar.setForeground(new java.awt.Color(255, 255, 255));
        btnCadastrar.setText(" Cadastrar");
        btnCadastrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCadastrarActionPerformed(evt);
            }
        });
        formPanel.add(btnCadastrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 160, 140, -1));

        btnAtualizar.setBackground(new java.awt.Color(0, 0, 204));
        btnAtualizar.setFont(new java.awt.Font("Garamond", 1, 18)); // NOI18N
        btnAtualizar.setForeground(new java.awt.Color(255, 255, 255));
        btnAtualizar.setText(" Atualizar");
        btnAtualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtualizarActionPerformed(evt);
            }
        });
        formPanel.add(btnAtualizar, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 160, 130, -1));

        btnExcluir.setBackground(new java.awt.Color(255, 51, 51));
        btnExcluir.setFont(new java.awt.Font("Garamond", 1, 18)); // NOI18N
        btnExcluir.setForeground(new java.awt.Color(255, 255, 255));
        btnExcluir.setText("Excluir");
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });
        formPanel.add(btnExcluir, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 160, 110, -1));

        btnRetorna.setBackground(new java.awt.Color(153, 153, 153));
        btnRetorna.setFont(new java.awt.Font("Garamond", 1, 18)); // NOI18N
        btnRetorna.setForeground(new java.awt.Color(255, 255, 255));
        btnRetorna.setText(" Retornar à Tela Inicial");
        btnRetorna.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRetornaActionPerformed(evt);
            }
        });
        formPanel.add(btnRetorna, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 200, 220, -1));

        jPanelCentral.add(formPanel);

        txtAreaListagem.setEditable(false);
        txtAreaListagem.setBackground(new java.awt.Color(255, 255, 255));
        txtAreaListagem.setColumns(20);
        txtAreaListagem.setFont(new java.awt.Font("Garamond", 0, 18)); // NOI18N
        txtAreaListagem.setRows(5);
        jScrollPaneListagem.setViewportView(txtAreaListagem);

        jPanelCentral.add(jScrollPaneListagem);

        getContentPane().add(jPanelCentral, java.awt.BorderLayout.CENTER);

        jPanelBotoes.setBackground(new java.awt.Color(204, 204, 204));
        jPanelBotoes.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));
        jPanelBotoes.setPreferredSize(new java.awt.Dimension(700, 60));
        jPanelBotoes.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 12, 5));

        btnMostrarCadastro.setBackground(new java.awt.Color(0, 0, 204));
        btnMostrarCadastro.setFont(new java.awt.Font("Garamond", 1, 18)); // NOI18N
        btnMostrarCadastro.setForeground(new java.awt.Color(255, 255, 255));
        btnMostrarCadastro.setText("Cadastrar");
        btnMostrarCadastro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMostrarCadastroActionPerformed(evt);
            }
        });
        jPanelBotoes.add(btnMostrarCadastro);

        btnListar.setBackground(new java.awt.Color(0, 0, 204));
        btnListar.setFont(new java.awt.Font("Garamond", 1, 18)); // NOI18N
        btnListar.setForeground(new java.awt.Color(255, 255, 255));
        btnListar.setText("Listar");
        btnListar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnListarActionPerformed(evt);
            }
        });
        jPanelBotoes.add(btnListar);

        btnMostrarAtualizar.setBackground(new java.awt.Color(0, 0, 204));
        btnMostrarAtualizar.setFont(new java.awt.Font("Garamond", 1, 18)); // NOI18N
        btnMostrarAtualizar.setForeground(new java.awt.Color(255, 255, 255));
        btnMostrarAtualizar.setText("Atualizar");
        btnMostrarAtualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMostrarAtualizarActionPerformed(evt);
            }
        });
        jPanelBotoes.add(btnMostrarAtualizar);

        btnMostrarExcluir.setBackground(new java.awt.Color(255, 0, 0));
        btnMostrarExcluir.setFont(new java.awt.Font("Garamond", 1, 18)); // NOI18N
        btnMostrarExcluir.setForeground(new java.awt.Color(255, 255, 255));
        btnMostrarExcluir.setText(" Excluir");
        btnMostrarExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMostrarExcluirActionPerformed(evt);
            }
        });
        jPanelBotoes.add(btnMostrarExcluir);

        getContentPane().add(jPanelBotoes, java.awt.BorderLayout.PAGE_END);

        pack();
    }// </editor-fold>                        

    private void mostrarTelaInicial(){
    limparCampos();
    txtAreaListagem.setText("");
    
    lblID.setVisible(false);
    txtid.setVisible(false);
    lblnome.setVisible(false);
    txtnome.setVisible(false);
    
    btnCadastrar.setVisible(false);
    btnAtualizar.setVisible(false);
    btnExcluir.setVisible(false);
    btnRetorna.setVisible(false);
    
    jScrollPaneListagem.setVisible(false);
    
    // Botoes Principais
    btnMostrarCadastro.setVisible(true);
    btnListar.setVisible(true);
    btnMostrarAtualizar.setVisible(true);
    btnMostrarExcluir.setVisible(true);
    
}

private void mostrarTelaCadastrar(){
    limparCampos();
    lblnome.setVisible(true);
    txtnome.setVisible(true);
    btnCadastrar.setVisible(true);
    btnRetorna.setVisible(true);
    
    lblID.setVisible(false);
    txtid.setVisible(false);
    btnAtualizar.setVisible(false);
    btnExcluir.setVisible(false);
    jScrollPaneListagem.setVisible(false);
    
    esconderBotoesPrincipais();
    
}
    private void mostrarTelaListar(){
        limparCampos();
        txtAreaListagem.setText("");
        
        lblID.setVisible(false);
        txtid.setVisible(false);
        lblnome.setVisible(false);
        txtnome.setVisible(false);
        
        btnCadastrar.setVisible(false);
        btnAtualizar.setVisible(false);
        btnExcluir.setVisible(false);
        
        btnRetorna.setVisible(true);
        jScrollPaneListagem.setVisible(true);
        
        esconderBotoesPrincipais();
        
        for(Aluno a : dao.listar()){
            txtAreaListagem.append(a.getId()+ " - " + a.getNome() + "\n");
            
        }
    }
    private void mostrarTelaAtualizar(){
        limparCampos();
        
        lblID.setVisible(true);
        txtid.setVisible(true);
        lblnome.setVisible(true);
        txtnome.setVisible(true);
        
        btnAtualizar.setVisible(true);
        btnRetorna.setVisible(true);
        
        
        btnCadastrar.setVisible(false);
        btnExcluir.setVisible(false);
        jScrollPaneListagem.setVisible(false);
        
        esconderBotoesPrincipais();
        
    }
    
    private void mostrarTelaExcluir(){
        limparCampos();
        
        lblID.setVisible(true);
        txtid.setVisible(true);
        lblnome.setVisible(false);
        txtnome.setVisible(false);
        
        btnExcluir.setVisible(true);
        btnRetorna.setVisible(true);
        
        btnCadastrar.setVisible(false);
        btnAtualizar.setVisible(false);
        jScrollPaneListagem.setVisible(false);
        
        esconderBotoesPrincipais();
           
    }
    
    private void esconderBotoesPrincipais(){
        btnMostrarCadastro.setVisible(false);
        btnListar.setVisible(false);
       btnMostrarAtualizar.setVisible(false);
       btnMostrarExcluir.setVisible(false);
    }
    private void limparCampos(){
        txtid.setText("");
        txtnome.setText("");
    }
    
    private void btnCadastrarActionPerformed(java.awt.event.ActionEvent evt) {                                             
        String nome = txtnome.getText().trim();
        if(nome.isEmpty()){
            JOptionPane.showMessageDialog(this, "Digite o nome aluno!");
            return;
        }
        dao.inserir(new Aluno(nome));
        JOptionPane.showMessageDialog(this, "Aluno cadastrado com sucesso!");
        limparCampos();
        
    }                                            

    private void btnAtualizarActionPerformed(java.awt.event.ActionEvent evt) {                                             
        try {
            int id = Integer.parseInt(txtid.getText().trim());
            String nome = txtnome.getText().trim();
            dao.atualizar(new Aluno(id, nome));
            JOptionPane.showMessageDialog(this, "Resgistro atulizado com sucesso");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,"Digite um ID válido!");    
        }
    }                                            

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {                                           
        try {
            int id = Integer.parseInt(txtid.getText().trim());
            dao.excluir(id);
            JOptionPane.showMessageDialog(this, "Registro excluído com sucesso!");
            limparCampos();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Digite um ID válido!");
        }
    }                                          

    private void btnRetornaActionPerformed(java.awt.event.ActionEvent evt) {                                           
         mostrarTelaInicial();
         
    }                                          

    private void btnMostrarCadastroActionPerformed(java.awt.event.ActionEvent evt) {                                                   
        mostrarTelaCadastrar();
    }                                                  

    private void btnListarActionPerformed(java.awt.event.ActionEvent evt) {                                          
        mostrarTelaListar();
    }                                         

    private void btnMostrarAtualizarActionPerformed(java.awt.event.ActionEvent evt) {                                                    
         mostrarTelaAtualizar();
    }                                                   

    private void btnMostrarExcluirActionPerformed(java.awt.event.ActionEvent evt) {                                                  
        mostrarTelaExcluir();
    }                                                 
      

  
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TelaCrud().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify                     
    private javax.swing.JButton btnAtualizar;
    private javax.swing.JButton btnCadastrar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnListar;
    private javax.swing.JButton btnMostrarAtualizar;
    private javax.swing.JButton btnMostrarCadastro;
    private javax.swing.JButton btnMostrarExcluir;
    private javax.swing.JButton btnRetorna;
    private javax.swing.JPanel formPanel;
    private javax.swing.JPanel jPanelBotoes;
    private javax.swing.JPanel jPanelCentral;
    private javax.swing.JPanel jPanelTitulo;
    private javax.swing.JScrollPane jScrollPaneListagem;
    private javax.swing.JLabel lblID;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblnome;
    private javax.swing.JTextArea txtAreaListagem;
    private javax.swing.JTextField txtid;
    private javax.swing.JTextField txtnome;
    // End of variables declaration                   
}
