import truongDaiHoc.SinhVien;

public class bai30_oop {
    public static void main(String[]args){
        //Khoi tao doi tuong thuoc class sinh vien
        SinhVien sv1 = new SinhVien();
        SinhVien sv2 = new SinhVien();
        sv1.hienThiThongTin();
        sv2.hienThiThongTin();
        SinhVien sv3 = new SinhVien("Minh Ngoc");
        sv3.hienThiThongTin();
        SinhVien sv4 = new SinhVien("Duy Anh 2", 3.5 );
        sv4.hienThiThongTin();
        sv4.setHoTen("Minhngoc");
        sv4.setHoTen("Duy Anh 2");
        sv4.setDiem(25);
        sv4.hienThiThongTin();

        //Test phuogn thuc co kieu tra ve
        double dtb = sv4.diemTrungBinh(8,7); //phương thức có kiểu trả về thì có thể gán biến được
        System.out.println("Diem trung binh la "+dtb);


        //Test phuong thuc toString
        System.out.println(sv4);

        //11.Support Method and Service Method
        sv4.checkHopLeDiem();
        //12.Overloading
        double dtb1 = sv4.diemTrungBinh(8.8,8.5, 8);
        System.out.println("Diem trung binh 3 mon la "+ dtb1);
        double dtb2 = sv4.diemTrungBinh(6,9);
        System.out.println(dtb2);

        double diemTong = sv4.tongDiem(7,5,8,7,8);
        System.out.println(diemTong);
    }
}
