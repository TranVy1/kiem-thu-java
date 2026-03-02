package org.example.kiemthu;

public class SinhVienService {

    /**
     * Updates a student's information after validation.
     *
     * @param sinhVien The student object to update.
     * @return The updated student object.
     * @throws IllegalArgumentException if validation fails.
     */
    public SinhVien updateSinhVien(SinhVien sinhVien) {
        // Validate for non-empty fields
        if (sinhVien.getMaSV() == null || sinhVien.getMaSV().trim().isEmpty() ||
            sinhVien.getTen() == null || sinhVien.getTen().trim().isEmpty() ||
            sinhVien.getChuyenNganh() == null || sinhVien.getChuyenNganh().trim().isEmpty()) {
            throw new IllegalArgumentException("Các trường không được để trống");
        }

        // Validate diemTrungBinh (average score) is between 0 and 10
        if (sinhVien.getDiemTrungBinh() < 0 || sinhVien.getDiemTrungBinh() > 10) {
            throw new IllegalArgumentException("Điểm trung bình phải từ 0 đến 10");
        }

        // In a real application, you would persist the changes here.
        // For this example, we just return the validated object.
        return sinhVien;
    }
}
