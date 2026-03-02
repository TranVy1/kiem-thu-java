package org.example.kiemthu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SinhVienServiceTest {

    private SinhVienService sinhVienService;

    @BeforeEach
    void setUp() {
        sinhVienService = new SinhVienService();
    }

    // Test for a successful update
    @Test
    void testUpdate_ValidSinhVien_ShouldPass() {
        SinhVien sv = new SinhVien("SV001", "Nguyen Van A", 20, 8.5f, 3, "CNTT");
        assertDoesNotThrow(() -> sinhVienService.updateSinhVien(sv));
    }

    // --- Validation Tests for Empty/Null Fields ---
    @Test
    void testUpdate_NullMaSV_ShouldThrowException() {
        SinhVien sv = new SinhVien(null, "Nguyen Van A", 20, 8.5f, 3, "CNTT");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            sinhVienService.updateSinhVien(sv);
        });
        assertEquals("Các trường không được để trống", exception.getMessage());
    }

    @Test
    void testUpdate_EmptyMaSV_ShouldThrowException() {
        SinhVien sv = new SinhVien("  ", "Nguyen Van A", 20, 8.5f, 3, "CNTT");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            sinhVienService.updateSinhVien(sv);
        });
        assertEquals("Các trường không được để trống", exception.getMessage());
    }

    @Test
    void testUpdate_EmptyTen_ShouldThrowException() {
        SinhVien sv = new SinhVien("SV001", "", 20, 8.5f, 3, "CNTT");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            sinhVienService.updateSinhVien(sv);
        });
        assertEquals("Các trường không được để trống", exception.getMessage());
    }

    @Test
    void testUpdate_EmptyChuyenNganh_ShouldThrowException() {
        SinhVien sv = new SinhVien("SV001", "Nguyen Van A", 20, 8.5f, 3, "  ");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            sinhVienService.updateSinhVien(sv);
        });
        assertEquals("Các trường không được để trống", exception.getMessage());
    }

    // --- Boundary and Equivalence Tests for diemTrungBinh ---
    @Test
    void testUpdate_DiemTrungBinh_LowerBound_ShouldPass() {
        SinhVien sv = new SinhVien("SV001", "Nguyen Van A", 20, 0.0f, 3, "CNTT");
        assertDoesNotThrow(() -> sinhVienService.updateSinhVien(sv));
    }

    @Test
    void testUpdate_DiemTrungBinh_UpperBound_ShouldPass() {
        SinhVien sv = new SinhVien("SV001", "Nguyen Van A", 20, 10.0f, 3, "CNTT");
        assertDoesNotThrow(() -> sinhVienService.updateSinhVien(sv));
    }

    @Test
    void testUpdate_DiemTrungBinh_JustBelowLowerBound_ShouldThrowException() {
        SinhVien sv = new SinhVien("SV001", "Nguyen Van A", 20, -0.1f, 3, "CNTT");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            sinhVienService.updateSinhVien(sv);
        });
        assertEquals("Điểm trung bình phải từ 0 đến 10", exception.getMessage());
    }
    
    @Test
    void testUpdate_DiemTrungBinh_JustAboveUpperBound_ShouldThrowException() {
        SinhVien sv = new SinhVien("SV001", "Nguyen Van A", 20, 10.1f, 3, "CNTT");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            sinhVienService.updateSinhVien(sv);
        });
        assertEquals("Điểm trung bình phải từ 0 đến 10", exception.getMessage());
    }

    @Test
    void testUpdate_DiemTrungBinh_ValidEquivalencePartition_ShouldPass() {
        // A valid score within a partition (e.g., 0 < score < 10)
        SinhVien sv = new SinhVien("SV001", "Nguyen Van A", 20, 7.5f, 3, "CNTT");
        assertDoesNotThrow(() -> sinhVienService.updateSinhVien(sv));
    }
    
    @Test
    void testUpdate_DiemTrungBinh_JustInsideLowerBound_ShouldPass() {
        SinhVien sv = new SinhVien("SV001", "Nguyen Van A", 20, 0.1f, 3, "CNTT");
        assertDoesNotThrow(() -> sinhVienService.updateSinhVien(sv));
    }

    @Test
    void testUpdate_DiemTrungBinh_JustInsideUpperBound_ShouldPass() {
        SinhVien sv = new SinhVien("SV001", "Nguyen Van A", 20, 9.9f, 3, "CNTT");
        assertDoesNotThrow(() -> sinhVienService.updateSinhVien(sv));
    }
}
