/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.fashion.ui;

/**
 *
 * @author THIS PC
 */
import javax.swing.JDialog;
import javax.swing.JFrame;
import poly.fashion.ui.manager.DoanhThuManagerJDialog;
import poly.fashion.ui.manager.KhachHangManagerJDialog;
import poly.fashion.ui.manager.LoaiSanPhamManagerJDialog;
import poly.fashion.ui.manager.PhieuBanHangManagerJDialog;
import poly.fashion.ui.manager.SanPhamManagerJDialog;
import poly.fashion.ui.manager.ThanhToanManagerJDialog;
import poly.fashion.ui.manager.TheDinhDanhManagerJDialog;
import poly.fashion.ui.manager.UserManagerJDialog;
import poly.fashion.util.XDialog;

public interface PolyFashionController {

    void init();
    
    default void exit(){
        if(XDialog.confirm("Bạn muốn kết thúc?")){
            System.exit(0);
        }
    }
    default void showJDialog(JDialog dialog){
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
    }
    default void showWelcomeJDialog(JFrame frame){
        this.showJDialog(new WelcomeJDialog(frame, true));
    }
    default void showLoginJDialog(JFrame frame){
        this.showJDialog(new LoginJDialog(frame, true));
    }
    default void showChangePasswordJDialog(JFrame frame){
        this.showJDialog(new ChangePasswordJDialog(frame, true));
    }
    default void showLichSuJDialog(JFrame frame){
        this.showJDialog(new LichSuJDialog(frame, true));
    }
        default void showPhieuBanHangManagerJDialog(JFrame frame){
        this.showJDialog(new PhieuBanHangManagerJDialog(frame, true));
    }
    default void showSanPhamkManagerJDialog(JFrame frame){
        this.showJDialog(new SanPhamManagerJDialog(frame, true));
    }
    default void showLoaiSanPhamManagerJDialog(JFrame frame){
        this.showJDialog(new LoaiSanPhamManagerJDialog(frame, true));
    }
    default void showTheDinhDanhManagerJDialog(JFrame frame){
        this.showJDialog(new TheDinhDanhManagerJDialog(frame, true));
    }
    default void showKhachHangManagerJDialog(JFrame frame){
        this.showJDialog(new KhachHangManagerJDialog(frame, true));
    }
    default void showUserManagerJDialog(JFrame frame){
        this.showJDialog(new UserManagerJDialog(frame, true));
    }
    default void showDoanhThuManagerJDialog(JFrame frame){
        this.showJDialog(new DoanhThuManagerJDialog(frame, true));
    }
        default void showPhieuBanHangJDialog(JFrame frame){
        this.showJDialog(new PhieuBanHangJDialog(frame, true));
    }
     default void showQRBankJDialog(JFrame frame){
        this.showJDialog(new QRBankJDialog(frame, true));
    }
          default void showThanhToanManagerJDialog(JFrame frame){
        this.showJDialog(new ThanhToanManagerJDialog(frame, true));
    }
}