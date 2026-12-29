/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.minthanttun.possystem.ui;

import com.minthanttun.possystem.dto.CategoryResponse;
import com.minthanttun.possystem.dto.ItemResponse;
import com.minthanttun.possystem.model.User;
import com.minthanttun.possystem.service.AdminService;
import com.minthanttun.possystem.service.CategoryService;
import com.minthanttun.possystem.service.ItemService;
import com.minthanttun.possystem.service.OrderItemService;
import com.minthanttun.possystem.service.OrderService;
import com.minthanttun.possystem.service.UserService;
import com.minthanttun.possystem.service.impl.CategoryServiceImpl;
import com.minthanttun.possystem.service.impl.ItemServiceImpl;
import com.minthanttun.possystem.service.impl.OrderItemServiceImpl;
import com.minthanttun.possystem.service.impl.OrderServiceImpl;
import com.minthanttun.possystem.service.impl.UserServiceImpl;
import com.minthanttun.possystem.session.SessionManager;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

/**
 *
 * @author minthanttun
 */
public class AdminDashboard extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AdminDashboard.class.getName());
    private final AdminService adminService = new UserServiceImpl();
    private final UserService userService = new UserServiceImpl();
    private final ItemService itemService = new ItemServiceImpl();
    private final OrderService orderService = new OrderServiceImpl();
    private final CategoryService categoryService = new CategoryServiceImpl();
    private final OrderItemService orderItemService = new OrderItemServiceImpl();
    private final Path pfFilePath = Path.of("src/main/java/com/minthanttun/possystem/resources/images/profileIcon.png");
    private final Path itemFilePath = Path.of("src/main/java/com/minthanttun/possystem/resources/images/itemIcon.png");
    private final Path categoryFilePath = Path.of("src/main/java/com/minthanttun/possystem/resources/images/categoryIcon.png");

    /**
     * Creates new form AdminDashboard
     */
    public AdminDashboard() {
        initComponents();
        this.readImage(pfFilePath, this.lblProfileIcon);
        this.readImage(itemFilePath, this.lblItemIcon);
        this.readImage(categoryFilePath, this.lblCategoryIcon);
        this.totalUsers();
        this.totalItems();
        this.totalCategory();
    }
    
    private void readImage(Path path, JLabel label) {
        try (var inputStream = Files.newInputStream(path)) {
            BufferedImage originalImage = ImageIO.read(inputStream);
            
            if (originalImage == null) {
                throw new IOException("Ivalid file format or not found.");
            }
            
            Image scaledImage = originalImage.getScaledInstance(45, 45, Image.SCALE_SMOOTH);
            label.setIcon(new ImageIcon(scaledImage));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private void totalUsers() {
        List<User> users = this.adminService.getAllUser();
        int totalUsers;
        if (users == null) {
            totalUsers = 0;
        } {
            totalUsers = users.size();
        }
        
        this.lblTotalUserCount.setText(totalUsers + "");
    }
    
    private void totalItems() {
        List<ItemResponse> items = this.itemService.getAllItem();
        int totalItems;
        if (items == null) {
            totalItems = 0;
        } {
            totalItems = items.size();
        }
        
        this.lblTotalItemCount.setText(totalItems + "");
    }
    
    private void totalCategory() {
        List<CategoryResponse> categories = this.categoryService.getAllCategory();
        int totalCategories;
        if (categories == null) {
            totalCategories = 0;
        } {
            totalCategories = categories.size();
        }
        
        this.lblTotalCategoryCount.setText(totalCategories + "");
    }
    
    private void getMyProfile() {
//        this.userService.getMyProfile(SessionManager.getCurrentUser().id());
    }
    
    private void createUser() {
//        this.adminService.addUser(user);
    }
    
    private void updateUser() {
//        this.adminService.updateUser(user);
    }
    
    private void deleteUser() {
//        this.adminService.deleteUserById(id);
    }
    
    private void getAllItem() {
//        this.itemService.getAllItem();
    }
    
    private void addItem() {
//        this.itemService.addItem(item);
    }
    
    private void updateItem() {
//        this.itemService.updateItem(item);
    }
    
    private void deleteItem() {
//        this.itemService.deleteItem(Long.MIN_VALUE);
    }
    
    private void getAllCategory() {
//        this.categoryService.getAllCategory();
    }
    
    private void addCategory() {
//        this.categoryService.addCategory(category);
    }
    
    private void updateCategory() {
//        this.categoryService.updateCategory(category);
    }
    
    private void deleteCategory() {
//        this.categoryService.deleteCategory(id);
    }
    
    private void getAllOrder() {
//        this.orderService.getAllOrders();
    }
    
    private void updateOrder() {
//        this.orderService.updateOrder(order);
    }
    
    private void getAllOrderItem() {
//        this.orderItemService.getAllOrderItem(orderId);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblLogo = new javax.swing.JLabel();
        lblWelcome = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        pDashboard = new javax.swing.JTabbedPane();
        pManageUserOne = new javax.swing.JPanel();
        panelTotalUser = new javax.swing.JPanel();
        lblProfileIcon = new javax.swing.JLabel();
        lblTotalUsers = new javax.swing.JLabel();
        lblTotalUserCount = new javax.swing.JLabel();
        panelTotalItems = new javax.swing.JPanel();
        lblItemIcon = new javax.swing.JLabel();
        lblTotalItems = new javax.swing.JLabel();
        lblTotalItemCount = new javax.swing.JLabel();
        panelTotalCategory = new javax.swing.JPanel();
        lblCategoryIcon = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        lblTotalCategoryCount = new javax.swing.JLabel();
        pManageCategory = new javax.swing.JPanel();
        pManageItem = new javax.swing.JPanel();
        pManageUser = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(1024, 768));
        setSize(new java.awt.Dimension(1024, 768));

        jPanel1.setBackground(new java.awt.Color(6, 0, 64));
        jPanel1.setPreferredSize(new java.awt.Dimension(54, 110));
        jPanel1.setSize(new java.awt.Dimension(100, 110));

        lblLogo.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblLogo.setForeground(java.awt.SystemColor.activeCaption);
        lblLogo.setText("POS System");

        lblWelcome.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblWelcome.setForeground(java.awt.SystemColor.activeCaption);
        lblWelcome.setText("Welcome, Admin!");

        jLabel1.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel1.setForeground(java.awt.SystemColor.activeCaption);
        jLabel1.setText("Here is what's happening today.");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblLogo)
                .addGap(65, 65, 65)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(lblWelcome, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblWelcome)
                    .addComponent(lblLogo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1)
                .addContainerGap(29, Short.MAX_VALUE))
        );

        pDashboard.setForeground(java.awt.SystemColor.controlShadow);
        pDashboard.setTabPlacement(javax.swing.JTabbedPane.LEFT);
        pDashboard.setAlignmentX(1.0F);
        pDashboard.setAlignmentY(1.0F);
        pDashboard.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pDashboard.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        pDashboard.setMinimumSize(new java.awt.Dimension(1024, 670));
        pDashboard.setPreferredSize(new java.awt.Dimension(1024, 670));
        pDashboard.setSize(new java.awt.Dimension(1024, 670));

        panelTotalUser.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51), 2));
        panelTotalUser.setBounds(new java.awt.Rectangle(0, 0, 265, 100));
        panelTotalUser.setPreferredSize(new java.awt.Dimension(265, 100));

        lblProfileIcon.setMaximumSize(new java.awt.Dimension(45, 45));
        lblProfileIcon.setMinimumSize(new java.awt.Dimension(45, 45));
        lblProfileIcon.setPreferredSize(new java.awt.Dimension(45, 45));
        lblProfileIcon.setSize(new java.awt.Dimension(45, 45));

        lblTotalUsers.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblTotalUsers.setText("Total Users");

        lblTotalUserCount.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N

        javax.swing.GroupLayout panelTotalUserLayout = new javax.swing.GroupLayout(panelTotalUser);
        panelTotalUser.setLayout(panelTotalUserLayout);
        panelTotalUserLayout.setHorizontalGroup(
            panelTotalUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTotalUserLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(lblProfileIcon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 48, Short.MAX_VALUE)
                .addGroup(panelTotalUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTotalUsers, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTotalUserCount, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23))
        );
        panelTotalUserLayout.setVerticalGroup(
            panelTotalUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTotalUserLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(lblProfileIcon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(panelTotalUserLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(lblTotalUserCount)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblTotalUsers)
                .addGap(15, 15, 15))
        );

        panelTotalItems.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51), 2));
        panelTotalItems.setBounds(new java.awt.Rectangle(0, 0, 265, 100));
        panelTotalItems.setPreferredSize(new java.awt.Dimension(265, 100));

        lblItemIcon.setMaximumSize(new java.awt.Dimension(45, 45));
        lblItemIcon.setMinimumSize(new java.awt.Dimension(45, 45));
        lblItemIcon.setPreferredSize(new java.awt.Dimension(45, 45));
        lblItemIcon.setSize(new java.awt.Dimension(45, 45));

        lblTotalItems.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblTotalItems.setText("Total Items");

        lblTotalItemCount.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N

        javax.swing.GroupLayout panelTotalItemsLayout = new javax.swing.GroupLayout(panelTotalItems);
        panelTotalItems.setLayout(panelTotalItemsLayout);
        panelTotalItemsLayout.setHorizontalGroup(
            panelTotalItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTotalItemsLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblItemIcon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(55, 55, 55)
                .addGroup(panelTotalItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblTotalItems, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblTotalItemCount, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(69, Short.MAX_VALUE))
        );
        panelTotalItemsLayout.setVerticalGroup(
            panelTotalItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTotalItemsLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(lblItemIcon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(23, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelTotalItemsLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(lblTotalItemCount)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblTotalItems)
                .addGap(15, 15, 15))
        );

        panelTotalCategory.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 51), 2));
        panelTotalCategory.setBounds(new java.awt.Rectangle(0, 0, 265, 100));
        panelTotalCategory.setPreferredSize(new java.awt.Dimension(265, 80));

        lblCategoryIcon.setMaximumSize(new java.awt.Dimension(45, 45));
        lblCategoryIcon.setMinimumSize(new java.awt.Dimension(45, 45));
        lblCategoryIcon.setPreferredSize(new java.awt.Dimension(45, 45));
        lblCategoryIcon.setSize(new java.awt.Dimension(45, 45));

        jLabel2.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel2.setText("Total Category");

        lblTotalCategoryCount.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N

        javax.swing.GroupLayout panelTotalCategoryLayout = new javax.swing.GroupLayout(panelTotalCategory);
        panelTotalCategory.setLayout(panelTotalCategoryLayout);
        panelTotalCategoryLayout.setHorizontalGroup(
            panelTotalCategoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTotalCategoryLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(lblCategoryIcon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 42, Short.MAX_VALUE)
                .addGroup(panelTotalCategoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTotalCategoryCount, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27))
        );
        panelTotalCategoryLayout.setVerticalGroup(
            panelTotalCategoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTotalCategoryLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(lblCategoryIcon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelTotalCategoryLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblTotalCategoryCount)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(18, 18, 18))
        );

        javax.swing.GroupLayout pManageUserOneLayout = new javax.swing.GroupLayout(pManageUserOne);
        pManageUserOne.setLayout(pManageUserOneLayout);
        pManageUserOneLayout.setHorizontalGroup(
            pManageUserOneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pManageUserOneLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelTotalUser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(panelTotalItems, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(panelTotalCategory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(24, Short.MAX_VALUE))
        );
        pManageUserOneLayout.setVerticalGroup(
            pManageUserOneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pManageUserOneLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pManageUserOneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panelTotalUser, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelTotalCategory, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                    .addComponent(panelTotalItems, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(564, Short.MAX_VALUE))
        );

        pDashboard.addTab("Dashboard", pManageUserOne);

        javax.swing.GroupLayout pManageCategoryLayout = new javax.swing.GroupLayout(pManageCategory);
        pManageCategory.setLayout(pManageCategoryLayout);
        pManageCategoryLayout.setHorizontalGroup(
            pManageCategoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 861, Short.MAX_VALUE)
        );
        pManageCategoryLayout.setVerticalGroup(
            pManageCategoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 670, Short.MAX_VALUE)
        );

        pDashboard.addTab("Manage Category", pManageCategory);

        javax.swing.GroupLayout pManageItemLayout = new javax.swing.GroupLayout(pManageItem);
        pManageItem.setLayout(pManageItemLayout);
        pManageItemLayout.setHorizontalGroup(
            pManageItemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 861, Short.MAX_VALUE)
        );
        pManageItemLayout.setVerticalGroup(
            pManageItemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 670, Short.MAX_VALUE)
        );

        pDashboard.addTab("Manage Item", pManageItem);

        javax.swing.GroupLayout pManageUserLayout = new javax.swing.GroupLayout(pManageUser);
        pManageUser.setLayout(pManageUserLayout);
        pManageUserLayout.setHorizontalGroup(
            pManageUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 861, Short.MAX_VALUE)
        );
        pManageUserLayout.setVerticalGroup(
            pManageUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 670, Short.MAX_VALUE)
        );

        pDashboard.addTab("Manage User", pManageUser);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1024, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pDashboard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pDashboard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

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
        java.awt.EventQueue.invokeLater(() -> new AdminDashboard().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JLabel lblCategoryIcon;
    private javax.swing.JLabel lblItemIcon;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblProfileIcon;
    private javax.swing.JLabel lblTotalCategoryCount;
    private javax.swing.JLabel lblTotalItemCount;
    private javax.swing.JLabel lblTotalItems;
    private javax.swing.JLabel lblTotalUserCount;
    private javax.swing.JLabel lblTotalUsers;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JTabbedPane pDashboard;
    private javax.swing.JPanel pManageCategory;
    private javax.swing.JPanel pManageItem;
    private javax.swing.JPanel pManageUser;
    private javax.swing.JPanel pManageUserOne;
    private javax.swing.JPanel panelTotalCategory;
    private javax.swing.JPanel panelTotalItems;
    private javax.swing.JPanel panelTotalUser;
    // End of variables declaration//GEN-END:variables
}
